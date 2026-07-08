package cn.iocoder.yudao.module.bpm.api.event;

import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 任务委派事件
 * 在任务委派操作完成时发布，用于记录操作历史
 *
 * @author shiyi
 */
@Getter
public class BpmTaskDelegateEvent extends ApplicationEvent {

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
     * 原处理人用户ID
     */
    @NotNull(message = "原处理人用户ID不能为空")
    private final Long originalUserId;

    /**
     * 新处理人用户ID（被委派人）
     */
    @NotNull(message = "新处理人用户ID不能为空")
    private final Long delegateUserId;

    /**
     * 委派原因
     */
    private final String reason;

    /**
     * 事件时间
     */
    private final LocalDateTime eventTime;

    public BpmTaskDelegateEvent(Object source,
                                String taskId,
                                String processInstanceId,
                                String processDefinitionKey,
                                String businessKey,
                                BpmBusinessTypeEnum businessType,
                                Long originalUserId,
                                Long delegateUserId,
                                String reason) {
        super(source);
        this.taskId = taskId;
        this.processInstanceId = processInstanceId;
        this.processDefinitionKey = processDefinitionKey;
        this.businessKey = businessKey;
        this.businessType = businessType;
        this.originalUserId = originalUserId;
        this.delegateUserId = delegateUserId;
        this.reason = reason;
        this.eventTime = LocalDateTime.now();
    }

    public BpmTaskDelegateEvent(String taskId,
                                String processInstanceId,
                                String processDefinitionKey,
                                String businessKey,
                                BpmBusinessTypeEnum businessType,
                                Long originalUserId,
                                Long delegateUserId,
                                String reason) {
        this(new Object(), taskId, processInstanceId, processDefinitionKey, businessKey, businessType, originalUserId, delegateUserId, reason);
    }
}