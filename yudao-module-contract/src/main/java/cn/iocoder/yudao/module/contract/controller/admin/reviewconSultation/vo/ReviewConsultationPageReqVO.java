package cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 项目要求确定与评审表（咨询）分页 Request VO")
@Data
public class ReviewConsultationPageReqVO extends PageParam {

    @Schema(description = "项目名称", example = "赵六")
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

    @Schema(description = "工作内容")
    private String workContent;

    @Schema(description = "工作要求")
    private String jobRequirements;

    @Schema(description = "拟投入资源")
    private String proposedInvestmentResources;

    @Schema(description = "计划服务期限")
    private String planServiceDuration;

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

    @Schema(description = "流程实例的编号", example = "23160")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private Integer status;

    @Schema(description = "用户id", example = "19299")
    private Long userId;

}
