package cn.iocoder.yudao.module.qualitysafety.util;

import lombok.Getter;

@Getter

public enum ProcessStatusEnum {
    STAG(0, "暂存"),
    PENDING_SUBMIT(1, "待提交"),
    PENDING_REVIEW(2, "待审核"),
    PASSED(3, "审批通过"),
    REJECTED(4, "审批不通过");

    private final Integer code;
    private final String desc;

    ProcessStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ProcessStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ProcessStatusEnum statusEnum : ProcessStatusEnum.values()) {
            if (statusEnum.getCode().equals(code)) {
                return statusEnum;
            }
        }
        return null;
    }
}
