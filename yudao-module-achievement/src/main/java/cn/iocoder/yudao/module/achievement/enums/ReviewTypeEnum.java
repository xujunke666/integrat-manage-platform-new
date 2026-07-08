package cn.iocoder.yudao.module.achievement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 成果审查类型枚举
 *
 * @author wang
 * @since 2026-04-21
 */
@Getter
@AllArgsConstructor
public enum ReviewTypeEnum {
    REVIEW(1, "技术成果审查"),
    CONSULT(2, "技术成果咨询"),
    DELIVERY(3, "技术成果交付"),
    SEAL(4 ,"用印申请")
    ;

    public static boolean isReview(Integer type) {
        return REVIEW.getType().equals(type);
    }

    public static boolean isConsult(Integer type) {
        return CONSULT.getType().equals(type);
    }

    public static boolean isDelivery(Integer type) {
        return DELIVERY.getType().equals(type);
    }

    public static boolean isSeal(Integer type) {
        return SEAL.getType().equals(type);
    }

    private Integer type;
    private String name;
}
