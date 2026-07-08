package cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.FastjsonTypeHandler;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName(value = "project_start_info", autoResultMap = true)
public class ProjectStartInfoDo extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "project_name")
    private String projectName;

    @TableField(value = "project_number")
    private String projectNumber;

    @TableField(value = "contract_number")
    private String contractNumber;

    @TableField(value = "contract_sign_time")
    private LocalDateTime contractSignTime;

    @TableField(value = "contract_name")
    private String contractName;

    @TableField(value = "project_category")
    private String projectCategory;

    @TableField(value = "engineering_type")
    private String engineeringType;

    @TableField(value = "is_major_project")
    private String isMajorProject;

    @TableField(value = "project_owner")
    private String projectOwner;

    @TableField(value = "service_period_start")
    private LocalDateTime servicePeriodStart;

    @TableField(value = "service_period_end")
    private LocalDateTime servicePeriodEnd;

    @TableField(value = "budget_amount")
    private BigDecimal budgetAmount;

    @TableField(value = "is_project_department")
    private String isProjectDepartment;

    @TableField(value = "new_department_name")
    private String newDepartmentName;

    @TableField(value = "seal_name")
    private String sealName;

    @TableField(value = "file_upload_before", typeHandler = FastjsonTypeHandler.class)
    private List<Map<String, String>> fileUploadBefore;

    @TableField(value = "file_upload_after", typeHandler = FastjsonTypeHandler.class)
    private List<Map<String, String>> fileUploadAfter;

    @TableField(value = "project_dept_id")
    private Long projectDeptId;

    @TableField(value = "production_unit")
    private String productionUnit;

    @TableField(value = "is_director")
    private String isDirector;

    @TableField(value = "director_file", typeHandler = FastjsonTypeHandler.class)
    private List<Map<String, String>> directorFile;

    @TableField(value = "project_management_info")
    private String projectManagementInfo;

    @TableField(value = "is_new_project")
    private String isNewProject;

    @TableField(value = "is_review")
    private String isReview;

    @TableField(value = "is_offline_review")
    private String isOfflineReview;

    @TableField(value = "review_table")
    private String reviewTable;

    @TableField(value = "project_level")
    private String projectLevel;

    @TableField(value = "project_unit")
    private String projectUnit;

    @TableField(value = "workstation")
    private String workstation;

    @TableField(value = "project_start_time")
    private LocalDateTime projectStartTime;

    @TableField(value = "project_plan_end_time")
    private LocalDateTime projectPlanEndTime;

    @TableField(value = "client_name")
    private String clientName;

    @TableField(value = "total_investment")
    private BigDecimal totalInvestment;

    @TableField(value = "immigration_total_investment")
    private BigDecimal immigrationTotalInvestment;

    @TableField(value = "contract_amount")
    private BigDecimal contractAmount;

    @TableField(value = "project_location")
    private String projectLocation;

    @TableField(value = "project_location_detail")
    private String projectLocationDetail;

    @TableField(value = "location_coordinates")
    private String locationCoordinates;

    @TableField(value = "project_scale")
    private String projectScale;

    @TableField(value = "work_content")
    private String workContent;

    @TableField(value = "project_leader_person")
    private String projectLeaderPerson;

    @TableField(value = "professional_engineer")
    private String professionalEngineer;

    @TableField(value = "personnel_arrangement")
    private String personnelArrangement;

    @TableField(value = "process_instance_id")
    private String processInstanceId;

    @TableField(value = "process_status")
    private String processStatus;

    @TableField(value = "user_id")
    private Long userId;

    @TableField(value = "dept_id")
    private Long deptId;

    @TableField(value = "form_datas")
    private String formDatas;

    @TableField(value = "process_definition_key")
    private String processDefinitionKey;

    @TableField(value = "accept_mode")
    private String acceptMode;

    @TableField(value = "other_participants")
    private String otherParticipants;

    @TableField(value = "other_info")
    private String otherInfo;

    @TableField(value = "grade")
    private String grade;

    @TableField(value = "industry_department")
    private String industryDepartment;

    @TableField(value = "construction_days")
    private String constructionDays;

    @TableField(value = "national_platform")
    private String nationalPlatform;

    @TableField(value = "platform_consistent")
    private String platformConsistent;

    @TableField(value = "hazardous_engineering")
    private String hazardousEngineering;

    @TableField(value = "special_equipment")
    private String specialEquipment;

    @TableField(value = "inconsistency_desc")
    private String inconsistencyDesc;

    @TableField(value = "is_record")
    private String isRecord;

    @TableField(value = "record_dept_name")
    private String recordDeptName;

    @TableField(value = "record_director")
    private String recordDirector;

    @TableField(value = "record_engineer")
    private String recordEngineer;

    @TableField(value = "record_supervisor")
    private String recordSupervisor;

    @TableField(value = "project_director")
    private String projectDirector;

    @TableField(value = "supervising_engineer")
    private String supervisingEngineer;

    @TableField(value = "supervisor")
    private String supervisor;

    @TableField(value = "engineer")
    private String engineer;

}
