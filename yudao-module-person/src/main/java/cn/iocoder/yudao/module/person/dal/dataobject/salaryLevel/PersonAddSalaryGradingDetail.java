package cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关联人员工资定级表
 */
@Schema(description = "关联人员工资定级表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "person_add_salary_grading_detail")
public class PersonAddSalaryGradingDetail {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联人员工资定级表ID
     */
    @TableField(value = "person_add_salary_grading_id")
    @Schema(description = "关联人员工资定级表ID")
    private Long personAddSalaryGradingId;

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
     * 起薪时间
     */
    @TableField(value = "start_salary_date")
    @Schema(description = "起薪时间")
    private String startSalaryDate;

    /**
     * 学历
     */
    @TableField(value = "education")
    @Schema(description = "学历")
    private String education;

    /**
     * 职称
     */
    @TableField(value = "professional_title")
    @Schema(description = "职称")
    private String professionalTitle;

    /**
     * 技术工资
     */
    @TableField(value = "technical_level")
    @Schema(description = "技术工资")
    private String technicalLevel;

    /**
     * 薪级
     */
    @TableField(value = "salary_grade")
    @Schema(description = "薪级")
    private String salaryGrade;

    /**
     * 薪级工资
     */
    @TableField(value = "salary_grade_amount")
    @Schema(description = "薪级工资")
    private String salaryGradeAmount;

    /**
     * 职级
     */
    @TableField(value = "job_level")
    @Schema(description = "职级")
    private String jobLevel;

    /**
     * 岗位工资
     */
    @TableField(value = "post_salary")
    @Schema(description = "岗位工资")
    private String postSalary;

    /**
     * 合计
     */
    @TableField(value = "total_salary")
    @Schema(description = "合计")
    private String totalSalary;

    /**
     * 合同类型
     */
    @TableField(value = "contract_type")
    @Schema(description = "合同类型")
    private String contractType;

    /**
     * 银行卡
     */
    @TableField(value = "bank_card")
    @Schema(description = "银行卡")
    private String bankCard;

    /**
     * 备注
     */
    @TableField(value = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 档位
     */
    @TableField(value = "gear")
    @Schema(description = "档位")
    private String gear;

    @TableField(value = "person_id")
    private Long personId;
}
