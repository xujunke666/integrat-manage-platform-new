package cn.iocoder.yudao.module.contract.bpmEventListener;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.contract.service.reviewSign.ReviewSignService;
import com.alibaba.fastjson.JSONObject;
import cn.iocoder.yudao.module.bpm.api.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.dal.dataobject.nodeconfiguration.BpmNodeExtConfigDO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.bpm.service.nodeconfiguration.BpmNodeExtConfigService;
import cn.iocoder.yudao.module.contract.businessHandler.ContractBpmBusinessDispatcher;
import cn.iocoder.yudao.module.contract.businessHandler.ContractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormJson;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.HistoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
@Slf4j
public class ContractBpmEventListener {

    /**
     * 节点扩展配置 - 单个字段的「业务表列 + 值类型」映射
     * <p>
     * - column: 业务表列名(对应 formFields 里 rule 的 props.bindField)
     * - type:   控件值类型(对应 formFields 里 rule 的 props.bindFieldType),可空,空表示按值类型自动判断
     */
    private static final class FieldMapping {
        private final String column;
        private final String type;

        FieldMapping(String column, String type) {
            this.column = column;
            this.type = type;
        }

        public String column() { return column; }
        public String type() { return type; }
    }

    @Resource
    private ContractBpmBusinessDispatcher dispatcher;

    @Resource
    private RuntimeService runtimeService;

    @Resource
    private HistoryService historyService;

    @Resource
    private TaskService taskService;

    @Resource
    private BpmNodeExtConfigService bpmNodeExtConfigService;

    @Resource
    private ReviewSignService reviewSignService;

    /**
     * 判断是否为合同模块业务
     */
    private boolean isContractBusiness(String processDefinitionKey) {
        if (processDefinitionKey == null) {
            return false;
        }
        return processDefinitionKey.startsWith("HTGL-");
    }

    @EventListener(classes = BpmProcessInstanceStatusEvent.class)
    public void onProcessCompleted(BpmProcessInstanceStatusEvent event) {
        if (!isContractBusiness(event.getProcessDefinitionKey())) {
            return;
        }

        Integer status = event.getStatus();
        if (status == null) {
            return;
        }

        String statusDesc;
        if (BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.APPROVE.getDesc();
            log.info("contract 流程审批通过：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.REJECT.getDesc();
            log.info("contract 流程审批驳回：processInstanceId={}", event.getId());
        } else if (BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(status)) {
            statusDesc = BpmProcessInstanceStatusEnum.CANCEL.getDesc();
            log.info("contract 流程取消：processInstanceId={}", event.getId());
        } else {
            return;
        }

        ContractBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }
        handler.updateStatusAndFormData(statusDesc, event.getId());

        // 流程审批通过后,把用户在节点扩展配置的悬浮表单字段值回写到业务表
        if (BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(status)) {
            //TODO 流程通过后 获取节点扩展配置 看看有没有配置的节点中有悬浮表单（挑出配了「业务表名 + 可回写字段」的行），有则将悬浮表单字段值回写到业务表
            processExtensionWriteBack(event);
        }
    }

