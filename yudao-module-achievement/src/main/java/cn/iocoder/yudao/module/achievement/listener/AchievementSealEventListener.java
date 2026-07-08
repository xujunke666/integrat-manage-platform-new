package cn.iocoder.yudao.module.achievement.listener;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.achievement.enums.SealStatusEnum;
import cn.iocoder.yudao.module.achievement.service.seal.AchievementSealService;
import cn.iocoder.yudao.module.achievement.util.ProcessUtil;
import cn.iocoder.yudao.module.achievement.util.BpmTaskBaseInfo;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_SEAL;

/**
 * 技术成果用印申请流程事件监听器
 *
 * @author wang
 * @since 2026-05-06
 */
@Component
@Slf4j
public class AchievementSealEventListener {
    @Resource
    AchievementSealService achievementSealService;

    /**
     * 监听流程事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessStatusEvent(BpmProcessInstanceStatusEvent event) {
        if (!PDK_SEAL.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术成果用印申请】流程事件：{}", JsonUtils.toJsonString(event));

        if (!ProcessUtil.isProcessEnd(event.getStatus())){
            log.warn("【技术成果用印申请】错误的流程({})结束状态: {}", event.getId(), event.getStatus());
            return;
        }

        achievementSealService.updateProcessStatusAndFormData(event.getId(),
                event.getStatus(), ProcessUtil.getFormDataList(event.getId()));
    }

    /**
     * 监听任务完成事件
     *
     * @param event
     */
    @EventListener(classes = BpmTaskCompletedEvent.class)
    public void onTaskComplete(BpmTaskCompletedEvent event) {
        if (!PDK_SEAL.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术成果用印申请】任务完成事件：{}", JsonUtils.toJsonString(event));
        BpmTaskBaseInfo task = ProcessUtil.getCurrentTask(event.getProcessInstanceId());
        log.debug("【技术成果用印申请】当前任务：{}", task == null ? "没有了" : JsonUtils.toJsonString(task));
        if (isWaitingUploadTask(task)) {
            achievementSealService.updateProcessStatusAndFormData(event.getProcessInstanceId(),
                    SealStatusEnum.WAIT_UPLOAD.getStatus(), null);
        }
    }

    private boolean isWaitingUploadTask(BpmTaskBaseInfo task) {
        return task != null && "盖章件上传".equals(task.getName());
    }
}
