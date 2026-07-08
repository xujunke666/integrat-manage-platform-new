package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 项目信息填报 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectInformationFillRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "16945")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目管理表ID", example = "13012")
    @ExcelProperty("项目管理表ID")
    private Long projectManageId;

    @Schema(description = "季度")
    @ExcelProperty("季度")
    private String quarter;

    @Schema(description = "表标题")
    @ExcelProperty("表标题")
    private String tableTitle;

    @Schema(description = "是否新承接项目/是否年度新承接项目")
    @ExcelProperty("是否新承接项目/是否年度新承接项目")
    private String isNewProject;

    @Schema(description = "任务承接是否通过公司评审/项目承接是否通过公司评审")
    @ExcelProperty("任务承接是否通过公司评审/项目承接是否通过公司评审")
    private String isCompanyReviewPassed;

    @Schema(description = "是否线下评审")
    @ExcelProperty("是否线下评审")
    private String isOfflineReview;

    @Schema(description = "选择评审表")
    @ExcelProperty("选择评审表")
    private String reviewFormSelection;

    @Schema(description = "项目名称", example = "李四")
    @ExcelProperty("项目名称")
    private String projectName;

    @Schema(description = "项目编号")
    @ExcelProperty("项目编号")
    private String projectNumber;

    @Schema(description = "项目类型", example = "2")
    @ExcelProperty("项目类型")
    private String projectType;

    @Schema(description = "项目级别")
    @ExcelProperty("项目级别")
    private String projectLevel;

    @Schema(description = "项目分类")
    @ExcelProperty("项目分类")
    private String projectCategory;

    @Schema(description = "工程类别")
    @ExcelProperty("工程类别")
    private String engineeringCategory;

    @Schema(description = "等级")
    @ExcelProperty("等级")
    private String level;

    @Schema(description = "项目行业主管部门")
    @ExcelProperty("项目行业主管部门")
    private String projectCompetentDept;

    @Schema(description = "承接方式")
    @ExcelProperty("承接方式")
    private String acceptMode;

    @Schema(description = "项目所属单位")
    @ExcelProperty("项目所属单位")
    private String projectUnit;

    @Schema(description = "工作站(项目部、室)")
    @ExcelProperty("工作站(项目部、室)")
    private String workstation;

    @Schema(description = "项目地点")
    @ExcelProperty("项目地点")
    private String projectLocation;

    @Schema(description = "合同名称", example = "王五")
    @ExcelProperty("合同名称")
    private String contractName;

    @Schema(description = "合同编号")
    @ExcelProperty("合同编号")
    private String contractNumber;

    @Schema(description = "合同签订时间")
    @ExcelProperty("合同签订时间")
    private String contractSigningTime;

    @Schema(description = "委托单位")
    @ExcelProperty("委托单位")
    private String clientUnit;

    @Schema(description = "项目开始时间/开工时间")
    @ExcelProperty("项目开始时间/开工时间")
    private String projectStartTime;

    @Schema(description = "项目计划完成时间/计划完成时间/计划完工时间")
    @ExcelProperty("项目计划完成时间/计划完成时间/计划完工时间")
    private String projectPlannedCompletionTime;

    @Schema(description = "项目总投资(万元)/工程建设总投资(万元)")
    @ExcelProperty("项目总投资(万元)/工程建设总投资(万元)")
    private String totalProjectInvestment;

    @Schema(description = "其中移民总投资(万元)")
    @ExcelProperty("其中移民总投资(万元)")
    private String migrantInvestment;

    @Schema(description = "合同金额(万元)")
    @ExcelProperty("合同金额(万元)")
    private String contractAmount;

    @Schema(description = "工程规模/工程建设规模")
    @ExcelProperty("工程规模/工程建设规模")
    private String engineeringScale;

    @Schema(description = "项目负责人")
    @ExcelProperty("项目负责人")
    private String projectManager;

    @Schema(description = "其他主要参与人员")
    @ExcelProperty("其他主要参与人员")
    private String otherParticipants;

    @Schema(description = "其他有关情况说明", example = "你猜")
    @ExcelProperty("其他有关情况说明")
    private String otherRelatedDescription;

    @Schema(description = "主要工作内容")
    @ExcelProperty("主要工作内容")
    private String mainWorkContent;

    @Schema(description = "施工工期(天)")
    @ExcelProperty("施工工期(天)")
    private String constructionDays;

    @Schema(description = "是否纳入全国建筑市场监管公共服务平台")
    @ExcelProperty("是否纳入全国建筑市场监管公共服务平台")
    private String isIncludedInNationalPlatform;

    @Schema(description = "全国建筑市场监管公共服务平台所示工程基本信息与合同信息相一致")
    @ExcelProperty("全国建筑市场监管公共服务平台所示工程基本信息与合同信息相一致")
    private String isPlatformInfoConsistent;

    @Schema(description = "不一致情况说明", example = "随便")
    @ExcelProperty("不一致情况说明")
    private String inconsistentDescription;

    @Schema(description = "是否涉及危险性较大工程")
    @ExcelProperty("是否涉及危险性较大工程")
    private String hazardousEngineering;

    @Schema(description = "是否涉及特种设备")
    @ExcelProperty("是否涉及特种设备")
    private String specialEquipment;

    @Schema(description = "专业工程师")
    @ExcelProperty("专业工程师")
    private String professionalEngineer;

    @Schema(description = "其它有关情况说明")
    @ExcelProperty("其它有关情况说明")
    private String otherRelatedNotes;

    @Schema(description = "是否在省（市） 主管部门备案")
    @ExcelProperty("是否在省（市） 主管部门备案")
    private String isRecord;

    @Schema(description = "备案部门名称")
    @ExcelProperty("备案部门名称")
    private String filingDepartment;

    @Schema(description = "备案总监")
    @ExcelProperty("备案总监")
    private String filingDirector;

    @Schema(description = "备案专业监理工程师")
    @ExcelProperty("备案专业监理工程师")
    private String filingProfessionalSupervisor;

    @Schema(description = "备案监理员")
    @ExcelProperty("备案监理员")
    private String filingSupervisor;

    @Schema(description = "项目总监（负责人）")
    @ExcelProperty("项目总监（负责人）")
    private String projectDirector;

    @Schema(description = "专业监理工程师")
    @ExcelProperty("专业监理工程师")
    private String professionalSupervisor;

    @Schema(description = "监理员")
    @ExcelProperty("监理员")
    private String supervisor;

    @Schema(description = "项目进展情况ID", example = "23")
    @ExcelProperty("项目进展情况ID")
    private String projectProgressId;
    @Schema(description = "项目进展情况List")
    private List<ProjectProgressInfoDO> projectProgressList;

    @Schema(description = "项目技术体系文件ID", example = "9040")
    @ExcelProperty("项目技术体系文件ID")
    private String projectTechSystemFileId;
    @Schema(description = "项目技术体系文件List")
    private List<ProjectTechSystemFileRespVO> projectTechSystemFileList;

    @Schema(description = "成果报告ID", example = "6450")
    @ExcelProperty("成果报告ID")
    private String achievementReportId;
    @Schema(description = "成果报告List")
    private List<AchievementReportDO> achievementReportList;

    @Schema(description = "项目成果验收ID", example = "31782")
    @ExcelProperty("项目成果验收ID")
    private String projectAcceptanceId;
    @Schema(description = "项目成果验收List")
    private List<ProjectAcceptanceRespVO> projectAcceptanceList;

    @Schema(description = "项目施工进度ID", example = "7123")
    @ExcelProperty("项目施工进度ID")
    private String projectScheduleId;
    @Schema(description = "项目施工进度List")
    private List<ProjectScheduleDO> projectScheduleList;

    @Schema(description = "危险性较大工程管理ID", example = "8120")
    @ExcelProperty("危险性较大工程管理ID")
    private String hazardousEngineeringManagementId;
    private List<HazardousEngineeringManagementDO> hazardousEngineeringManagementList;

    @Schema(description = "特种设备管理ID", example = "7331")
    @ExcelProperty("特种设备管理ID")
    private String specialEquipmentManagementId;
    private List<SpecialEquipmentManagementDO> specialEquipmentManagementList;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "用户id", example = "21163")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "部门id", example = "7973")
    @ExcelProperty("部门id")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "18454")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "流程类型", example = "2")
    @ExcelProperty("流程类型")
    private String bpmType;

    /**
     * 是否成立项目部
     */
    @Schema(description = "是否成立项目部")
    private String isProjectDepartment;
    /**
     * 项目所属部门
     */
    @Schema(description = "项目所属部门")
    private String productionUnit;
    /**
     * 项目负责人
     */
    @Schema(description = "项目负责人")
    private String projectLeaderPerson;
    /**
     * 是否任命总监
     */
    @Schema(description = "是否任命总监")
    private String isDirector;
}
