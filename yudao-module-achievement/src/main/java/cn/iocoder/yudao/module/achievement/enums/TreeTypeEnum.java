package cn.iocoder.yudao.module.achievement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 目录类型枚举
 *
 * @author wang
 */
@Getter
@AllArgsConstructor
public enum TreeTypeEnum {
    ACHIEVEMENT_FILE(1, "成果技术文件"),
    ACHIEVEMENT_MEDIA(101, "成果技术影像")

    ;

    /**
     * 指定目录类型是否影像资料
     *
     * @param type 目录类型
     * @return 如果是影像资料，返回true；否则，返回false
     */
    public static Boolean isMedia(Integer type) {
        return ACHIEVEMENT_MEDIA.getType().equals(type);
    }

    private Integer type;
    private String name;
}
