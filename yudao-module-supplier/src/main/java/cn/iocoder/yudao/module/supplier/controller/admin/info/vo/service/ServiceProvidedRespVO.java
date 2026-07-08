package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.service;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 所提供服务信息 Response VO")
@Data
public class ServiceProvidedRespVO {

    @Schema(description = "")
    private Long id;

    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @Schema(description = "所提供服务名称")
    private String serviceName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "所需证书")
    private String requiredCertificates;

    @Schema(description = "原产地/制造商名称")
    private String originManufacturer;

    @Schema(description = "年产规模")
    private String annualProductionScale;

    @Schema(description = "生产周期/供货周期/服务周期")
    private String serviceCycle;

    @Schema(description = "备注")
    private String remarks;
}