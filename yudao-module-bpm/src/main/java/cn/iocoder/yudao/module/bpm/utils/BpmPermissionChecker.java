package cn.iocoder.yudao.module.bpm.utils;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.dal.dataobject.task.BpmProcessInstanceCopyDO;
import cn.iocoder.yudao.module.bpm.dal.mysql.task.BpmProcessInstanceCopyMapper;
import cn.iocoder.yudao.module.system.api.permission.PermissionApi;
import org.flowable.engine.HistoryService;
import org.flowable.engine.history.HistoricProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_PARAM_MISSING;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_PERMISSION_DENIED;

/**
 * BPM 全场景业务数据权限穿透校验器
 *
 * <p>核心思想：基于 Flowable 事件溯源 + 若依业务表 的白名单放行机制。
 *
 * <p>校验放行条件（任一满足即放行）：
 * <ol>
 *   <li>当前用户是流程的发起人</li>
 *   <li>当前用户作为 assignee / owner / 候选人 参与过任意历史任务（Flowable taskInvolvedUser）</li>
 *   <li>当前用户被记录在 Flowable 原生 IdentityLink 中（候选人组、CC 等）</li>
 *   <li>当前用户在若依抄送表 bpm_process_instance_copy 中被抄送了此流程</li>
 * </ol>
 *
 * <p>校验失败直接抛 ServiceException，由全局异常处理器返回 403。
 *
 * @author shiyi
 */
@Component
public class BpmPermissionChecker {

    @Resource
    private HistoryService historyService;

    @Resource
    private BpmProcessInstanceCopyMapper processInstanceCopyMapper;

    @Resource
    private PermissionApi permissionApi;

    /**
     * 校验当前登录用户是否有权查看指定流程实例
     *
     * @param processInstanceId 流程实例的编号
     * @param loginUserId       登录的用户编号
     * @throws cn.iocoder.yudao.framework.common.exception.ServiceException 校验失败时抛出
     */
    public void checkGlobalViewPermission(String processInstanceId, Long loginUserId) {
        if (processInstanceId == null || loginUserId == null) {
            throw exception(PROCESS_INSTANCE_PARAM_MISSING);
        }
        String userIdStr = String.valueOf(loginUserId);

        //TODO 1. 是否流程发起人
        HistoricProcessInstance instance = historyService.createHistoricProcessInstanceQuery()
                .processInstanceId(processInstanceId)
                .singleResult();
        if (instance != null && userIdStr.equals(instance.getStartUserId())) {
            return;
        }

        //TODO 2. 是否作为 assignee / owner / 候选人 参与过历史任务
        long taskCount = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(processInstanceId)
                .taskInvolvedUser(userIdStr)
                .count();
        if (taskCount > 0) {
            return;
        }

        //TODO 3. 是否被记录在 Flowable 原生 IdentityLink 中（候选人组、原生 CC 等）
        boolean hasIdentityLink = historyService.getHistoricIdentityLinksForProcessInstance(processInstanceId)
                .stream()
                .anyMatch(link -> userIdStr.equals(link.getUserId()));
        if (hasIdentityLink) {
            return;
        }

        //TODO 4. 是否在若依抄送表 bpm_process_instance_copy 中被抄送
        BpmProcessInstanceCopyDO copy = processInstanceCopyMapper.selectOne(
                BpmProcessInstanceCopyDO::getUserId, loginUserId,
                BpmProcessInstanceCopyDO::getProcessInstanceId, processInstanceId
        );
        if (copy != null) {
            return;
        }
        //TODO 5.是否是被知会人，如果被知会则放行
        //已通过给整个流程实例打上一个原生的身份标记，证明这个人“知会/参与”过这个流程 解决

        //TODO 6.如果是管理员身份则直接放行
         if (permissionApi.hasAnyRoles(loginUserId, "super_admin")) {
            return;
         }

        //TODO 6. 全部不通过，权限不足
        throw exception(PROCESS_INSTANCE_PERMISSION_DENIED, processInstanceId);
    }
}
