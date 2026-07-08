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
 * 关联劳动合同续订变更表格2数据
 */
@Schema(description = "关联劳动合同续订变更表格2数据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "person_contract_renewal_change_table_two")
public class PersonContractRenewalChangeTableTwo {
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
     * 续订/变更合同
     */
    @TableField(value = "contract_change_type")
    @Schema(description = "续订/变更合同")
    private String contractChangeType;

    /**
     * 续订/变更合同理由
     */
    @TableField(value = "change_reason")
    @Schema(description = "续订/变更合同理由")
    private String changeReason;

    /**
     * 变更后合同类型
     */
    @TableField(value = "new_contract_ype")
    @Schema(description = "变更后合同类型")
    private String newContractYpe;

    /**
     * 变更后合同期限
     */
    @TableField(value = "new_contract_period")
    @Schema(description = "变更后合同期限")
    private String newContractPeriod;

    /**
     * 变更后合同开始日期
     */
    @TableField(value = "new_contract_start_date")
    @Schema(description = "变更后合同开始日期")
    private String newContractStartDate;

    /**
     * 变更后合同结束日期
     */
    @TableField(value = "new_contract_end_date")
    @Schema(description = "变更后合同结束日期")
    private String newContractEndDate;

    /**
     * 部门ID
     */
    @TableField(value = "dept_id")
    @Schema(description = "部门ID")
    private Long deptId;

    /**
     * 流程实例的编号
     */
    private String processInstanceId;

    @TableField(value = "process_status")
    private String processStatus;

    @TableField(value = "process_reason")
    private String processReason;
}
