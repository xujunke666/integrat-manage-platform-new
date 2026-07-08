package cn.iocoder.yudao.module.person.dal.dataobject.contractChange;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关联劳动合同续订变更表格1数据
 */
@Schema(description = "关联劳动合同续订变更表格1数据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "person_contract_renewal_change_table_one")
public class PersonContractRenewalChangeTableOne {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联在职职工工资变更表ID
     */
    @TableField(value = "person_contract_renewal_change_id")
    @Schema(description = "关联在职职工工资变更表ID")
    private Long personContractRenewalChangeId;

    @TableField(value = "person_id")
    @Schema(description = "人员ID")
    private Long personId;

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
     * 籍贯
     */
    @TableField(value = "nationality")
    @Schema(description = "籍贯")
    private String nationality;

    /**
     * 毕业学校
     */
    @TableField(value = "school")
    @Schema(description = "毕业学校")
    private String school;

    /**
     * 毕业时间
     */
    @TableField(value = "graduation_date")
    @Schema(description = "毕业时间")
    private String graduationDate;

    /**
     * 学历
     */
    @TableField(value = "education")
    @Schema(description = "学历")
    private String education;

    /**
     * 专业
     */
    @TableField(value = "major")
    @Schema(description = "专业")
    private String major;

    /**
     * 职称
     */
    @TableField(value = "title")
    @Schema(description = "职称")
    private String title;

    /**
     * 原合同所在单位
     */
    @TableField(value = "original_company")
    @Schema(description = "原合同所在单位")
    private String originalCompany;

    /**
     * 原合同类型
     */
    @TableField(value = "contract_type")
    @Schema(description = "原合同类型")
    private String contractType;

    /**
     * 合同期限
     */
    @TableField(value = "contract_period")
    @Schema(description = "合同期限")
    private String contractPeriod;

    /**
     * 合同截止日期
     */
    @TableField(value = "contract_end_date")
    @Schema(description = "合同截止日期")
    private String contractEndDate;

    /**
     * 部门ID
     */
    @TableField(value = "dept_id")
    @Schema(description = "部门ID")
    private Long deptId;
}
