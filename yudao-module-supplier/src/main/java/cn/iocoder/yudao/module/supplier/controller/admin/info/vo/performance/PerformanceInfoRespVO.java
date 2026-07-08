package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.performance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 业绩信息 Response VO")
@Data
public class PerformanceInfoRespVO {

    @Schema(description = "")
    private Long id;

    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同金额")
    private String contractAmount;

    @Schema(description = "合同签订时间")
    private String contractSignDate;

    @Schema(description = "合同履行地点")
    private String contractFulfillmentLocation;

    @Schema(description = "合同履行完毕时间")
    private String contractCompletionDate;

    @Schema(description = "合同履约评价")
    private String contractPerformanceEvaluation;

    @Schema(description = "备注")
    private String remarks;
}