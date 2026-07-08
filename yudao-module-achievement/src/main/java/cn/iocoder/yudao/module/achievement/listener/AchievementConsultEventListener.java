package cn.iocoder.yudao.module.achievement.listener;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.achievement.service.consult.AchievementConsultService;
import cn.iocoder.yudao.module.achievement.util.ProcessUtil;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_CONSULT;

/**
 * 技术咨询流程事件监听器
 *
 * @author wang
 */
@Component
@Slf4j
public class AchievementConsultEventListener {
    @Resource
    AchievementConsultService achievementConsultService;

    /**
     * 监听流程事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessStatusEvent(BpmProcessInstanceStatusEvent event) {
        if (!PDK_CONSULT.equals(event.getProcessDefinitionKey())) {
            return;
        }

        log.debug("【技术咨询】流程事件：{}", JsonUtils.toJsonString(event));
        if (!ProcessUtil.isProcessEnd(event.getStatus())){
            log.warn("【技术咨询】错误的流程({})结束状态: {}", event.getId(), event.getStatus());
            return;
        }

        achievementConsultService.updateProcessStatusAndFormData(event.getId(),
                event.getStatus(), ProcessUtil.getFormDataList(event.getId()));
    }

}
