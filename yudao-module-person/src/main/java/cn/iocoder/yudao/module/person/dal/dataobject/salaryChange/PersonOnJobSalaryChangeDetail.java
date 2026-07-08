package cn.iocoder.yudao.module.person.dal.dataobject.salaryChange;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关联在职职工工资变更表
 */
@Schema(description = "关联在职职工工资变更表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "person_on_job_salary_change_detail")
public class PersonOnJobSalaryChangeDetail {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联在职职工工资变更表ID
     */
    @TableField(value = "person_on_job_salary_change_id")
    @Schema(description = "关联在职职工工资变更表ID")
    private Long personOnJobSalaryChangeId;

    /**
     * 所属单位
     */
    @TableField(value = "department")
    @Schema(description = "所属单位")
    private String department;

    /**
     * 姓名
     */
    @TableField(value = "`name`")
    @Schema(description = "姓名")
    private String name;

    /**
     * 身份证号
     */
    @TableField(value = "id_card")
    @Schema(description = "身份证号")
    private String idCard;

    /**
     * 变更类型
     */
    @TableField(value = "change_type")
    @Schema(description = "变更类型")
    private String changeType;

    /**
     * 变更前
     */
    @TableField(value = "before_change")
    @Schema(description = "变更前")
    private String beforeChange;

    /**
     * 变更后
     */
    @TableField(value = "after_change")
    @Schema(description = "变更后")
    private String afterChange;

    /**
     * 是否变化工资
     */
    @TableField(value = "is_salary_changed")
    @Schema(description = "是否变化工资")
    private String isSalaryChanged;

    /**
     * 变化前技术工资
     */
    @TableField(value = "before_Technical_salary")
    @Schema(description = "变化前技术工资")
    private String beforeTechnicalSalary;

    /**
     * 变化后技术工资
     */
    @TableField(value = "after_technical_salary")
    @Schema(description = "变化后技术工资")
    private String afterTechnicalSalary;

    /**
     * 变更时间
     */
    @TableField(value = "change_time")
    @Schema(description = "变更时间")
    private String changeTime;

    /**
     * 备注
     */
    @TableField(value = "remark")
    @Schema(description = "备注")
    private String remark;
}
