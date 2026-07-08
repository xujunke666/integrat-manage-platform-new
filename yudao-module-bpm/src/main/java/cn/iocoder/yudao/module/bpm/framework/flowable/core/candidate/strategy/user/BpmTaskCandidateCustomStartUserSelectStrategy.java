package cn.iocoder.yudao.module.bpm.framework.flowable.core.candidate.strategy.user;

import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.candidate.BpmTaskCandidateStrategy;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.enums.BpmTaskCandidateStrategyEnum;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.delegate.DelegateExecution;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Map;
import java.util.Set;


/**
 * 发起人自选审批人 {@link BpmTaskCandidateCustomStartUserSelectStrategy} 实现类
 *
 * @author ShiYi
 */
@Component
public class BpmTaskCandidateCustomStartUserSelectStrategy implements  BpmTaskCandidateStrategy{
    @Override
    public BpmTaskCandidateStrategyEnum getStrategy() {
        //TODO 发起人自选审批人对应策略枚举
        return BpmTaskCandidateStrategyEnum.START_USER_SELECT_APPROVE_USER;
    }

    @Override
    public void validateParam(String param) {
        // 不需要校验，审批人由发起人提交时动态选择
    }

    /**
     * 发起人自选审批人的参数由前端动态传入，部署时不检查参数
     */
    @Override
    public boolean isParamRequired() {
        return false;
    }

    /**
     * 运行态：流程流转到该节点时触发
     */
    @Override
    public Set<Long> calculateUsersByTask(DelegateExecution execution, String param) {
        //TODO  1. 从变量池捞出前端传来的大 Map
        Object mapObj = execution.getVariable("dynamicAssigneeMap");
        if (null == mapObj || !(mapObj instanceof Map)) {
            throw new RuntimeException("流程流转异常：未找到自选审批人数据配置(dynamicAssigneeMap)！");
        }
        @SuppressWarnings("unchecked")
        Map<String, Object> assigneesMap = (Map<String, Object>) mapObj;
        //TODO  2. 获取当前正在执行的节点 ID
        String currentActivityId = execution.getCurrentActivityId();
        //TODO  3. 根据当前的节点 ID，从 map 中获取对应的审批人
        Object userIdObj = assigneesMap.get(currentActivityId);
        if (userIdObj == null){
            throw new RuntimeException("流程流转异常：未找到自选审批人数据配置(dynamicAssigneeMap)！");
        }
        //TODO  4. 根据CollectionUtils的方法进行返回
        return  CollectionUtils.toLinkedHashSet(Long.class, userIdObj);
    }
    /**
     * 预测态：流程未启动时，根据前端传的草稿变量模拟预测
     */
    @Override
    public Set<Long> calculateUsersByActivity(BpmnModel bpmnModel, String activityId,
                                              String param, Long startUserId, String processDefinitionId,
                                              Map<String, Object> processVariables){

        // 还没发车，数据全在 processVariables 里，如果没传，直接返回空集合
        if (processVariables == null) {
            return Collections.emptySet();
        }

        Object mapObj = processVariables.get("dynamicAssigneeMap");
        if (mapObj == null || !(mapObj instanceof Map)) {
            return Collections.emptySet();
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> assigneesMap = (Map<String, Object>) mapObj;

        // 这里注意：用入参传过来的 activityId 去查
        Object userIdObj = assigneesMap.get(activityId);
        if (userIdObj == null) {
            return Collections.emptySet();
        }

        return CollectionUtils.toLinkedHashSet(Long.class, userIdObj);

    }
}
