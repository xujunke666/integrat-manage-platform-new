package cn.iocoder.yudao.module.bpm.framework.flowable.core.listener;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.candidate.BpmTaskCandidateInvoker;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.util.FlowableUtils;
import cn.iocoder.yudao.module.bpm.service.task.BpmProcessInstanceService;
import cn.iocoder.yudao.module.bpm.service.task.BpmTaskService;
import org.flowable.bpmn.model.FlowElement;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Set;

import static cn.iocoder.yudao.module.bpm.framework.flowable.core.listener.BpmNotifyTaskDelegate.BEAN_NAME;
/**
 * 处理知会用户的 {@link JavaDelegate} 的实现类
 * <p>
 * 目前只有仿钉钉/飞书模式的【抄送节点】使用
 *
 * @author jason
 */
@Component(BEAN_NAME)
public class BpmNotifyTaskDelegate implements JavaDelegate {

    public static final String BEAN_NAME = "bpmNotifyTaskDelegate";

    @Resource
    private BpmTaskCandidateInvoker taskCandidateInvoker;

    // 这里用的是 taskService
    @Resource
    private BpmTaskService taskService;

    @Override
    public void execute(DelegateExecution execution) {
        // 1. 计算知会人
        Set<Long> calculatedUserIds = taskCandidateInvoker.calculateUsersByTask(execution);
        // 2. 如果没有配置知会人，则默认知会发起人
        Set<Long> notifyUserIds = calculatedUserIds;
        if (CollUtil.isEmpty(notifyUserIds)) {
            ProcessInstance processInstance = SpringUtil.getBean(BpmProcessInstanceService.class)
                    .getProcessInstance(execution.getProcessInstanceId());
            if (processInstance != null) {
                notifyUserIds = Collections.singleton(Long.valueOf(processInstance.getStartUserId()));
            }
        }
        if (CollUtil.isEmpty(notifyUserIds)) {
            return;
        }
        // 3. 为每个知会人创建一个"待确认"的任务
        FlowElement currentFlowElement = execution.getCurrentFlowElement();
        final Set<Long> finalNotifyUserIds = notifyUserIds;
        final String processInstanceId = execution.getProcessInstanceId();
        final String activityId = currentFlowElement.getId();
        final String activityName = currentFlowElement.getName();
        FlowableUtils.execute(execution.getTenantId(), () ->
                taskService.createNotifyTasks(
                        finalNotifyUserIds,
                        processInstanceId,
                        activityId,
                        activityName
                ));
    }
}
