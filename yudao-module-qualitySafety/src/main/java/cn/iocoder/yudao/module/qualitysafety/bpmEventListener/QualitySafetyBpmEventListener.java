package cn.iocoder.yudao.module.qualitysafety.bpmEventListener;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.qualitysafety.businessHandler.QualitySafetyBpmBusinessDispatcher;
import cn.iocoder.yudao.module.qualitysafety.businessHandler.QualitySafetyBpmBusinessHandler;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 人员管理 BPM 事件监听器
 * 统一监听所有人员相关业务的流程事件，通过 BpmBusinessDispatcher 分发给对应的业务处理
 */
@Component
@Slf4j
public class QualitySafetyBpmEventListener {

    @Resource
    private QualitySafetyBpmBusinessDispatcher dispatcher;

    @Resource
    private RuntimeService runtimeService;

    @Resource
    private TaskService taskService;

    /**
     * 判断是否为人员模块业务
     */
    private boolean isQualitySafetyBusiness(String processDefinitionKey) {
        if (processDefinitionKey == null) {
            return false;
        }
        return processDefinitionKey.startsWith("XMBGL-ZLAQGL-");
    }

    /**
     * 监听流程实例状态变更事件（流程结束时触发）
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessCompleted(BpmProcessInstanceStatusEvent event) {
        if (!isQualitySafetyBusiness(event.getProcessDefinitionKey())) {
            return;
        }

        Integer status = event.getStatus();
        if (status == null) {
            return;
        }

        String statusDesc;
        if (BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.APPROVE.getDesc();
            log.info("QualitySafety 流程审批通过：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.REJECT.getDesc();
            log.info("QualitySafety 流程审批驳回：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.CANCEL.getDesc();
            log.info("QualitySafety 流程取消：processInstanceId={}", event.getId());
        } else {
            return;
        }

        QualitySafetyBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }
        handler.updateStatusAndFormData(statusDesc, event.getId(), event.getReason());
    }

    /**
     * 监听任务完成事件（每个审批节点完成时触发）
     */
    @EventListener(classes = BpmTaskCompletedEvent.class)
    public void onTaskCompleted(BpmTaskCompletedEvent event) {
        if (!isQualitySafetyBusiness(event.getProcessDefinitionKey())) {
            return;
        }

        Integer taskStatus = event.getTaskStatus();
        if (taskStatus == null) {
            taskStatus = BpmTaskStatusEnum.APPROVE.getStatus();
        }

        if (!BpmTaskStatusEnum.APPROVE.getStatus().equals(taskStatus)) {
            return;
        }

        if (isInitiatorStartTask(event) || isLastApprovalTask(event)) {
            return;
        }

        QualitySafetyBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }

        String status = BpmProcessInstanceStatusEnum.RUNNING.getDesc();
        handler.updateStatusAndFormData(status, event.getProcessInstanceId(), event.getComment());
    }

    /**
     * 判断是否为发起人启动任务
     */
    private boolean isInitiatorStartTask(BpmTaskCompletedEvent event) {
        String taskDefinitionKey = event.getTaskDefinitionKey();
        if (taskDefinitionKey == null) {
            return false;
        }
        String lowerKey = taskDefinitionKey.toLowerCase();
        return lowerKey.contains("start") ||
                lowerKey.endsWith("startuser") ||
                lowerKey.endsWith("initiator") ||
                lowerKey.endsWith("startevent");
    }

    /**
     * 判断是否为最后一个审批任务
     */
    private boolean isLastApprovalTask(BpmTaskCompletedEvent event) {
        try {
            List<Task> activeTasks = taskService.createTaskQuery()
                    .processInstanceId(event.getProcessInstanceId())
                    .active()
                    .list();
            return CollUtil.isEmpty(activeTasks);
        } catch (Exception e) {
            log.warn("判断是否为最后一个审批任务失败：processInstanceId={}", event.getProcessInstanceId());
            return false;
        }
    }
}
