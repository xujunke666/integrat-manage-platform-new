package cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 采购评审新增/修改 Request VO")
@Data
public class PurchaseReviewSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20330")
    private Long id;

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
    private String contractSignDate;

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
    private List<FileRespVO> relevantAttachmentsList;
    private Set<Long> relevantAttachmentsIds;

    @Schema(description = "补充附件")
    private List<FileRespVO> supplementaryAttachmentsList;
    private Set<Long> supplementaryAttachmentsIds;

    @Schema(description = "申请单位")
    private String applyUnit;

    @Schema(description = "责任人")
    private String responsiblePerson;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "申报日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String declarationDate;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String createTime;

    @Schema(description = "最后修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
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

    /**
     * 相关附件ID集合（从文件列表提取）
     */
    public Set<Long> getRelevantAttachmentsIds() {
        return extractIds(relevantAttachmentsList);
    }

    /**
     * 补充附件ID集合（从文件列表提取）
     */
    public Set<Long> getSupplementaryAttachmentsIds() {
        return extractIds(supplementaryAttachmentsList);
    }
    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
