package cn.iocoder.yudao.module.supplier.dal.dataobject.performance;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Schema(description = "业绩信息表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_performance_info")
public class PerformanceInfoDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "contract_name")
    @Schema(description = "合同名称")
    private String contractName;

    @TableField(value = "contract_number")
    @Schema(description = "合同编号")
    private String contractNumber;

    @TableField(value = "contract_amount")
    @Schema(description = "合同金额")
    private String contractAmount;

    @TableField(value = "contract_sign_date")
    @Schema(description = "合同签订时间")
    private String contractSignDate;

    @TableField(value = "contract_fulfillment_location")
    @Schema(description = "合同履行地点")
    private String contractFulfillmentLocation;

    @TableField(value = "contract_completion_date")
    @Schema(description = "合同履行完毕时间")
    private String contractCompletionDate;

    @TableField(value = "contract_performance_evaluation")
    @Schema(description = "合同履约评价")
    private String contractPerformanceEvaluation;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;

    @TableField(value = "created_at")
    @Schema(description = "")
    private Date createdAt;

    @TableField(value = "updated_at")
    @Schema(description = "")
    private Date updatedAt;
}