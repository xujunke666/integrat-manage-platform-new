package cn.iocoder.yudao.module.contract.controller.admin.summary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Schema(description = "管理后台 - 合同汇总按模板导出 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class SummaryExportReqVO extends SummaryPageReqVO {

    @Schema(description = "导出模板类型: income=收入合同, expense=支出合同", requiredMode = Schema.RequiredMode.REQUIRED, example = "income")
    @NotBlank(message = "导出模板类型不能为空")
    private String type;

    @Schema(description = "勾选导出的记录ID列表;不传则按上方筛选条件全量导出", example = "[1,2,3]")
    private List<Long> ids;

}
