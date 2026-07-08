package cn.iocoder.yudao.module.achievement.listener;

import cn.iocoder.yudao.module.achievement.service.review.AchievementReviewService;
import cn.iocoder.yudao.module.achievement.util.ProcessUtil;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.util.FlowableUtils;
import cn.iocoder.yudao.module.bpm.service.task.BpmProcessInstanceService;
import cn.iocoder.yudao.module.bpm.service.task.BpmTaskService;
import com.google.common.collect.ImmutableSet;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEntityEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.engine.delegate.event.AbstractFlowableEngineEventListener;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Set;

import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_REVIEW;

@Slf4j
@Component
public class AchievementReviewListener extends AbstractFlowableEngineEventListener {
    public static final Set<FlowableEngineEventType> PROCESS_INSTANCE_EVENTS = ImmutableSet.<FlowableEngineEventType>builder()
            .add(FlowableEngineEventType.PROCESS_COMPLETED)
            .build();

    @Resource
    @Lazy
    AchievementReviewService achievementReviewService;

    @Resource
    @Lazy
    private BpmProcessInstanceService processInstanceService;

    @Resource
    @Lazy
    private BpmTaskService taskService;

    public AchievementReviewListener() {
        super(PROCESS_INSTANCE_EVENTS);
    }

    @Override
    protected void processCompleted(FlowableEngineEntityEvent event) {
        ProcessInstance processInstance = (ProcessInstance) event.getEntity();
        if (processInstance == null || !PDK_REVIEW.equals(processInstance.getProcessDefinitionKey())) {
            return;
        }

        log.debug("流程事件：流程完成，流程实例 {}, variables: {}", processInstance.getId(), processInstance.getProcessVariables());
//        Integer status = FlowableUtils.getProcessInstanceStatus(processInstance);
//        if (!ProcessUtil.isProcessEnd(status)){
//            log.warn("【技术成果审查】错误的流程({})结束状态: {}", processInstance.getId(), status);
//            return;
//        }
//
//        achievementReviewService.updateProcessStatusAndFormData(processInstance.getProcessInstanceId(),
//                status, ProcessUtil.getFormDataList(processInstance.getProcessInstanceId()));
    }

}
