package cn.iocoder.yudao.module.person.bpmEventListener;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;

import cn.iocoder.yudao.module.person.businessHandler.PersonBpmBusinessDispatcher;
import cn.iocoder.yudao.module.person.businessHandler.PersonBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormJson;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 人员管理 BPM 事件监听器
 * 统一监听所有人员相关业务的流程事件，通过 BpmBusinessDispatcher 分发给对应的业务处理
 * */
@Component
@Slf4j
public class PersonBpmEventListener {

    @Resource
    private PersonBpmBusinessDispatcher dispatcher;

    @Resource
    private RuntimeService runtimeService;

    @Resource
    private TaskService taskService;

    /**
     * 判断是否为人员模块业务
     */
    private boolean isPersonBusiness(String processDefinitionKey) {
        if (processDefinitionKey == null) {
            return false;
        }
        return processDefinitionKey.startsWith("RYGL-");
    }

    /**
     * 监听流程实例状态变更事件（流程结束时触发）
     */
    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessCompleted(BpmProcessInstanceStatusEvent event) {
        if (!isPersonBusiness(event.getProcessDefinitionKey())) {
            return;
        }

        Integer status = event.getStatus();
        if (status == null) {
            return;
        }

        String statusDesc;
        if (BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.APPROVE.getDesc();
            log.info("person 流程审批通过：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.REJECT.getDesc();
            log.info("person 流程审批驳回：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.CANCEL.getDesc();
            log.info("person 流程取消：processInstanceId={}", event.getId());
        } else {
            return;
        }

        PersonBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }
        FormData formData = extractFormData(event.getId());
        handler.updateStatusAndFormData(statusDesc, formData, event.getId(),event.getReason());
    }

    /**
     * 监听任务完成事件（每个审批节点完成时触发）
     * */
    @EventListener(classes = BpmTaskCompletedEvent.class)
    public void onTaskCompleted(BpmTaskCompletedEvent event) {
        if (!isPersonBusiness(event.getProcessDefinitionKey())) {
            return;
        }

        Integer taskStatus = event.getTaskStatus();
        if (taskStatus == null) {
            taskStatus = BpmTaskStatusEnum.APPROVE.getStatus();
        }

        if (!BpmTaskStatusEnum.APPROVE.getStatus().equals(taskStatus)) {
            return;
        }

        if (isInitiatorStartTask(event) || isLastApprovalTask(event)) {
            return;
        }

        PersonBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }

        String status = BpmProcessInstanceStatusEnum.RUNNING.getDesc();
        FormData formData = extractFormData(event.getProcessInstanceId());
        handler.updateStatusAndFormData(status, formData, event.getProcessInstanceId(), event.getComment());
    }

    /**
     * 判断是否为发起人启动任务
     */
    private boolean isInitiatorStartTask(BpmTaskCompletedEvent event) {
        String taskDefinitionKey = event.getTaskDefinitionKey();
        if (taskDefinitionKey == null) {
            return false;
        }
        String lowerKey = taskDefinitionKey.toLowerCase();
        return lowerKey.contains("start") ||
               lowerKey.endsWith("startuser") ||
               lowerKey.endsWith("initiator") ||
               lowerKey.endsWith("startevent");
    }

    /**
     * 判断是否为最后一个审批任务
     * */
    private boolean isLastApprovalTask(BpmTaskCompletedEvent event) {
        try {
            List<Task> activeTasks = taskService.createTaskQuery()
                    .processInstanceId(event.getProcessInstanceId())
                    .active()
                    .list();
            return CollUtil.isEmpty(activeTasks);
        } catch (Exception e) {
            log.warn("判断是否为最后一个审批任务失败：processInstanceId={}", event.getProcessInstanceId());
            return false;
        }
    }

    /**
     * 从流程实例中提取表单数据
     */
    private FormData extractFormData(String processInstanceId) {
        try {
            Map<String, Object> variables = runtimeService.getVariables(processInstanceId);
            if (CollUtil.isEmpty(variables)) {
                return null;
            }

            if (variables.containsKey("formDatas")) {
                FormData data = parseFormDatasArray(variables.get("formDatas"));
                if (data != null) {
                    return data;
                }
            }

            if (variables.containsKey("formData")) {
                FormData data = parseCompleteFormData(variables.get("formData"));
                if (data != null) {
                    return data;
                }
            }

            return parseFormDataFromVariables(variables);
        } catch (Exception e) {
            log.warn("从流程实例id{} 提取表单数据失败：{}", processInstanceId, e.getMessage());
            return null;
        }
    }

    /**
     * 从变量中解析表单数据
     */
    private FormData parseFormDataFromVariables(Map<String, Object> variables) {
        if (CollUtil.isEmpty(variables)) {
            return null;
        }

        FormData formData = new FormData();
        boolean hasData = false;

        for (Map.Entry<String, Object> entry : variables.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                continue;
            }

            switch (key) {
                case "approvalResult":
                    formData.setApprovalResult(String.valueOf(value));
                    hasData = true;
                    break;
                case "filedName":
                    formData.setFiledName(String.valueOf(value));
                    hasData = true;
                    break;
                case "signPicUrl":
                    formData.setSignPicUrl(String.valueOf(value));
                    hasData = true;
                    break;
                case "reason":
                    formData.setReason(String.valueOf(value));
                    hasData = true;
                    break;
                case "approvalDate":
                    formData.setApprovalDate(String.valueOf(value));
                    hasData = true;
                    break;
                case "formJsons":
                    parseFormJsons(formData, value);
                    hasData = true;
                    break;
                default:
                    break;
            }
        }

        return hasData ? formData : null;
    }

    /**
     * 解析表单JSON数据
     */
    private void parseFormJsons(FormData formData, Object value) {
        try {
            String jsonStr = value instanceof String ? (String) value : JsonUtils.toJsonString(value);
            List<FormJson> formJsons = JsonUtils.parseArray(jsonStr, FormJson.class);
            formData.setFormJsons(formJsons);
        } catch (Exception e) {
            log.warn("解析 formJsons 失败：{}", e.getMessage());
            formData.setFormJsons(new ArrayList<>());
        }
    }

    /**
     * 解析完整的表单数据对�?     */
    private FormData parseCompleteFormData(Object value) {
        try {
            if (value instanceof FormData) {
                return (FormData) value;
            }
            String jsonStr = value instanceof String ? (String) value : JsonUtils.toJsonString(value);
            return JsonUtils.parseObject(jsonStr, FormData.class);
        } catch (Exception e) {
            log.warn("解析 formData 对象失败：{}", e.getMessage());
            return null;
        }
    }

    /**
     * 解析表单数据数组
     */
    private FormData parseFormDatasArray(Object value) {
        try {
            if (value instanceof List) {
                List<?> list = (List<?>) value;
                if (!list.isEmpty()) {
                    return parseCompleteFormData(list.get(0));
                }
            }
            String jsonStr = value instanceof String ? (String) value : JsonUtils.toJsonString(value);
            List<FormData> formDatas = JsonUtils.parseArray(jsonStr, FormData.class);
            return CollUtil.isNotEmpty(formDatas) ? formDatas.get(0) : null;
        } catch (Exception e) {
            log.warn("解析 formDatas 数组失败：{}", e.getMessage());
            return null;
        }
    }
}
