package cn.iocoder.yudao.module.achievement.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormJson;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.bpm.service.task.BpmTaskService;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import cn.iocoder.yudao.module.system.service.user.AdminUserService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.HistoryService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskInfo;
import org.flowable.task.api.TaskQuery;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.api.history.HistoricTaskInstanceQuery;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum.CANCEL;
import static cn.iocoder.yudao.module.bpm.framework.flowable.core.util.FlowableUtils.getTaskReason;
import static cn.iocoder.yudao.module.bpm.framework.flowable.core.util.FlowableUtils.getTaskStatus;

/**
 * 流程相关工具类
 *
 * @@author wang
 * @since 2026-04-13
 */
@Component
@Slf4j
public class ProcessUtil {
    public static final String TASK_CREATE_EVENT = "create";
    public static final String TASK_COMPLETE_EVENT = "complete";

    /** 发起人节点 */
    private static final String START_NODE = "StartUserNode";

    /**
     * 流程表单数据
     *
     * @author wang
     * @since 2026-04-14
     */
    public static final String TASK_FORM_DATAS = "TASK_FORM_DATAS";

    private static final SimpleDateFormat APPROVE_TIME_FORMATTER = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static AdminUserService userService;
    private static BpmTaskService bpmTaskService;
    private static HistoryService historyService;
    private static TaskService taskService;

    @Resource
    public void setUserService(AdminUserService userService) {
        ProcessUtil.userService = userService;
    }

    @Resource
    public void setBpmTaskService(BpmTaskService bpmTaskService) {
        ProcessUtil.bpmTaskService = bpmTaskService;
    }

    @Resource
    public void setHistoryService(HistoryService historyService) {
        ProcessUtil.historyService = historyService;
    }

    @Resource
    public void setTaskService(TaskService taskService) {
        ProcessUtil.taskService = taskService;
    }

    /**
     * 判断流程状态是否已结束
     *
     * @param status 状态
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isProcessEnd(Integer status) {
        return ObjectUtils.equalsAny(status, BpmTaskStatusEnum.APPROVE.getStatus(), BpmTaskStatusEnum.REJECT.getStatus(),
                CANCEL.getStatus());
    }

    /**
     * 判断流程是否在审批中或已退回
     *
     * @param status 状态
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isProcessRunning(Integer status) {
        return ObjectUtils.equalsAny(status, BpmTaskStatusEnum.RUNNING.getStatus(), BpmTaskStatusEnum.RETURN.getStatus());
    }

    /**
     * 判断流程是否已退回
     *
     * @param status 状态
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isReturn(Integer status) {
        return BpmTaskStatusEnum.RETURN.getStatus().equals(status);
    }

    /**
     * 判断流程是否已审批通过
     *
     * @param status 状态
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isApprove(Integer status) {
        return BpmTaskStatusEnum.APPROVE.getStatus().equals(status);
    }

    /**
     * 判断流程是否已启动
     *
     * @param status 状态
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isStarted(Integer status) {
        return !BpmTaskStatusEnum.NOT_START.getStatus().equals(status);
    }

    /**
     * 获取指定流程的流程表单数据
     *
     * @param processInstanceId 流程实例id
     * @return 返回流程表单数据列表
     */
    public static List<FormData> getFormDataList(String processInstanceId) {
        List<FormData> formDataList = new ArrayList<>();

        List<HistoricTaskInstance> tasks = getHistoricTaskListByProcessInstanceId(processInstanceId);
        if (CollUtil.isEmpty(tasks)) {
            return formDataList;
        }

        List<Long> userIds = tasks.stream().map(x -> NumberUtil.parseLong(x.getAssignee(), 0L)).collect(Collectors.toList());
        List<AdminUserDO> users = userService.getUserList(userIds);
        Map<String, AdminUserDO> userMap = CollectionUtils.convertMap(users, x -> String.valueOf(x.getId()));
        for (HistoricTaskInstance task : tasks) {
            if (task.getEndTime() == null || CANCEL.getStatus().equals(getTaskStatus(task))) {
                continue;
            }
            formDataList.add(getFormData(task, userMap.get(task.getAssignee())));
        }

        return formDataList;
    }

    /**
     * 获取指定流程按升序排列的带任务变量的历史任务列表
     *
     * @param processInstanceId 流程实例id
     * @return 返回按升序排列的任务列表
     */
    public static List<HistoricTaskInstance> getHistoricTaskListByProcessInstanceId(String processInstanceId) {
        return bpmTaskService.getTaskListByProcessInstanceId(processInstanceId, true);
    }

    /**
     * 获取指定流程按升序排列的不带任务变量的历史任务列表
     *
     * @param processInstanceId 流程实例id
     * @return 返回按升序排列的任务列表
     */
    public static List<HistoricTaskInstance> getHistoricTaskSimpleListByProcessInstanceId(String processInstanceId) {
        return getHistoricTaskSimpleListByProcessInstanceId(processInstanceId, true);
    }

    /**
     * 获取指定流程按升序排列的不带任务变量的历史任务列表
     *
     * @param processInstanceId 流程实例id
     * @param asc =true: 按开始时间升序排列，否则，按开始时间逆序排列
     * @return 返回按指定顺序排列的任务列表
     */
    public static List<HistoricTaskInstance> getHistoricTaskSimpleListByProcessInstanceId(String processInstanceId, Boolean asc) {
        HistoricTaskInstanceQuery query = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(processInstanceId);
        if (Boolean.TRUE.equals(asc)) {
            query.orderByHistoricTaskInstanceStartTime().asc();
        } else {
            query.orderByHistoricTaskInstanceStartTime().desc();
        }
        return query.list();
    }

