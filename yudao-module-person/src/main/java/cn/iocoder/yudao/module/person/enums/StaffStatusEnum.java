package cn.iocoder.yudao.module.person.enums;

import lombok.Getter;

@Getter
public enum StaffStatusEnum {
    ON_THE_JOB(1, "在职"),
    RESIGNED(2, "离职");

    private final Integer code;
    private final String desc;

    StaffStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static StaffStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (StaffStatusEnum statusEnum : StaffStatusEnum.values()) {
            if (statusEnum.getCode().equals(code)) {
                return statusEnum;
            }
        }
        return null;
    }
}