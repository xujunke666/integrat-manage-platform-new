package cn.iocoder.yudao.module.bpm.framework.flowable.core.event;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import cn.iocoder.yudao.module.bpm.api.event.*;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.enums.BpmnVariableConstants;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.util.Map;

/**
 * BPM 统一事件发布器
 * 集中管理所有BPM相关事件的发布，确保事务一致性
 *
 * @author shiyi
 */
@AllArgsConstructor
@Validated
public class BpmEventPublisher {

    private final ApplicationEventPublisher publisher;

    /**
     * 发布流程实例状态事件
     */
    public void sendProcessInstanceResultEvent(@Valid BpmProcessInstanceStatusEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 发布流程启动事件
     */
    public void sendProcessStartEvent(@Valid BpmProcessStartEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 发布任务完成事件
     */
    public void sendTaskCompletedEvent(@Valid BpmTaskCompletedEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 发布任务委派事件
     */
    public void sendTaskDelegateEvent(@Valid BpmTaskDelegateEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 发布任务转派事件
     */
    public void sendTaskTransferEvent(@Valid BpmTaskTransferEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 发布任务回退事件
     */
    public void sendTaskReturnEvent(@Valid BpmTaskReturnEvent event) {
        publisher.publishEvent(event);
    }

    /**
     * 从流程变量中解析业务类型
     *
     * @param processVariables 流程实例变量
     * @return 业务类型枚举，未设置时返回 null
     */
    public static BpmBusinessTypeEnum resolveBusinessType(Map<String, Object> processVariables) {
        if (CollUtil.isEmpty(processVariables)) {
            return null;
        }
        String code = (String) processVariables.get(BpmnVariableConstants.PROCESS_INSTANCE_VARIABLE_BUSINESS_TYPE);
        if (StrUtil.isBlank(code)) {
            return null;
        }
        return BpmBusinessTypeEnum.valueOfCode(code);
    }
}