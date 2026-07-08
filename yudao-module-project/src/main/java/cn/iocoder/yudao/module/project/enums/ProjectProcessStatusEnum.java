package cn.iocoder.yudao.module.project.enums;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 项目流程状态枚举
 * 用于项目启动、进度计划等业务表的审批状态管理
 *
 * @author shiyi
 */
@Getter
@AllArgsConstructor
public enum ProjectProcessStatusEnum implements ArrayValuable<String> {

    PENDING("待提交", "保存待发或审批驳回后的状态"),
    APPROVING("审批中", "已提交审批，流程运行中"),
    APPROVED("审批通过", "流程审批通过"),
    REJECTED("审批不通过", "流程被驳回"),
    CANCELLED("已取消", "流程被取消");

    public static final String[] ARRAYS = Arrays.stream(values()).map(ProjectProcessStatusEnum::getStatus).toArray(String[]::new);

    /**
     * 状态值（存数据库用）
     */
    private final String status;

    /**
     * 状态描述
     */
    private final String desc;

    @Override
    public String[] array() {
        return ARRAYS;
    }

    /**
     * 根据状态值获取枚举
     */
    public static ProjectProcessStatusEnum valueOfStatus(String status) {
        return Arrays.stream(values())
                .filter(item -> item.getStatus().equals(status))
                .findFirst()
                .orElse(null);
    }
}
