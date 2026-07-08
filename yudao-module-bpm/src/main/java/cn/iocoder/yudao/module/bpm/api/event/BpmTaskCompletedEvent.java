package cn.iocoder.yudao.module.bpm.api.event;

import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 任务完成事件
 * 在任务审批完成时发布，用于业务模块处理任务级业务逻辑
 *
 * @author shiyi
 */
@Getter
public class BpmTaskCompletedEvent extends ApplicationEvent {

    /**
     * 任务ID
     */
    @NotNull(message = "任务ID不能为空")
    private final String taskId;

    /**
     * 任务定义Key（节点标识符，如 "tech_director_review"）
     */
    @NotNull(message = "任务定义Key不能为空")
    private final String taskDefinitionKey;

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
    private final Long userId;

    /**
     * 审批意见
     */
    private final String comment;

    /**
     * 任务状态
     */
    private final Integer taskStatus;

    /**
     * 事件时间
     */
    private final LocalDateTime eventTime;

    public BpmTaskCompletedEvent(Object source,
                                 String taskId,
                                 String taskDefinitionKey,
                                 String processInstanceId,
                                 String processDefinitionKey,
                                 String businessKey,
                                 BpmBusinessTypeEnum businessType,
                                 Long userId,
                                 String comment,
                                 Integer taskStatus) {
        super(source);
        this.taskId = taskId;
        this.taskDefinitionKey = taskDefinitionKey;
        this.processInstanceId = processInstanceId;
        this.processDefinitionKey = processDefinitionKey;
        this.businessKey = businessKey;
        this.businessType = businessType;
        this.userId = userId;
        this.comment = comment;
        this.taskStatus = taskStatus;
        this.eventTime = LocalDateTime.now();
    }

    public BpmTaskCompletedEvent(String taskId,
                                 String taskDefinitionKey,
                                 String processInstanceId,
                                 String processDefinitionKey,
                                 String businessKey,
                                 BpmBusinessTypeEnum businessType,
                                 Long userId,
                                 String comment,
                                 Integer taskStatus) {
        this(new Object(), taskId, taskDefinitionKey, processInstanceId, processDefinitionKey, businessKey, businessType, userId, comment, taskStatus);
    }
}