    private static FormData getFormData(HistoricTaskInstance task, AdminUserDO assignee) {
        try {
            FormData formData = new FormData();
            formData.setFiledName(task.getName());
            Integer status = getTaskStatus(task);
            BpmTaskStatusEnum result = BpmTaskStatusEnum.valueOf(status);
            formData.setApprovalResult(result == null ? String.valueOf(status) : result.getName());
            // formData.setSignPicUrl(assignee != null ? StrUtil.nullToEmpty(assignee.getSignUrl()) : "");
            formData.setReason(getTaskReason(task));
            formData.setApprovalDate(APPROVE_TIME_FORMATTER.format(task.getEndTime()));
            formData.setFormJsons(getTaskFormDatas(task));
            return formData;
        } catch (Exception e) {
            log.error("Failed to get task form data", e);
        }

        return null;
    }

    /**
     * 获取当前任务的前一个任务（最近一个完成的历史任务）
     *
     * @param currentTask 当前新创建的任务
     * @return 前一个已完成的任务，若为流程中第一个任务则返回 null
     */
    public static HistoricTaskInstance getPreviousTask(Task currentTask) {
        // 找到第一个已完成（endTime != null）的任务，即当前任务的前一个任务
        return getLatestCompleteTask(currentTask.getProcessInstanceId());
    }

    /**
     * 获取指定流程的最近一个完成的历史任务
     *
     * @param processInstanceId 流程实例id
     * @return 前一个已完成的任务，若为流程中第一个任务则返回 null
     */
    public static HistoricTaskInstance getLatestCompleteTask(String processInstanceId) {
        // 查询该流程实例下所有历史任务，按开始时间倒序（最新的排最前）
        List<HistoricTaskInstance> historicTasks = getHistoricTaskSimpleListByProcessInstanceId(
                processInstanceId, Boolean.FALSE);
        // 找到第一个已完成（endTime != null）的任务，即当前任务的前一个任务
        return historicTasks.stream()
                .filter(t -> t.getEndTime() != null)           // 只取已完成的
                .findFirst()                                    // 倒序第一个 = 最近完成的
                .orElse(null);
    }

    /**
     * 获取任务
     *
     * @param id 任务编号
     * @return 任务
     */
    public static Task getTask(String id) {
        return bpmTaskService.getTask(id);
    }

    /**
     * 获取历史任务
     *
     * @param id 任务编号
     * @return 历史任务
     */
    public static HistoricTaskInstance getHistoricTask(String id) {
        return bpmTaskService.getHistoricTask(id);
    }

    /**
     * 获取指定状态的名称
     *
     * @param status 状态值
     * @return 如果状态值为null，返回空字符串；如果匹配，返回对应的名称；否则，返回状态值本身
     */
    public static String getStatusName(Integer status) {
        if (status == null) {
            return "";
        }

        BpmTaskStatusEnum e = BpmTaskStatusEnum.valueOf(status);
        return e == null ? status.toString() : e.getName();
    }

    /**
     * 判断状态是否指定状态之一
     *
     * @param status 状态值
     * @param array 多个指定状态枚举
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean inStatus(Integer status, BpmTaskStatusEnum... array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].getStatus().equals(status)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 获取最近结束的任务
     *
     * @param tasks 任务列表
     * @return 如果存在，返回最近结束的任务；否则，返回null
     */
    public static HistoricTaskInstance getLatestTask(List<HistoricTaskInstance> tasks) {
        for (int i = tasks.size() - 1; i >= 0; i++) {
            HistoricTaskInstance task = tasks.get(i);
            if (task.getEndTime() == null) {
                continue;
            }

            return task;
        }

        return null;
    }

    /**
     * 判断任务是否发起节点
     *
     * @param taskKey 任务定义key
     * @return 如果是，返回true；否则，返回false
     */
    public static boolean isStartNode(String taskKey) {
        return START_NODE.equals(taskKey);
    }

    @SuppressWarnings("unchecked")
    public static List<FormJson> getTaskFormDatas(TaskInfo task) {
        Object o = task.getTaskLocalVariables().get(TASK_FORM_DATAS);
        if (o == null) {
            return Collections.EMPTY_LIST;
        }
        return JsonUtils.parseArray(o.toString(), FormJson.class);
    }

    /**
     * 获取指定流程当前任务
     *
     * @param processInstanceId 流程实例编号，不允许为空
     * @return 返回当前运行的任务，如果有多个，返回第一个
     */
    public static BpmTaskBaseInfo getCurrentTask(String processInstanceId) {
        Assert.notNull(processInstanceId, "processInstanceId 不能为空");
        TaskQuery taskQuery = taskService.createTaskQuery().processInstanceId(processInstanceId).active();
        List<Task> tasks = taskQuery.list();
        if (CollUtil.isNotEmpty(tasks)) {
            return convertTask(tasks.get(0));
        }
        return null;
    }

    private static BpmTaskBaseInfo convertTask(Task task) {
        if (task == null) {
            return null;
        }

        BpmTaskBaseInfo info = new BpmTaskBaseInfo();
        info.setId(task.getId());
        info.setName(task.getName());
        info.setPriority(task.getPriority());
        info.setOwner(task.getOwner());
        info.setAssignee(task.getAssignee());
        info.setProcessInstanceId(task.getProcessInstanceId());
        info.setExecutionId(task.getExecutionId());
        info.setTaskDefinitionId(task.getTaskDefinitionId());
        info.setTaskDefinitionKey(task.getTaskDefinitionKey());
        info.setCreateTime(task.getCreateTime());
        info.setDueDate(task.getDueDate());
        info.setClaimDate(task.getClaimTime());
        return info;
    }
}
