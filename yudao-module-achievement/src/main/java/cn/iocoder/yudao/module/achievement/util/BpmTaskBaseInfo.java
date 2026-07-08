package cn.iocoder.yudao.module.achievement.util;

import lombok.Data;

import java.util.Date;

/**
 * 流程任务信息，不包含延迟加载属性
 *
 */
@Data
public class BpmTaskBaseInfo {
    String id;
    String name;
    int priority;
    String owner;
    String assignee;
    String processInstanceId;
    String executionId;
    String taskDefinitionId;
    String taskDefinitionKey;
    Date createTime;
    Date dueDate;
    Date claimDate;
}
