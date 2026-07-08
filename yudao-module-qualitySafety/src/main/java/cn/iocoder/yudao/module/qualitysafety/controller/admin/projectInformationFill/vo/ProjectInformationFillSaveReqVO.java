package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 项目信息填报新增/修改 Request VO")
@Data
public class ProjectInformationFillSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "16945")
    private Long id;

    @Schema(description = "项目管理表ID", example = "13012")
    private Long projectManageId;

    @Schema(description = "季度")
    private String quarter;

    @Schema(description = "表标题")
    private String tableTitle;

    @Schema(description = "是否新承接项目/是否年度新承接项目")
    private String isNewProject;

    @Schema(description = "任务承接是否通过公司评审/项目承接是否通过公司评审")
    private String isCompanyReviewPassed;

    @Schema(description = "是否线下评审")
    private String isOfflineReview;

    @Schema(description = "选择评审表")
    private String reviewFormSelection;

    @Schema(description = "项目名称", example = "李四")
    private String projectName;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "项目类型", example = "2")
    private String projectType;

    @Schema(description = "项目级别")
    private String projectLevel;

    @Schema(description = "项目分类")
    private String projectCategory;

    @Schema(description = "工程类别")
    private String engineeringCategory;

    @Schema(description = "等级")
    private String level;

    @Schema(description = "项目行业主管部门")
    private String projectCompetentDept;

    @Schema(description = "承接方式")
    private String acceptMode;

    @Schema(description = "项目所属单位")
    private String projectUnit;

    @Schema(description = "工作站(项目部、室)")
    private String workstation;

    @Schema(description = "项目地点")
    private String projectLocation;

    @Schema(description = "合同名称", example = "王五")
    private String contractName;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同签订时间")
    private String contractSigningTime;

    @Schema(description = "委托单位")
    private String clientUnit;

    @Schema(description = "项目开始时间/开工时间")
    private String projectStartTime;

    @Schema(description = "项目计划完成时间/计划完成时间/计划完工时间")
    private String projectPlannedCompletionTime;

    @Schema(description = "项目总投资(万元)/工程建设总投资(万元)")
    private String totalProjectInvestment;

    @Schema(description = "其中移民总投资(万元)")
    private String migrantInvestment;

    @Schema(description = "合同金额(万元)")
    private String contractAmount;

    @Schema(description = "工程规模/工程建设规模")
    private String engineeringScale;

    @Schema(description = "项目负责人")
    private String projectManager;

    @Schema(description = "其他主要参与人员")
    private String otherParticipants;

    @Schema(description = "其他有关情况说明", example = "你猜")
    private String otherRelatedDescription;

    @Schema(description = "主要工作内容")
    private String mainWorkContent;

    @Schema(description = "施工工期(天)")
    private String constructionDays;

    @Schema(description = "是否纳入全国建筑市场监管公共服务平台")
    private String isIncludedInNationalPlatform;

    @Schema(description = "全国建筑市场监管公共服务平台所示工程基本信息与合同信息相一致")
    private String isPlatformInfoConsistent;

    @Schema(description = "不一致情况说明", example = "随便")
    private String inconsistentDescription;

    @Schema(description = "是否涉及危险性较大工程")
    private String hazardousEngineering;

    @Schema(description = "是否涉及特种设备")
    private String specialEquipment;

    @Schema(description = "专业工程师")
    private String professionalEngineer;

    @Schema(description = "其它有关情况说明")
    private String otherRelatedNotes;

    @Schema(description = "是否在省（市） 主管部门备案")
    private String isRecord;

    @Schema(description = "备案部门名称")
    private String filingDepartment;

    @Schema(description = "备案总监")
    private String filingDirector;

    @Schema(description = "备案专业监理工程师")
    private String filingProfessionalSupervisor;

    @Schema(description = "备案监理员")
    private String filingSupervisor;

    @Schema(description = "项目总监（负责人）")
    private String projectDirector;

    @Schema(description = "专业监理工程师")
    private String professionalSupervisor;

    @Schema(description = "监理员")
    private String supervisor;

    @Schema(description = "项目进展情况ID")
    private String projectProgressId;
    @Schema(description = "项目进展情况List")
    private List<ProjectProgressInfoDO> projectProgressList;

    @Schema(description = "项目技术体系文件ID")
    private String projectTechSystemFileId;
    @Schema(description = "项目技术体系文件List")
    private List<ProjectTechSystemFileSaveReqVO> projectTechSystemFileList;

    @Schema(description = "成果报告ID")
    private String achievementReportId;
    @Schema(description = "成果报告List")
    private List<AchievementReportDO> achievementReportList;

    @Schema(description = "项目成果验收ID")
    private String projectAcceptanceId;
    @Schema(description = "项目成果验收List")
    private List<ProjectAcceptanceSaveReqVO> projectAcceptanceList;

    @Schema(description = "项目施工进度ID")
    private String projectScheduleId;
    @Schema(description = "项目施工进度List")
    private List<ProjectScheduleDO> projectScheduleList;

    @Schema(description = "危险性较大工程管理ID")
    private String hazardousEngineeringManagementId;
    private List<HazardousEngineeringManagementDO> hazardousEngineeringManagementList;

    @Schema(description = "特种设备管理ID")
    private String specialEquipmentManagementId;
    private List<SpecialEquipmentManagementDO> specialEquipmentManagementList;

    @Schema(description = "用户id", example = "21163")
    private Long userId;

    @Schema(description = "部门id", example = "7973")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "18454")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "流程类型", example = "2")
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