    /**
     * 节点扩展配置 - 字段回写
     * <p>
     * 遍历该 processDefKey 下所有节点配置,挑出配了「业务表名」的行,
     * 解析该节点的 formFields JSON,提取每个 rule 项的 props.bindField 非空的项,
     * 把用户在悬浮表单填的值(从 ACT_HI_VARINST 历史变量里读)回写到业务表对应列。
     * <p>
     * 业务表名是节点级,字段绑定名(列名)是控件级(formFields 里每个 rule 的 props.bindField)。
     * 控件值类型 (bindFieldType) 是控件级,告诉后端如何把控件值归一化再写入。
     * 失败只 log 不抛,避免污染 Flowable 流程事务。
     */
    private void processExtensionWriteBack(BpmProcessInstanceStatusEvent event) {
        try {
            // 1) 拿这个 processDefKey 下所有节点配置
            List<BpmNodeExtConfigDO> configs = bpmNodeExtConfigService
                    .selectNodeExtConfigDOList(event.getProcessDefinitionKey());

            // 2) 合并要回写的字段:把每个节点的 formFields 里 props.bindField 非空的项提出来
            //    key = processVariables key(控件的 field),value = FieldMapping(column, type)
            Map<String, FieldMapping> varKeyToColumn = new HashMap<>();
            String businessTableName = null;
            for (BpmNodeExtConfigDO c : configs) {
                if (c.getBusinessTableName() == null || c.getFormFields() == null) {
                    continue;
                }
                // 多节点配不同的表名,简单处理:用第一个非空表名 + warn
                if (businessTableName == null) {
                    businessTableName = c.getBusinessTableName();
                } else if (!businessTableName.equalsIgnoreCase(c.getBusinessTableName())) {
                    log.warn("[contract-ext] 多节点配置不同业务表,只回写到第一个:{}", businessTableName);
                }
                // 解析 formFields JSON 数组
                Map<String, FieldMapping> map = extractBindFieldMap(c.getFormFields());
                if (!map.isEmpty()) {
                    log.info("[contract-ext] 节点 {} 提取到绑定字段: {}", c.getTaskDefKey(), map);
                }
                varKeyToColumn.putAll(map);
            }
            if (businessTableName == null || varKeyToColumn.isEmpty()) {
                log.info("[contract-ext] processDefKey={} 没有配业务表回写,跳过", event.getProcessDefinitionKey());
                return;
            }
            // 本期范围:只处理 contract_review_sign
            if (!"contract_review_sign".equalsIgnoreCase(businessTableName)) {
                log.warn("[contract-ext] 暂不支持业务表 {} 的回写,跳过", businessTableName);
                return;
            }

            // 3) 一次查历史流程变量(运行时表已清空,必须用 HistoryService)
            HistoricProcessInstance historic = historyService.createHistoricProcessInstanceQuery()
                    .processInstanceId(event.getId())
                    .includeProcessVariables()
                    .singleResult();
            if (historic == null) {
                log.warn("[contract-ext] 历史流程不存在,processInstanceId={}", event.getId());
                return;
            }
            Map<String, Object> allVars = historic.getProcessVariables();
            if (CollUtil.isEmpty(allVars)) {
                log.info("[contract-ext] 流程变量为空,无字段可回写,processInstanceId={}", event.getId());
                return;
            }

            // 4) 按 varKeyToColumn 过滤出要回写的 Map (key = 业务表列名, value = 归一化后的流程变量值)
            //    这里按 bindFieldType 先归一化,避免下游 BeanUtil.setProperty 因为 Boolean/Date/Array 类型不匹配而失败
            Map<String, Object> toWriteBack = new HashMap<>();
            for (Map.Entry<String, FieldMapping> e : varKeyToColumn.entrySet()) {
                String varKey = e.getKey();
                FieldMapping mapping = e.getValue();
                String tableColumn = mapping.column();
                if (!allVars.containsKey(varKey)) {
                    log.warn("[contract-ext] 控件 field={} 对应的流程变量不存在,跳过(配的 bindField={})", varKey, tableColumn);
                    continue;
                }
                Object rawValue = allVars.get(varKey);
                Object normalized = normalizeValueByType(rawValue, mapping.type());
                toWriteBack.put(tableColumn, normalized);
            }
            if (toWriteBack.isEmpty()) {
                log.info("[contract-ext] 没有匹配的字段值,processInstanceId={}", event.getId());
                return;
            }

            // 5) 调业务 service 回写(key 已经是业务表列名,value 已归一化)
            Long bizId = Long.parseLong(event.getBusinessKey());
            reviewSignService.writeBackFields(bizId, toWriteBack);
            log.info("[contract-ext] 字段回写成功,processInstanceId={}, businessKey={}, fields={}",
                    event.getId(), bizId, toWriteBack.keySet());

        } catch (Exception e) {
            log.error("[contract-ext] 节点扩展配置字段回写失败,processInstanceId={}, businessKey={}",
                    event.getId(), event.getBusinessKey(), e);
        }
    }

