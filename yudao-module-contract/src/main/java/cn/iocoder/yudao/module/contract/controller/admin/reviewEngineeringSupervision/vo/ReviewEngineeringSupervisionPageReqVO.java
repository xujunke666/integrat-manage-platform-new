package cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 项目要求确定与评审表（工程监理）分页 Request VO")
@Data
public class ReviewEngineeringSupervisionPageReqVO extends PageParam {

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
    private String[] declarationDate;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "最后修改时间")
    private String updateTime;

    @Schema(description = "流程实例的编号", example = "119")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private Integer status;

    @Schema(description = "用户id", example = "3657")
    private Long userId;

}
