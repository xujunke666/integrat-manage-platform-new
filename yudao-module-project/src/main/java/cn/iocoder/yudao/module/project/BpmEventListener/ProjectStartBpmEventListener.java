package cn.iocoder.yudao.module.project.BpmEventListener;

import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectProgressPlanDo;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectStartInfoDo;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectProgressPlanMapper;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectStartInfoMapper;
import cn.iocoder.yudao.module.project.enums.ProjectProcessStatusEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * 项目启动 BPM 事件监听器
 * 监听流程实例状态变更，同步更新项目启动表和进度计划表的审批状态
 *
 * @author shiyi
 */
@Component
@Slf4j
public class ProjectStartBpmEventListener {

    @Resource
    private ProjectStartInfoMapper projectStartInfoMapper;

    @Resource
    private ProjectProgressPlanMapper projectProgressPlanMapper;

    /**
     * 监听流程审批通过事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessApproved(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.XMBGL_XMQD.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(event.getStatus())) {
            return;
        }
        handleProcessEnd(event, ProjectProcessStatusEnum.APPROVED);
    }

    /**
     * 监听流程审批驳回事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessRejected(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.XMBGL_XMQD.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(event.getStatus())) {
            return;
        }
        handleProcessEnd(event, ProjectProcessStatusEnum.REJECTED);
    }

    /**
     * 监听流程取消事件
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessCancelled(BpmProcessInstanceStatusEvent event) {
        if (!Objects.equals(event.getProcessDefinitionKey(), BpmTableTypeEnum.XMBGL_XMQD.getType())) {
            return;
        }
        if (!BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(event.getStatus())) {
            return;
        }
        handleProcessEnd(event, ProjectProcessStatusEnum.CANCELLED);
    }

    /**
     * 统一的流程结束处理逻辑
     *
     * @param event     BPM 事件
     * @param newStatus 业务状态
     */
    private void handleProcessEnd(BpmProcessInstanceStatusEvent event, ProjectProcessStatusEnum newStatus) {
        // 根据 processInstanceId 反查业务表，如果没有数据则不是项目流程，直接返回
        ProjectStartInfoDo project = projectStartInfoMapper.selectOne(
                new LambdaQueryWrapper<ProjectStartInfoDo>()
                        .eq(ProjectStartInfoDo::getProcessInstanceId, event.getId())
        );
        if (project == null) {
            log.debug("流程实例 {} 无对应项目启动记录，跳过处理", event.getId());
            return;
        }

        log.info("项目流程状态变更：projectId={}, processInstanceId={}, oldStatus={}, newStatus={}",
                project.getId(), event.getId(), project.getProcessStatus(), newStatus.getStatus());

        // 1. 更新项目启动表状态
        project.setProcessStatus(newStatus.getStatus());
        projectStartInfoMapper.updateById(project);

        // 2. 批量更新该项目下所有进度计划的审批状态（含所有父子节点）
        projectProgressPlanMapper.update(
                new LambdaUpdateWrapper<ProjectProgressPlanDo>()
                        .eq(ProjectProgressPlanDo::getProjectId, project.getId())
                        .set(ProjectProgressPlanDo::getProcessStatus, newStatus.getStatus())
        );

        log.info("项目流程状态变更完成：projectId={}", project.getId());
    }
}
