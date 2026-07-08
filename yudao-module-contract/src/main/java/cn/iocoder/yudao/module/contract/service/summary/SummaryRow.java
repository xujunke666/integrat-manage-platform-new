package cn.iocoder.yudao.module.contract.service.summary;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 合同汇总按模板导出 - 一行导出数据
 *
 * 把"从 SummaryDO/ReviewSignDO/部门 API 取数 + 翻译枚举"和
 * "往 Excel 单元格写入"两件事拆开,中间数据结构。
 */
@Data
public class SummaryRow {

    // ========= 来自 SummaryDO 的原始字段 =========
    private String contractNumber;

    private String contractName;
    /** 单位:万元;写 Excel 时 ×10000 */
    private BigDecimal contractAmount;

    private String clientOrganization;

    private String contractMainContent;

    private String remark;

    private String performanceDeadline;

    private LocalDateTime contractSignDate;

    private String organizePerson;

    private Long deptId;

    // ========= 来自 ReviewSignDO(通过 contractNumber 关联) =========
    private String contractSignName;

    private LocalDateTime contractExecStartTime;

    private LocalDateTime contractExecEndTime;

    /** 数据库 "1"/"2",已翻译为 "是"/"否" */
    private String isPartyBLegalRepresentativeText;

    private String capitalSource;

    private String contractType;

    private String projectCategory;

    // ========= 翻译后的字段 =========
    /** DeptApi.getDept(deptId).getName() */
    private String deptName;

    /** 取自 ReviewSign 流程最后一个已完成任务的 assignee 转昵称 */
    private String finalApproverName;

    /** 取自 ReviewSign 流程最后一个已完成任务的 assignee 转职称 person_info表的 job_title */
    private String finalApproveJobTitle;

    /** W 列(支出合同 - 最终审批人身份): 租车租房 → 分管领导;否则 → 董事长
     *  与 finalApproveJobTitle(AL/AM 列)解耦:AL/AM 取流程最后审批人;W 取公司固定岗位标签 */
    private String finalApproverTitleForW;

    /** X 列(支出合同 - 最终审批人姓名): 上述身份对应岗位的 person_info 人员姓名 */
    private String finalApproverNameForX;

    /** 总经理姓名*/
    private String managerName;

    /**联合体投标 */
    private String consortiumUnits;

    /**会议类型 */
    private String meetingType;

    /** H 列(支出合同 - 甲方合同签署人身份): 房屋租赁/办公设备类 → "无";否则 = dept.leader 的 person_info.jobTitle */
    private String partyASignerTitle;

    /** I 列(支出合同 - 甲方合同签署人姓名): 房屋租赁/办公设备类 → "无";否则 = dept.leader 的 admin_user.nickname */
    private String partyASignerName;

    /** S 列(支出合同 - 决策方式): review_sign.is_attend_meeting = 是 → "会议";否则 → "审批" */
    private String decisionMethod;

    /** AG 列(支出合同 - 供应商确定时间): 流程最后完成任务的 endTime(合同审签表最后一个人签字的时间) */
    private LocalDateTime supplierConfirmTime;

    /** 承办人部门审核人姓名 */
    private String organizeDeptName;

    /** 是否会议*/
    private String isAttendMeeting;

    /** 收入 S 列(项目获取方式): review_sign.contract_undertake_method 翻译而来 */
    private String projectAcquisitionWay;

    /** 支出 AB 列(采购方式): purchase_review.purchase_way 翻译而来 (1=招标采购/2=比选采购/3=直接采购) */
    private String purchaseWay;

    /** 支出 AD 列(开始实施采购时间): purchase_review.declaration_date */
    private LocalDateTime purchaseStartDate;

    /**  是否联合体   */
    private String isUnion;

    /** AJ 列(支出合同 - 涉及的相关管理部门名称):
     *  review_sign.business_classify 一级类目 → 对应管理部门的部门名(用"、"拼接) */
    private String relatedManageDeptName;

    /** AK 列(支出合同 - 涉及的相关管理部门审核人姓名):
     *  上面那些管理部门的 leaderUserId 查到 admin_user.nickname 后用"、"拼接 */
    private String relatedManageDeptLeaderName;

    /**  法人姓名*/
    private String legalRepresentativeName;

}
