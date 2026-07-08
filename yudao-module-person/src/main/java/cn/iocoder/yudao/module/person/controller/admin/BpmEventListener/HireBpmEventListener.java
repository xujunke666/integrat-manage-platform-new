package cn.iocoder.yudao.module.person.controller.admin.BpmEventListener;

import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.enums.process.BpmProcessStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;

import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;
import cn.iocoder.yudao.module.person.dal.mysql.hire.HireMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * 招聘管理 BPM 事件监听器
 * 监听流程实例状态变更，同步更新招聘管理审批状态
 * 加入ProcessDefinitionKey判断，减少db压力，优化不必要查询
 * @author shiyi
 */
@Component
@Slf4j
public class HireBpmEventListener {

    @Resource
    private HireMapper hireMapper;

    /**
     * 监听流程审批通过事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessApproved(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.RYZP.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(event.getStatus())) {
            return;
        }
//        handleProcessEnd(event, BpmProcessStatusEnum.APPROVED);
    }

    /**
     * 监听流程审批驳回事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessRejected(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.RYZP.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(event.getStatus())) {
            return;
        }
//        handleProcessEnd(event, BpmProcessStatusEnum.REJECTED);
    }

    /**
     * 监听流程取消事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessCancelled(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.RYZP.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(event.getStatus())) {
            return;
        }
//        handleProcessEnd(event, BpmProcessStatusEnum.CANCELLED);
    }

    /**
     * 统一的流程结束处理逻辑
     *
     * @param event     BPM 事件
     * @param newStatus 业务状态
     */
    private void handleProcessEnd(BpmProcessInstanceStatusEvent event, BpmProcessStatusEnum newStatus) {
        // 根据 processInstanceId 反查业务表，如果没有数据则不是项目流程，直接返回
        HireDO hire = hireMapper.selectOne(
                new LambdaQueryWrapper<HireDO>()
                        .eq(HireDO::getProcessInstanceId, event.getId())
        );
        if (hire == null) {
            log.debug("流程实例 {} 无对应招聘管理记录，跳过处理", event.getId());
            return;
        }

        log.info("招聘流程状态变更：hireId={}, processInstanceId={}, oldStatus={}, newStatus={}",
                hire.getId(), event.getId(), hire.getProcessStatus(), newStatus.getStatus());

        hire.setProcessStatus(newStatus.getStatus());
        hireMapper.updateById(hire);

        log.info("招聘流程状态变更完成：hireId={}", hire.getId());
    }
}