    /**
     * 从 formFields JSON 数组里,提取每个 rule 项的 props.bindField + props.bindFieldType
     *
     * @return key = rule.field (processVariables 的 key), value = FieldMapping(column, type)
     *         type 为空表示让后端按值类型自动判断(兼容老数据)
     */
    private Map<String, FieldMapping> extractBindFieldMap(String formFieldsJson) {
        Map<String, FieldMapping> result = new HashMap<>();
        if (StrUtil.isBlank(formFieldsJson)) {
            return result;
        }
        try {
            List<JSONObject> rules = JsonUtils.parseArray(formFieldsJson, JSONObject.class);
            for (JSONObject rule : rules) {
                if (rule == null) continue;
                String field = rule.getString("field");
                if (StrUtil.isBlank(field)) continue;
                JSONObject props = rule.getJSONObject("props");
                if (props == null) continue;
                String bindField = props.getString("bindField");
                if (StrUtil.isNotBlank(bindField)) {
                    // 兼容老数据: 老 formFields 没 bindFieldType 字段时, props.getString 返回 null,这里 normalize 成 "" 表示走自动判断
                    String bindFieldType = StrUtil.blankToDefault(props.getString("bindFieldType"), "");
                    result.put(field, new FieldMapping(bindField, bindFieldType));
                }
            }
        } catch (Exception e) {
            log.warn("[contract-ext] 解析 formFields 失败: {}", e.getMessage());
        }
        return result;
    }

    /**
     * 按 bindFieldType 归一化控件值,让下游 BeanUtil.setProperty 不再为类型发愁。
     * <p>
     * type 为空/null 时走默认行为(原值透传,让 ReviewSignServiceImpl.normalizeFieldValue 兜底)。
     * 不识别的 type 也走透传 + warn,而不是抛异常污染 Flowable 事务。
     */
    private Object normalizeValueByType(Object value, String fieldType) {
        if (value == null) {
            return null;
        }
        if (StrUtil.isBlank(fieldType)) {
            return value;
        }
        try {
            switch (fieldType) {
                case "string":
                    return value.toString();
                case "number":
                    // Convert 接受 String/Number/Boolean,统一转 Long
                    return Convert.toLong(value);
                case "boolean":
                    // Boolean → bit(1) 兼容:1/0。Convert.toLong(true) → 1,Convert.toLong(false) → 0
                    return Convert.toLong(Convert.toBool(value));
                case "date":
                    return toLocalDate(value);
                case "datetime":
                    return toLocalDateTime(value);
                case "array":
                    // 强制数组化,转 JSON 字符串(适合 xxxIds VARCHAR 列)
                    return normalizeAsArrayJson(value);
                case "json":
                    return JsonUtils.toJsonString(value);
                default:
                    log.warn("[contract-ext] 未知的 bindFieldType={},原值透传(fieldType={}, valueType={})",
                            fieldType, value.getClass().getSimpleName());
                    return value;
            }
        } catch (Exception e) {
            log.warn("[contract-ext] bindFieldType={} 归一化失败,原值透传(value={}): {}",
                    fieldType, value, e.getMessage());
            return value;
        }
    }

