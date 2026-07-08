package cn.iocoder.yudao.module.bpm.api.enums;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 业务类型枚举
 * 用于标识不同业务模块的流程，实现事件监听器的精准过滤
 *
 * @author shiyi
 */
@Getter
@AllArgsConstructor
public enum BpmBusinessTypeEnum implements ArrayValuable<String> {

    PROJECT_START("PROJECT_START", "项目启动"),
    PROJECT_INFO_FILL("PROJECT_INFO_FILL", "项目信息填报"),
    SEAL_APPLICATION("SEAL_APPLICATION", "盖章申请"),
    CONTRACT_APPROVAL("CONTRACT_APPROVAL", "合同审批"),
    PERSONNEL_APPROVAL("PERSONNEL_APPROVAL", "人力资源管理"),
    OA_LEAVE("OA_LEAVE", "OA请假"),
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(BpmBusinessTypeEnum::getCode).toArray(String[]::new);

    /**
     * 业务类型编码
     */
    private final String code;

    /**
     * 业务类型名称
     */
    private final String name;

    @Override
    public String[] array() {
        return ARRAYS;
    }

    /**
     * 根据编码获取枚举
     */
    public static BpmBusinessTypeEnum valueOfCode(String code) {
        return Arrays.stream(values())
                .filter(item -> item.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }
}
