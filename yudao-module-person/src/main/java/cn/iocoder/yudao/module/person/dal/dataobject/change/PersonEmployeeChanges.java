package cn.iocoder.yudao.module.person.dal.dataobject.change;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 员工变化情况表
 */
@Schema(description = "员工变化情况表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "person_employee_changes")
public class PersonEmployeeChanges {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联人员增减表ID
     */
    @TableField(value = "person_staff_change_id")
    @Schema(description = "关联人员增减表ID")
    private Long personStaffChangeId;

    /**
     * 姓名
     */
    @TableField(value = "`name`")
    @Schema(description = "姓名")
    private String name;

    /**
     * 性别
     */
    @TableField(value = "sex")
    @Schema(description = "性别")
    private String sex;

    /**
     * 出生年月
     */
    @TableField(value = "birthday")
    @Schema(description = "出生年月")
    private String birthday;

    /**
     * 身份证号码
     */
    @TableField(value = "id_card")
    @Schema(description = "身份证号码")
    private String idCard;

    /**
     * 毕业学校
     */
    @TableField(value = "graduate_school")
    @Schema(description = "毕业学校")
    private String graduateSchool;

    /**
     * 毕业时间
     */
    @TableField(value = "graduate_data")
    @Schema(description = "毕业时间")
    private String graduateData;

    /**
     * 学历
     */
    @TableField(value = "qualification")
    @Schema(description = "学历")
    private String qualification;

    /**
     * 毕业证专业
     */
    @TableField(value = "graduate_major")
    @Schema(description = "毕业证专业")
    private String graduateMajor;

    /**
     * 职称
     */
    @TableField(value = "professional_title")
    @Schema(description = "职称")
    private String professionalTitle;

    /**
     * 新增/内转/减少/外传
     */
    @TableField(value = "`type`")
    @Schema(description = "新增/内转/减少/外传")
    private String type;

    /**
     * 起薪或停薪日期
     */
    @TableField(value = "salary_data")
    @Schema(description = "起薪或停薪日期")
    private String salaryData;

    /**
     * 现所属单位
     */
    @TableField(value = "current_dept")
    @Schema(description = "现所属单位")
    private String currentDept;

    /**
     * 原所属单位
     */
    @TableField(value = "old_dept")
    @Schema(description = "原所属单位")
    private String oldDept;

    /**
     * 合同类型
     */
    @TableField(value = "contract_type")
    @Schema(description = "合同类型")
    private String contractType;

    /**
     * 备注
     */
    @TableField(value = "remark")
    @Schema(description = "备注")
    private String remark;
}
