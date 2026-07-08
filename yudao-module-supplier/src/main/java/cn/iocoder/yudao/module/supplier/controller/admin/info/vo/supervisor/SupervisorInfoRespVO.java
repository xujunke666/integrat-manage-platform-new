package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supervisor;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 监事信息 Response VO")
@Data
public class SupervisorInfoRespVO {

    @Schema(description = "")
    private Long id;

    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @Schema(description = "监事名称")
    private String supervisorName;

    @Schema(description = "任职职务")
    private String position;

    @Schema(description = "备注")
    private String remarks;
}