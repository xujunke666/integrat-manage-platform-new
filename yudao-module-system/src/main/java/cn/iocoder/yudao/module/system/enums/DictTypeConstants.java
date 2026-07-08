package cn.iocoder.yudao.module.system.enums;

/**
 * System 字典类型的枚举类
 *
 * @author xu
 */
public interface DictTypeConstants {

    String USER_TYPE = "user_type"; // 用户类型
    String COMMON_STATUS = "common_status"; // 系统状态

    // ========== SYSTEM 模块 ==========

    String USER_SEX = "system_user_sex"; // 用户性别
    String DATA_SCOPE = "system_data_scope"; // 数据范围

    String LOGIN_TYPE = "system_login_type"; // 登录日志的类型
    String LOGIN_RESULT = "system_login_result"; // 登录结果

    String SMS_CHANNEL_CODE = "system_sms_channel_code"; // 短信渠道编码
    String SMS_TEMPLATE_TYPE = "system_sms_template_type"; // 短信模板类型
    String SMS_SEND_STATUS = "system_sms_send_status"; // 短信发送状态
    String SMS_RECEIVE_STATUS = "system_sms_receive_status"; // 短信接收状态

    // ========== PROJECT 模块 ==========

    String PROJECT_TYPE = "bpm_project_type"; // 工程类别（水电/水利/房建/市政）
    String PROJECT_LEVEL = "project_level"; // 项目级别（国家级/省部级/地方级）
    String PROJECT_CATEGORY = "project_category"; // 项目类别级联（扁平化后）
    String PROJECT_CATALOGUE_TYPE = "project_catalogue_type"; // 项目类别→质量安全目录树 type 映射

}
