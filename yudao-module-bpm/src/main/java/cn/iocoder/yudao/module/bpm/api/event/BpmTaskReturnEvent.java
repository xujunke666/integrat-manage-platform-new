package cn.iocoder.yudao.module.bpm.api.event;

import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 任务回退事件
 * 在任务回退操作完成时发布，用于业务状态回滚
 *
 * @author shiyi
 */
@Getter
public class BpmTaskReturnEvent extends ApplicationEvent {

    /**
     * 任务ID
     */
    @NotNull(message = "任务ID不能为空")
    private final String taskId;

    /**
     * 流程实例ID
     */
    @NotNull(message = "流程实例ID不能为空")
    private final String processInstanceId;

    /**
     * 流程定义Key
     */
    @NotNull(message = "流程定义Key不能为空")
    private final String processDefinitionKey;

    /**
     * 业务Key
     */
    private final String businessKey;

    /**
     * 业务类型标识
     */
    private final BpmBusinessTypeEnum businessType;

    /**
     * 操作用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private final Long userId;

    /**
     * 回退目标节点Key
     */
    @NotNull(message = "回退目标节点不能为空")
    private final String targetTaskDefinitionKey;

    /**
     * 回退原因
     */
    private final String reason;

    /**
     * 事件时间
     */
    private final LocalDateTime eventTime;

    public BpmTaskReturnEvent(Object source,
                              String taskId,
                              String processInstanceId,
                              String processDefinitionKey,
                              String businessKey,
                              BpmBusinessTypeEnum businessType,
                              Long userId,
                              String targetTaskDefinitionKey,
                              String reason) {
        super(source);
        this.taskId = taskId;
        this.processInstanceId = processInstanceId;
        this.processDefinitionKey = processDefinitionKey;
        this.businessKey = businessKey;
        this.businessType = businessType;
        this.userId = userId;
        this.targetTaskDefinitionKey = targetTaskDefinitionKey;
        this.reason = reason;
        this.eventTime = LocalDateTime.now();
    }

    public BpmTaskReturnEvent(String taskId,
                              String processInstanceId,
                              String processDefinitionKey,
                              String businessKey,
                              BpmBusinessTypeEnum businessType,
                              Long userId,
                              String targetTaskDefinitionKey,
                              String reason) {
        this(new Object(), taskId, processInstanceId, processDefinitionKey, businessKey, businessType, userId, targetTaskDefinitionKey, reason);
    }
}