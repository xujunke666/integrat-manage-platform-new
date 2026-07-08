package cn.iocoder.yudao.module.bpm.api.event;

import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * BPM流程启动事件
 * 在BPM流程实例创建成功后发布，用于解耦BPM与业务模块
 *
 * @author shiyi
 */
@Getter
public class BpmProcessStartEvent extends ApplicationEvent {

    /**
     * 流程定义Key：如 XMBGL-XMQD（项目启动）
     */
    @NotNull(message = "流程定义Key不能为空")
    private final String processDefinitionKey;

    /**
     * 流程实例ID：由BPM引擎生成
     */
    @NotNull(message = "流程实例ID不能为空")
    private final String processInstanceId;

    /**
     * 业务Key：对应业务表主键
     */
    private final String businessKey;

    /**
     * 业务类型标识
     */
    private final BpmBusinessTypeEnum businessType;

    /**
     * 发起人用户ID
     */
    @NotNull(message = "发起人用户ID不能为空")
    private final Long userId;

    /**
     * 流程变量（可选）
     */
    private final Map<String, Object> processVariables;

    /**
     * 事件时间
     */
    private final LocalDateTime eventTime;

    public BpmProcessStartEvent(Object source,
                                String processDefinitionKey,
                                String processInstanceId,
                                String businessKey,
                                BpmBusinessTypeEnum businessType,
                                Long userId,
                                Map<String, Object> processVariables) {
        super(source);
        this.processDefinitionKey = processDefinitionKey;
        this.processInstanceId = processInstanceId;
        this.businessKey = businessKey;
        this.businessType = businessType;
        this.userId = userId;
        this.processVariables = processVariables;
        this.eventTime = LocalDateTime.now();
    }

    public BpmProcessStartEvent(String processDefinitionKey,
                                String processInstanceId,
                                String businessKey,
                                BpmBusinessTypeEnum businessType,
                                Long userId,
                                Map<String, Object> processVariables) {
        this(new Object(), processDefinitionKey, processInstanceId, businessKey, businessType, userId, processVariables);
    }
}