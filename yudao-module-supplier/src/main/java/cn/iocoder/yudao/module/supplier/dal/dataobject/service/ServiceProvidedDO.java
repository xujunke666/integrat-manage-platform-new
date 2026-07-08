package cn.iocoder.yudao.module.supplier.dal.dataobject.service;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "所提供服务信息表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_service_provided")
public class ServiceProvidedDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "service_name")
    @Schema(description = "所提供服务名称")
    private String serviceName;

    @TableField(value = "brand")
    @Schema(description = "品牌")
    private String brand;

    @TableField(value = "required_certificates")
    @Schema(description = "所需证书")
    private String requiredCertificates;

    @TableField(value = "origin_manufacturer")
    @Schema(description = "原产地/制造商名称")
    private String originManufacturer;

    @TableField(value = "annual_production_scale")
    @Schema(description = "年产规模")
    private String annualProductionScale;

    @TableField(value = "service_cycle")
    @Schema(description = "生产周期/供货周期/服务周期")
    private String serviceCycle;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;
}