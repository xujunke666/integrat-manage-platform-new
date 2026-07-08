package cn.iocoder.yudao.module.bpm.framework.flowable.core.candidate.strategy.dept;

import cn.iocoder.yudao.framework.common.util.number.NumberUtils;
import cn.iocoder.yudao.framework.common.util.string.StrUtils;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.candidate.BpmTaskCandidateStrategy;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.enums.BpmTaskCandidateStrategyEnum;
import cn.iocoder.yudao.module.bpm.service.task.BpmProcessInstanceService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.lang3.ObjectUtils;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.SetUtils.asSet;

/**
 * 部门的分管领导 {@link BpmTaskCandidateStrategy} 实现类
 *
 * @author kyle
 */
@Component
public class BpmTaskCandidateDeptDivisionLeaderStrategy implements BpmTaskCandidateStrategy {

    @Resource
    private DeptApi deptApi;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    @Lazy
    private BpmProcessInstanceService processInstanceService;

    @Override
    public BpmTaskCandidateStrategyEnum getStrategy() {
        return BpmTaskCandidateStrategyEnum.DEPT_DIVISION_LEADER;
    }

    @Override
    public void validateParam(String param) {
        if (ObjectUtils.isEmpty(param)) {
            return; // 允许空参数，此时使用发起人的部门
        }
        Set<Long> deptIds = StrUtils.splitToLongSet(param);
        deptApi.validateDeptList(deptIds);
    }

    @Override
    public boolean isParamRequired() {
        return false; // 允许不指定部门，此时使用发起人的部门
    }

    @Override
    public Set<Long> calculateUsers(String param) {
        Set<Long> deptIds = StrUtils.splitToLongSet(param);
        List<DeptRespDTO> depts = deptApi.getDeptList(deptIds);
        return convertSet(depts, DeptRespDTO::getDivisionLeaderUserId);
    }

    @Override
    public Set<Long> calculateUsersByTask(DelegateExecution execution, String param) {
        if (ObjectUtils.isEmpty(param)) {
            return calculateStartUserDeptLeader(execution);
        }
        return calculateUsers(param);
    }

    @Override
    public Set<Long> calculateUsersByActivity(BpmnModel bpmnModel, String activityId, String param,
                                              Long startUserId, String processDefinitionId, Map<String, Object> processVariables) {
        if (ObjectUtils.isEmpty(param)) {
            return calculateStartUserDeptLeader(startUserId);
        }
        return calculateUsers(param);
    }

    private Set<Long> calculateStartUserDeptLeader(DelegateExecution execution) {
        ProcessInstance processInstance = processInstanceService.getProcessInstance(execution.getProcessInstanceId());
        Long startUserId = NumberUtils.parseLong(processInstance.getStartUserId());
        return calculateStartUserDeptLeader(startUserId);
    }

    private Set<Long> calculateStartUserDeptLeader(Long startUserId) {
        AdminUserRespDTO startUser = adminUserApi.getUser(startUserId);
        if (startUser == null || startUser.getDeptId() == null) {
            return new HashSet<>();
        }
        DeptRespDTO dept = deptApi.getDept(startUser.getDeptId());
        if (dept == null) {
            return new HashSet<>();
        }
        Long deptLeaderId = dept.getDivisionLeaderUserId();
        return deptLeaderId != null ? asSet(deptLeaderId) : new HashSet<>();
    }

}