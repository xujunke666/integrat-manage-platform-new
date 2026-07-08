package cn.iocoder.yudao.module.contract.controller.admin.summary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 合同汇总新增/修改 Request VO")
@Data
public class SummarySaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5658")
    private Long id;

    @Schema(description = "项目类型", example = "1")
    private String projectType;

    @Schema(description = "合同编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "合同编号不能为空")
    private String contractNumber;

    @Schema(description = "合同名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "合同名称不能为空")
    private String contractName;

    @Schema(description = "项目名", example = "李四")
    private String projectName;

    @Schema(description = "项目当前进度")
    private String projectNowProgress;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "合同金额（万元）")
    private BigDecimal contractAmount;

    @Schema(description = "委托单位")
    private String clientOrganization;

    @Schema(description = "合同主要内容")
    private String contractMainContent;

    @Schema(description = "履约期限")
    private String performanceDeadline;

    @Schema(description = "费用及付款方式")
    private String feesPaymentTerms;

    @Schema(description = "合同签订日期")
    private LocalDateTime contractSignDate;

    @Schema(description = "生产单位")
    private String productionUnit;

    @Schema(description = "项目负责人")
    private String projectLeader;

    @Schema(description = "移交人")
    private String transferor;

    @Schema(description = "移交日期")
    private LocalDateTime transferDate;

    @Schema(description = "存档情况", example = "1")
    private String archiveStatus;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "到款实时情况")
    private String paymentNowSituation;

    @Schema(description = "付款实时情况")
    private String disburseNowSituation;

    @Schema(description = "用户ID", example = "3248")
    private Long userId;

    @Schema(description = "部门ID", example = "19280")
    private Long deptId;

}
