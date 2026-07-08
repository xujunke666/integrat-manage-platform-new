package cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 采购评审分页 Request VO")
@Data
public class PurchaseReviewPageReqVO extends PageParam {

    @Schema(description = "采购评审单据编号")
    private String purchaseDocNum;

    @Schema(description = "项目类型", example = "1")
    private String projectType;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "总工/副工")
    private String engineer;

    @Schema(description = "项目负责人id")
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    private String projectLeaderName;

    @Schema(description = "项目负责人电话")
    private String projectLeaderMobile;

    @Schema(description = "承接项目名称", example = "张三")
    private String projectName;

    @Schema(description = "承接项目合同编号")
    private String projectNumber;

    @Schema(description = "合同额（元）")
    private String contractAmount;

    @Schema(description = "供应商名称", example = "李四")
    private String supplierName;

    @Schema(description = "预算总额（元）")
    private String totalBudget;

    @Schema(description = "承接项目基本情况-合同签订时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] contractSignDate;

    @Schema(description = "承接项目基本情况-项目业主")
    private String projectOwner;

    @Schema(description = "承接项目基本情况-服务期限")
    private String servicePeriodProject;

    @Schema(description = "承接项目基本情况-工作内容")
    private String workContent;

    @Schema(description = "承接项目基本情况-采购理由", example = "不喜欢")
    private String purchaseReason;

    @Schema(description = "供应商基本情况")
    private String suppliersInformation;

    @Schema(description = "采购内容标的物-工程")
    private String purchaseProject;

    @Schema(description = "采购内容标的物-货物")
    private String cargo;

    @Schema(description = "采购内容标的物-服务（项）")
    private String purchaseServiceItem;

    @Schema(description = "采购内容-服务期限")
    private String purchaseServicePeriod;

    @Schema(description = "采购内容-技术、质量及相关要求")
    private String otherRelatedRequirements;

    @Schema(description = "采购方式。1：招标采购，2：比选采购（询价/竞争性谈判/磋商等），3：直接采购")
    private String purchaseWay;

    @Schema(description = "相关附件")
    private String relevantAttachmentsIds;

    @Schema(description = "补充附件")
    private String supplementaryAttachmentsIds;

    @Schema(description = "申请单位")
    private String applyUnit;

    @Schema(description = "责任人")
    private String responsiblePerson;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "申报日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] declarationDate;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "最后修改时间")
    private String updateTime;

    @Schema(description = "流程实例的编号", example = "7642")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private Integer status;

    @Schema(description = "用户id", example = "22518")
    private Long userId;

    @Schema(description = "自动生成的合同编号")
    private String autoGenNumber;

    @Schema(description = "审签单ID")
    private Long reviewSignId;

    @Schema(description = "工程开关")
    private Boolean purchaseProjectSwitch;

    @Schema(description = "货物开关")
    private Boolean cargoSwitch;

    @Schema(description = "服务开关")
    private Boolean purchaseServiceSwitch;
}
