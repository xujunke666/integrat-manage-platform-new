package cn.iocoder.yudao.module.achievement.enums;

public class LogRecordConstants {
    public static final String REQUEST_EXTRA = "{{T(cn.iocoder.yudao.framework.common.util.json.JsonUtils).toJsonString(#reqVO)}}";
    public static final String FAIL = "操作失败，原因：{{#_errorMsg}}";
}
