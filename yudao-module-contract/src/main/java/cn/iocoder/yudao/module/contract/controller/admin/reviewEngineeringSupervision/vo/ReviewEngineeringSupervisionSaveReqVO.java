package cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Schema(description = "管理后台 - 项目要求确定与评审表（工程监理）新增/修改 Request VO")
@Data
public class ReviewEngineeringSupervisionSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25886")
    private Long id;

    @Schema(description = "项目名称", example = "王五")
    private String projectName;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "委托单位")
    private String clientOrganization;

    @Schema(description = "联系人id")
    private String contactPersonId;

    @Schema(description = "联系人名字")
    private String contactPersonName;

    @Schema(description = "联系人电话")
    private String contactPersonPhone;

    @Schema(description = "项目金额（万元）")
    private String projectAmount;

    @Schema(description = "项目负责人id")
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    private String projectLeaderName;

    @Schema(description = "项目负责人部门")
    private String projectLeaderDept;

    @Schema(description = "监理范围")
    private String supervisionScope;

    @Schema(description = "监理工作内容")
    private String supervisionWorkContent;

    @Schema(description = "监理依据")
    private String supervisionBasis;

    @Schema(description = "工程规模")
    private String projectScale;

    @Schema(description = "工程等级")
    private String projectLevel;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "项目归口管理部门")
    private String projectManagementDept;

    @Schema(description = "合同备案 1：是，2：否")
    private String contractFiling;

    @Schema(description = "工作要求")
    private String jobRequirements;

    @Schema(description = "拟投入资源")
    private String proposedInvestmentResources;

    @Schema(description = "风险分析")
    private String riskAnalysis;

    @Schema(description = "申报单位")
    private String declaringUnit;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "申报日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String declarationDate;

    @Schema(description = "流程实例的编号", example = "119")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private Integer status;

    @Schema(description = "用户id", example = "3657")
    private Long userId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

}
