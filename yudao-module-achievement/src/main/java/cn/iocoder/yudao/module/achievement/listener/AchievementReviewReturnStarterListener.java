package cn.iocoder.yudao.module.achievement.listener;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.achievement.service.review.AchievementReviewService;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.delegate.TaskListener;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.service.delegate.DelegateTask;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.RETURN_STARTER_TASK_NOT_FOUND;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.TASK_COMPLETE_EVENT;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.TASK_CREATE_EVENT;

/**
 * 退回发起人监听器
 *
 * @author wang
 * @since 2026-04-14
 */
@Component
@Slf4j
public class AchievementReviewReturnStarterListener implements TaskListener {
    @Resource
    private AchievementReviewService achievementReviewService;

    @Override
    public void notify(DelegateTask delegateTask) {
        if (log.isDebugEnabled()) {
            log.debug("[execute][task({}) 被调用: {}", delegateTask.getId(), JsonUtils.toJsonString(delegateTask));
        }

        if (TASK_CREATE_EVENT.equals(delegateTask.getEventName())) {
            achievementReviewService.createReviseTask(delegateTask);
        } else if (TASK_COMPLETE_EVENT.equals(delegateTask.getEventName())) {
            achievementReviewService.submitReviseTask(delegateTask);
        }
    }
}
