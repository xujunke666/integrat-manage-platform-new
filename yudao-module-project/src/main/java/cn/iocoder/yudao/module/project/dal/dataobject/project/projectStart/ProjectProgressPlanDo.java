package cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName(value = "project_progress_plan")
public class ProjectProgressPlanDo extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "project_id")
    private Long projectId;

    @TableField(value = "parent_id")
    private Long parentId;

    @TableField(value = "node_level")
    private Integer nodeLevel;

    @TableField(value = "label")
    private String label;

    @TableField(value = "detail_task")
    private String detailTask;

    @TableField(value = "action")
    private String action;

    @TableField(value = "executor")
    private String executor;

    @TableField(value = "status")
    private String status;

    @TableField(value = "start_date")
    private LocalDateTime startDate;

    @TableField(value = "deadline")
    private LocalDateTime deadline;

    @TableField(value = "actual_complete_date")
    private LocalDateTime actualCompleteDate;

    @TableField(value = "is_overdue")
    private Integer isOverdue;

    @TableField(value = "priority")
    private String priority;

    @TableField(value = "remark")
    private String remark;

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

    @TableField(value = "sort_order")
    private Integer sortOrder;

}
