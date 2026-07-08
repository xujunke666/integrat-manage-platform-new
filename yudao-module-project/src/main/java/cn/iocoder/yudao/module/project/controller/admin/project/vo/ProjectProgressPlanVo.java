package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "项目管理 - 项目进度计划 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectProgressPlanVo {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "项目ID（关联project_start_info表）")
    private Long projectId;

    @Schema(description = "父节点ID（用于树形结构）")
    private Long parentId;

    @Schema(description = "节点层级（1：一级节点，2：二级节点）")
    private Integer nodeLevel;

    @Schema(description = "任务分类")
    private String label;

    @Schema(description = "具体监理任务")
    private String detailTask;

    @Schema(description = "监理动作")
    private String action;

    @Schema(description = "负责人")
    private String executor;

    @Schema(description = "进度状态（未开始、进行中、已完成）")
    private String status;

    @Schema(description = "计划开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startDate;

    @Schema(description = "计划完成日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime deadline;

    @Schema(description = "实际完成日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime actualCompleteDate;

    @Schema(description = "是否逾期（0：否，1：是）")
    private Integer isOverdue;

    @Schema(description = "优先级（普通、紧急）")
    private String priority;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序字段")
    private Integer sortOrder;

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

    @Schema(description = "子节点列表（用于树形结构）")
    private List<ProjectProgressPlanVo> children;

}
