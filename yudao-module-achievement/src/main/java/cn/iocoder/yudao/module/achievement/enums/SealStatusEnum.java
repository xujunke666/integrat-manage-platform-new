package cn.iocoder.yudao.module.achievement.enums;

import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用印申请状态枚举
 *
 * @author wang
 * @since 2026-04-21
 */
@Getter
@AllArgsConstructor
public enum SealStatusEnum {
    NOT_APPLY(0, "未申请"),
    WAIT_SUBMIT(-1, "待提交"),
    WAIT_APPROVE(1, "审核中"),
    APPROVED(2, "已完成"),
    REJECT(3, "未通过"),
    CANCEL(4, "已取消"),
    WAIT_UPLOAD(10, "待上传")
    ;

    public static boolean canApply(Integer status) {
        return ObjectUtils.equalsAny(status, NOT_APPLY.status, REJECT.status, CANCEL.status);
    }

    /**
     * 获取状态对应的名称
     *
     * @param status 状态值
     * @return 如果状态值存在，返回对应的名称；否则，返回状态值本身
     */
    public static String getStatusName(Integer status) {
        for (SealStatusEnum e : values()) {
            if (e.getStatus().equals(status)) {
                return e.getName();
            }
        }

        return String.valueOf(status);
    }

    private Integer status;
    private String name;
}
