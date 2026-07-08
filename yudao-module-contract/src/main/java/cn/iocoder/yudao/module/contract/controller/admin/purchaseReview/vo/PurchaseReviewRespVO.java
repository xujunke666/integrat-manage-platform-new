package cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 采购评审 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseReviewRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20330")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "采购评审单据编号")
    @ExcelProperty("采购评审单据编号")
    private String purchaseDocNum;

    @Schema(description = "项目类型", example = "1")
    @ExcelProperty("项目类型")
    private String projectType;

    @Schema(description = "项目类别")
    @ExcelProperty("项目类别")
    private String projectCategory;

    @Schema(description = "总工/副工")
    @ExcelProperty("总工/副工")
    private String engineer;

    @Schema(description = "项目负责人id")
//    @ExcelProperty("项目负责人id")
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    @ExcelProperty("项目负责人名称")
    private String projectLeaderName;

    @Schema(description = "项目负责人电话")
    @ExcelProperty("项目负责人电话")
    private String projectLeaderMobile;

    @Schema(description = "承接项目名称", example = "张三")
    @ExcelProperty("承接项目名称")
    private String projectName;

    @Schema(description = "承接项目合同编号")
    @ExcelProperty("承接项目合同编号")
    private String projectNumber;

    @Schema(description = "合同额（元）")
    @ExcelProperty("合同额（元）")
    private String contractAmount;

    @Schema(description = "供应商名称", example = "李四")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "预算总额（元）")
    @ExcelProperty("预算总额（元）")
    private String totalBudget;

    @Schema(description = "承接项目基本情况-合同签订时间")
    @ExcelProperty("承接项目基本情况-合同签订时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime contractSignDate;

    @Schema(description = "承接项目基本情况-项目业主")
    @ExcelProperty("承接项目基本情况-项目业主")
    private String projectOwner;

    @Schema(description = "承接项目基本情况-服务期限")
    @ExcelProperty("承接项目基本情况-服务期限")
    private String servicePeriodProject;

    @Schema(description = "承接项目基本情况-工作内容")
    @ExcelProperty("承接项目基本情况-工作内容")
    private String workContent;

    @Schema(description = "承接项目基本情况-采购理由", example = "不喜欢")
    @ExcelProperty("承接项目基本情况-采购理由")
    private String purchaseReason;

    @Schema(description = "供应商基本情况")
    @ExcelProperty("供应商基本情况")
    private String suppliersInformation;

    @Schema(description = "采购内容标的物-工程")
    @ExcelProperty("采购内容标的物-工程")
    private String purchaseProject;

    @Schema(description = "采购内容标的物-货物")
    @ExcelProperty("采购内容标的物-货物")
    private String cargo;

    @Schema(description = "采购内容标的物-服务（项）")
    @ExcelProperty("采购内容标的物-服务（项）")
    private String purchaseServiceItem;

    @Schema(description = "采购内容-服务期限")
    @ExcelProperty("采购内容-服务期限")
    private String purchaseServicePeriod;

    @Schema(description = "采购内容-技术、质量及相关要求")
    @ExcelProperty("采购内容-技术、质量及相关要求")
    private String otherRelatedRequirements;

    @Schema(description = "采购方式。1：招标采购，2：比选采购（询价/竞争性谈判/磋商等），3：直接采购")
    @ExcelProperty("采购方式。1：招标采购，2：比选采购（询价/竞争性谈判/磋商等），3：直接采购")
    private String purchaseWay;

    @Schema(description = "相关附件")
    @ExcelProperty("相关附件")
    private List<FileRespVO> relevantAttachmentsList;
    private Set<Long> relevantAttachmentsIds;

    @Schema(description = "补充附件")
    @ExcelProperty("补充附件")
    private List<FileRespVO> supplementaryAttachmentsList;
    private Set<Long> supplementaryAttachmentsIds;

    @Schema(description = "申请单位")
    @ExcelProperty("申请单位")
    private String applyUnit;

    @Schema(description = "责任人")
    @ExcelProperty("责任人")
    private String responsiblePerson;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String handler;

    @Schema(description = "申报日期")
    @ExcelProperty("申报日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String declarationDate;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String createTime;

    @Schema(description = "最后修改时间")
    @ExcelProperty("最后修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String updateTime;

    @Schema(description = "流程实例的编号", example = "7642")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    @ExcelProperty("审批状态")
    private Integer status;

    @Schema(description = "用户id", example = "22518")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "自动生成的合同编号")
    @ExcelProperty("自动生成的合同编号")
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