    private LocalDate toLocalDate(Object value) {
        if (value instanceof LocalDate) {
            return (LocalDate) value;
        }
        if (value instanceof LocalDateTime) {
            return ((LocalDateTime) value).toLocalDate();
        }
        if (value instanceof Date) {
            return ((Date) value).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        if (value instanceof Number) {
            return Instant.ofEpochMilli(((Number) value).longValue()).atZone(ZoneId.systemDefault()).toLocalDate();
        }
        if (value instanceof CharSequence) {
            // DateUtil.parse 接受多种格式,优先拿日期部分
            Date d = DateUtil.parse(value.toString());
            if (d != null) {
                return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
        }
        log.warn("[contract-ext] toLocalDate 无法识别的 value 类型: {}", value.getClass().getName());
        return null;
    }

    private LocalDateTime toLocalDateTime(Object value) {
        if (value instanceof LocalDateTime) {
            return (LocalDateTime) value;
        }
        if (value instanceof LocalDate) {
            return ((LocalDate) value).atStartOfDay();
        }
        if (value instanceof Date) {
            return LocalDateTime.ofInstant(((Date) value).toInstant(), ZoneId.systemDefault());
        }
        if (value instanceof Number) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(((Number) value).longValue()), ZoneId.systemDefault());
        }
        if (value instanceof CharSequence) {
            Date d = DateUtil.parse(value.toString());
            if (d != null) {
                return LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault());
            }
        }
        log.warn("[contract-ext] toLocalDateTime 无法识别的 value 类型: {}", value.getClass().getName());
        return null;
    }

    /**
     * 把任意值规范成 JSON 数组字符串:
     * <ul>
     *   <li>Collection → 转成 List&lt;Long&gt; 后 JSON 化(每个元素尝试 Number→Long、Map→id、else toString)</li>
     *   <li>Map(FileRespVO 等) → 取 id 或 url 字段,包成 [id] 后 JSON 化</li>
     *   <li>其他 → 包成 [value] 后 JSON 化</li>
     * </ul>
     * 与 ReviewSignServiceImpl.normalizeFieldValue 的 Collection 分支语义保持一致。
     */
    private String normalizeAsArrayJson(Object value) {
        if (value instanceof Collection) {
            return JsonUtils.toJsonString(convertCollectionToList((Collection<?>) value));
        }
        if (value instanceof Map) {
            Map<?, ?> m = (Map<?, ?>) value;
            Object id = m.get("id");
            if (id != null) {
                return JsonUtils.toJsonString(Collections.singletonList(Convert.toLong(id)));
            }
            Object url = m.get("url");
            if (url != null) {
                return JsonUtils.toJsonString(Collections.singletonList(url.toString()));
            }
            return JsonUtils.toJsonString(Collections.singletonList(value));
        }
        if (value != null) {
            return JsonUtils.toJsonString(Collections.singletonList(value));
        }
        return "[]";
    }

    private List<Long> convertCollectionToList(Collection<?> value) {
        List<Long> ids = new ArrayList<>();
        for (Object item : value) {
            if (item == null) {
                continue;
            }
            if (item instanceof Number) {
                ids.add(((Number) item).longValue());
                continue;
            }
            if (item instanceof CharSequence) {
                String s = item.toString().trim();
                try {
                    ids.add(Long.parseLong(s));
                } catch (NumberFormatException ignore) {
                    // 非数字字符串跳过,不强行塞 0 进去
                    log.warn("[contract-ext] 数组元素无法转 Long: {}", s);
                }
                continue;
            }
            if (item instanceof Map) {
                Object id = ((Map<?, ?>) item).get("id");
                if (id != null) {
                    try {
                        ids.add(Long.parseLong(id.toString()));
                    } catch (NumberFormatException ignore) {
                        log.warn("[contract-ext] Map.id 无法转 Long: {}", id);
                    }
                }
            }
        }
        return ids;
    }

    @EventListener(classes = BpmTaskCompletedEvent.class)
    public void onTaskCompleted(BpmTaskCompletedEvent event) {
        if (!isContractBusiness(event.getProcessDefinitionKey())) {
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

        ContractBpmBusinessHandler handler = dispatcher.getHandler(event.getProcessDefinitionKey());
        if (handler == null) {
            return;
        }

        String status = BpmProcessInstanceStatusEnum.RUNNING.getDesc();
        handler.updateStatusAndFormData(status, event.getProcessInstanceId());
    }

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
}
