package cn.iocoder.yudao.module.achievement.listener;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.achievement.service.review.AchievementReviewService;
import cn.iocoder.yudao.module.achievement.util.ProcessUtil;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskReturnEvent;
import lombok.extern.slf4j.Slf4j;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_REVIEW;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROCESS_RETURN_TASK_ILLEGAL;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getHistoricTaskSimpleListByProcessInstanceId;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getLatestTask;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.isStartNode;

/**
 * 技术成果审查流程事件监听器
 *
 * @author wang
 * @since 2026-04-30
 */
@Component
@Slf4j
public class AchievementReviewEventListener {
    @Resource
    AchievementReviewService achievementReviewService;

    /**
     * 监听流程事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessStatusEvent(BpmProcessInstanceStatusEvent event) {
        if (!PDK_REVIEW.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术成果审查】流程事件：{}", JsonUtils.toJsonString(event));
        // 流程退回事件
        if (ProcessUtil.isReturn(event.getStatus())) {
            log.info("【技术成果审查】流程退回");

            List<HistoricTaskInstance> tasks = getHistoricTaskSimpleListByProcessInstanceId(event.getId());
            if (CollectionUtil.isEmpty(tasks)) {
                log.error("流程异常：退回状态下，历史任务应该不为空(流程实例id={})", event.getId());
                throw exception(PROCESS_RETURN_TASK_ILLEGAL);
            }

            HistoricTaskInstance prevTask = getLatestTask(tasks);
            if (prevTask == null) {
                throw exception(RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND, event.getId());
            }

            return;
        }

        if (!ProcessUtil.isProcessEnd(event.getStatus())){
            log.warn("【技术成果审查】错误的流程({})结束状态: {}", event.getId(), event.getStatus());
            return;
        }

        achievementReviewService.updateProcessStatusAndFormData(event.getId(),
                event.getStatus(), ProcessUtil.getFormDataList(event.getId()));
    }

    /**
     * 监听任务回退事件
     *
     * @param event
     */
    @EventListener(classes = BpmTaskReturnEvent.class)
    public void onTaskReturn(BpmTaskReturnEvent event) {
        if (!PDK_REVIEW.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术成果审查】任务回退事件：{}", JsonUtils.toJsonString(event));
        // 退回发起人
        if (isStartNode(event.getTargetTaskDefinitionKey())) {
            achievementReviewService.createReviseTask(event);
        }
    }

    /**
     * 监听任务完成事件
     *
     * @param event
     */
    @EventListener(classes = BpmTaskCompletedEvent.class)
    public void onTaskComplete(BpmTaskCompletedEvent event) {
        if (!PDK_REVIEW.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术成果审查】任务完成事件：{}", JsonUtils.toJsonString(event));
        // 发起人提交修订稿
        if (isStartNode(event.getTaskDefinitionKey())) {
            achievementReviewService.submitReviseTask(event);
        }
    }
}
