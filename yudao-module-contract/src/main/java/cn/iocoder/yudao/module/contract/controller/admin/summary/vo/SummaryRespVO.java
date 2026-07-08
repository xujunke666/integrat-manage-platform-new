package cn.iocoder.yudao.module.contract.controller.admin.summary.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 合同汇总 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SummaryRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5658")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "项目类型", example = "1")
    @ExcelProperty("项目类型")
    private String projectType;

    @Schema(description = "合同编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("合同编号")
    private String contractNumber;

    @Schema(description = "合同名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("合同名称")
    private String contractName;

    @Schema(description = "项目名", example = "李四")
    @ExcelProperty("项目名")
    private String projectName;

    @Schema(description = "项目当前进度")
    @ExcelProperty("项目当前进度")
    private String projectNowProgress;

    @Schema(description = "项目类别")
    @ExcelProperty("项目类别")
    private String projectCategory;

    @Schema(description = "合同金额（万元）")
    @ExcelProperty("合同金额（万元）")
    private BigDecimal contractAmount;

    @Schema(description = "委托单位")
    @ExcelProperty("委托单位")
    private String clientOrganization;

    @Schema(description = "合同主要内容")
    @ExcelProperty("合同主要内容")
    private String contractMainContent;

    @Schema(description = "履约期限")
    @ExcelProperty("履约期限")
    private String performanceDeadline;

    @Schema(description = "费用及付款方式")
    @ExcelProperty("费用及付款方式")
    private String feesPaymentTerms;

    @Schema(description = "合同签订日期")
    @ExcelProperty("合同签订日期")
    private LocalDateTime contractSignDate;

    @Schema(description = "生产单位")
    @ExcelProperty("生产单位")
    private String productionUnit;

    @Schema(description = "合同负责人")
    @ExcelProperty("合同负责人")
    private String organizePerson;

    @Schema(description = "移交人")
    @ExcelProperty("移交人")
    private String transferor;

    @Schema(description = "移交日期")
    @ExcelProperty("移交日期")
    private LocalDateTime transferDate;

    @Schema(description = "存档情况", example = "1")
    @ExcelProperty("存档情况")
    private String archiveStatus;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "到款实时情况")
    @ExcelProperty("到款实时情况")
    private String paymentNowSituation;

    @Schema(description = "付款实时情况")
    @ExcelProperty("付款实时情况")
    private String disburseNowSituation;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "用户ID", example = "3248")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "部门ID", example = "19280")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "合同评审id", example = "1")
    private Long projectPurchaseId;

}
