package cn.iocoder.yudao.module.supplier.dal.dataobject.shareholder;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Schema(description = "股东信息表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_shareholder_info")
public class ShareholderInfoDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "shareholder_name")
    @Schema(description = "股东名称")
    private String shareholderName;

    @TableField(value = "shareholder_type")
    @Schema(description = "股东类型")
    private String shareholderType;

    @TableField(value = "shareholding_ratio")
    @Schema(description = "持股比例(%)")
    private String shareholdingRatio;

    @TableField(value = "subscribed_capital")
    @Schema(description = "认缴出资额(万元)")
    private String subscribedCapital;

    @TableField(value = "subscription_date")
    @Schema(description = "认缴出资日期")
    private Date subscriptionDate;

    @TableField(value = "`position`")
    @Schema(description = "任职职务")
    private String position;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;
}