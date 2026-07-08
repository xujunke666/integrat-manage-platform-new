package cn.iocoder.yudao.module.achievement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文件保存期限类型枚举
 *
 * @@author wang
 * @since 2025-10-30
 */
@Getter
@AllArgsConstructor
public enum StorageTypeEnum {
    PERMANANTE(1),
    PERIOD(2)
    ;

    public static boolean isPermanent(Integer type) {
        return PERMANANTE.type.equals(type);
    }

    private Integer type;
}
