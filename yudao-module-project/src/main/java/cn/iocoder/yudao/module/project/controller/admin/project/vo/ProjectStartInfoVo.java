package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Schema(description = "项目管理 - 项目启动信息 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectStartInfoVo extends PageParam {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "项目名称不能为空")
    private String projectName;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String projectNumber;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同签订时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime contractSignTime;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "项目类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "项目类型不能为空")
    private String projectCategory;

    @Schema(description = "工程类别")
    private String engineeringType;

    @Schema(description = "是否重大项目")
    private String isMajorProject;

    @Schema(description = "项目业主")
    private String projectOwner;

    @Schema(description = "服务期限开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime servicePeriodStart;

    @Schema(description = "服务期限结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime servicePeriodEnd;

    @Schema(description = "预算金额（万元）")
    @DecimalMin(value = "0", message = "预算金额不能小于0")
    private BigDecimal budgetAmount;

    @Schema(description = "是否成立项目部")
    private String isProjectDepartment;

    @Schema(description = "新项目部名称")
    private String newDepartmentName;

    @Schema(description = "印章名称")
    private String sealName;

    @Schema(description = "盖章材料上传文件路径")
    private List<Map<String, String>> fileUploadBefore;

    @Schema(description = "盖章后材料上传文件路径")
    private List<Map<String, String>> fileUploadAfter;

    @Schema(description = "项目所属部门ID")
    private Long projectDeptId;

    @Schema(description = "项目所属部门")
    private String productionUnit;

    @Schema(description = "项目负责人")
    private String projectLeaderPerson;

    @Schema(description = "是否任命总监")
    private String isDirector;

    @Schema(description = "总监任命书文件路径")
    private List<Map<String, String>> directorFile;

    @Schema(description = "项目管理人员情况（JSON格式）")
    private String projectManagementInfo;

    @Schema(description = "是否年度新承接项目（移民监督评估）")
    private String isNewProject;

    @Schema(description = "任务承接是否通过公司评审（移民监督评估）")
    private String isReview;

    @Schema(description = "是否线下评审（移民监督评估）")
    private String isOfflineReview;

    @Schema(description = "选择评审表（移民监督评估）")
    private String reviewTable;

    @Schema(description = "项目级别（移民监督评估）")
    private String projectLevel;

    @Schema(description = "项目所属单位（移民监督评估）")
    private String projectUnit;

    @Schema(description = "工作站(项目部、室)（移民监督评估）")
    private String workstation;

    @Schema(description = "开工时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime projectStartTime;

    @Schema(description = "计划完成时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime projectPlanEndTime;

    @Schema(description = "委托单位")
    private String clientName;

    @Schema(description = "项目总投资（万元）")
    @DecimalMin(value = "0", message = "项目总投资不能小于0")
    private BigDecimal totalInvestment;

    @Schema(description = "其中移民总投资（万元）")
    @DecimalMin(value = "0", message = "移民总投资不能小于0")
    private BigDecimal immigrationTotalInvestment;

    @Schema(description = "合同金额（万元）")
    @DecimalMin(value = "0", message = "合同金额不能小于0")
    private BigDecimal contractAmount;

    @Schema(description = "项目地点")
    private String projectLocation;

    @Schema(description = "项目所在地（详细地址）")
    private String projectLocationDetail;

    @Schema(description = "经纬度坐标 (JSON格式: {\"lat\": 39.9042, \"lng\": 116.4074})")
    private String locationCoordinates;

    @Schema(description = "工程规模")
    private String projectScale;

    @Schema(description = "工作内容")
    private String workContent;

    @Schema(description = "专业工程师")
    private String professionalEngineer;

    @Schema(description = "项目人员安排（JSON格式）")
    private String personnelArrangement;

    @Schema(description = "流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态")
    private String processStatus;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "创建者姓名")
    private String creator;

    @Schema(description = "修改者姓名")
    private String updater;

    @Schema(description = "部门ID")
    private Long deptId;

    @Schema(description = "是否删除")
    private Integer deleted;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "流程定义KEY")
    private String processDefinitionKey;

    @Schema(description = "承接方式（咨询、工程监理）")
    private String acceptMode;

    @Schema(description = "其他主要参与人员（咨询）")
    private String otherParticipants;

    @Schema(description = "其他有关情况说明（咨询）")
    private String otherInfo;

    @Schema(description = "等级（工程监理）")
    private String grade;

    @Schema(description = "项目行业主管部门（工程监理）")
    private String industryDepartment;

    @Schema(description = "施工工期（天，工程监理）")
    private String constructionDays;

    @Schema(description = "是否纳入全国建筑市场监管公共服务平台（工程监理）")
    private String nationalPlatform;

    @Schema(description = "全国建筑市场监管公共服务平台所示工程基本信息与合同信息相一致（工程监理）")
    private String platformConsistent;

    @Schema(description = "是否涉及危险性较大工程（工程监理）")
    private String hazardousEngineering;

    @Schema(description = "是否涉及特种设备（工程监理）")
    private String specialEquipment;

    @Schema(description = "不一致情况说明（工程监理）")
    private String inconsistencyDesc;

    @Schema(description = "是否在省（市）主管部门备案（工程监理）")
    private String isRecord;

    @Schema(description = "备案部门名称（工程监理）")
    private String recordDeptName;

    @Schema(description = "备案总监（工程监理）")
    private String recordDirector;

    @Schema(description = "备案专业监理工程师（工程监理）")
    private String recordEngineer;

    @Schema(description = "备案监理员（工程监理）")
    private String recordSupervisor;

    @Schema(description = "项目总监（负责人）（工程监理）")
    private String projectDirector;

    @Schema(description = "专业监理工程师（工程监理）")
    private String supervisingEngineer;

    @Schema(description = "监理员（工程监理）")
    private String supervisor;

    @Schema(description = "项目级别/项目分类")
    private String engineer;

}
