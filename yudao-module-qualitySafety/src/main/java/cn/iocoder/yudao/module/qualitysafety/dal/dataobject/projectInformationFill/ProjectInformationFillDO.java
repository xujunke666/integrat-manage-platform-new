package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 项目信息填报 DO
 *
 * @author xu
 */
@TableName("quality_safety_project_information_fill")
@KeySequence("quality_safety_project_information_fill_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectInformationFillDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目管理表ID
     */
    private Long projectManageId;
    /**
     * 季度
     */
    private String quarter;
    /**
     * 表标题
     */
    private String tableTitle;
    /**
     * 是否新承接项目/是否年度新承接项目
     */
    private String isNewProject;
    /**
     * 任务承接是否通过公司评审/项目承接是否通过公司评审
     */
    private String isCompanyReviewPassed;
    /**
     * 是否线下评审
     */
    private String isOfflineReview;
    /**
     * 选择评审表
     */
    private String reviewFormSelection;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目编号
     */
    private String projectNumber;
    /**
     * 项目类型
     */
    private String projectType;
    /**
     * 项目级别
     */
    private String projectLevel;
    /**
     * 项目分类
     */
    private String projectCategory;
    /**
     * 工程类别
     */
    private String engineeringCategory;
    /**
     * 等级
     */
    private String level;
    /**
     * 项目行业主管部门
     */
    private String projectCompetentDept;
    /**
     * 承接方式
     */
    private String acceptMode;
    /**
     * 项目所属单位
     */
    private String projectUnit;
    /**
     * 工作站(项目部、室)
     */
    private String workstation;
    /**
     * 项目地点
     */
    private String projectLocation;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 合同编号
     */
    private String contractNumber;
    /**
     * 合同签订时间
     */
    private String contractSigningTime;
    /**
     * 委托单位
     */
    private String clientUnit;
    /**
     * 项目开始时间/开工时间
     */
    private String projectStartTime;
    /**
     * 项目计划完成时间/计划完成时间/计划完工时间
     */
    private String projectPlannedCompletionTime;
    /**
     * 项目总投资(万元)/工程建设总投资(万元)
     */
    private String totalProjectInvestment;
    /**
     * 其中移民总投资(万元)
     */
    private String migrantInvestment;
    /**
     * 合同金额(万元)
     */
    private String contractAmount;
    /**
     * 工程规模/工程建设规模
     */
    private String engineeringScale;
    /**
     * 项目负责人
     */
    private String projectManager;
    /**
     * 其他主要参与人员
     */
    private String otherParticipants;
    /**
     * 其他有关情况说明
     */
    private String otherRelatedDescription;
    /**
     * 主要工作内容
     */
    private String mainWorkContent;
    /**
     * 施工工期(天)
     */
    private String constructionDays;
    /**
     * 是否纳入全国建筑市场监管公共服务平台
     */
    private String isIncludedInNationalPlatform;
    /**
     * 全国建筑市场监管公共服务平台所示工程基本信息与合同信息相一致
     */
    private String isPlatformInfoConsistent;
    /**
     * 不一致情况说明
     */
    private String inconsistentDescription;
    /**
     * 是否涉及危险性较大工程
     */
    private String hazardousEngineering;
    /**
     * 是否涉及特种设备
     */
    private String specialEquipment;
    /**
     * 专业工程师
     */
    private String professionalEngineer;
    /**
     * 其它有关情况说明
     */
    private String otherRelatedNotes;
    /**
     * 是否在省（市） 主管部门备案
     */
    private String isRecord;
    /**
     * 备案部门名称
     */
    private String filingDepartment;
    /**
     * 备案总监
     */
    private String filingDirector;
    /**
     * 备案专业监理工程师
     */
    private String filingProfessionalSupervisor;
    /**
     * 备案监理员
     */
    private String filingSupervisor;
    /**
     * 项目总监（负责人）
     */
    private String projectDirector;
    /**
     * 专业监理工程师
     */
    private String professionalSupervisor;
    /**
     * 监理员
     */
    private String supervisor;
    /**
     * 项目进展情况ID
     */
    private String projectProgressId;
    /**
     * 项目技术体系文件ID
     */
    private String projectTechSystemFileId;
    /**
     * 成果报告ID
     */
    private String achievementReportId;
    /**
     * 项目成果验收ID
     */
    private String projectAcceptanceId;
    /**
     * 项目施工进度ID
     */
    private String projectScheduleId;
    /**
     * 危险性较大工程管理ID
     */
    private String hazardousEngineeringManagementId;
    /**
     * 特种设备管理ID
     */
    private String specialEquipmentManagementId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 部门id
     */
    private Long deptId;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 审批状态
     */
    private String processStatus;
    /**
     * 流程类型
     */
    private String bpmType;
    /**
     * 是否成立项目部
     */
    private String isProjectDepartment;
    /**
     * 项目所属部门
     */
    private String productionUnit;
    /**
     * 项目负责人
     */
    private String projectLeaderPerson;
    /**
     * 是否任命总监
     */
    private String isDirector;
}
