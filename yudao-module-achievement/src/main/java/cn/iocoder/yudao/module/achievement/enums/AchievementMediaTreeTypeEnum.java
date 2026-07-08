package cn.iocoder.yudao.module.achievement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 技术成果影像类型枚举
 */
@Getter
@AllArgsConstructor
public enum AchievementMediaTreeTypeEnum {
    /** 过程文件 */
    PROCESS_FILE(1),
    /** 视频 */
    VIDEO(2),
    /** 图片 */
    PICTURE(3)
    ;

    public static boolean isProcessFile(Integer type) {
        return PROCESS_FILE.type.equals(type);
    }

    public static final List<Integer> IMAGE_TYPES = new ArrayList<>();
    static {
        IMAGE_TYPES.add(VIDEO.type);
        IMAGE_TYPES.add(PICTURE.type);
    }

    private Integer type;
}
