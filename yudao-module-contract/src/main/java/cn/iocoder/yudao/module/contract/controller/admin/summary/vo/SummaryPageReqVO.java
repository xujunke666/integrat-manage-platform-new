package cn.iocoder.yudao.module.contract.controller.admin.summary.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 合同汇总分页 Request VO")
@Data
public class SummaryPageReqVO extends PageParam {

    @Schema(description = "项目类型", example = "1")
    private String projectType;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同名称", example = "张三")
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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] contractSignDate;

    @Schema(description = "生产单位")
    private String productionUnit;

    @Schema(description = "合同负责人")
    private String organizePerson;

    @Schema(description = "移交人")
    private String transferor;

    @Schema(description = "移交日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] transferDate;

    @Schema(description = "存档情况", example = "1")
    private String archiveStatus;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "到款实时情况")
    private String paymentNowSituation;

    @Schema(description = "付款实时情况")
    private String disburseNowSituation;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "用户ID", example = "3248")
    private Long userId;

    @Schema(description = "部门ID", example = "19280")
    private Long deptId;

    @Schema(description = "业务分类")
    private String businessClassify;

    @Schema(description = "合同分级 1：一般合同 2：重要合同")
    private String contractLevel;

    @Schema(description = "合同承接方式")
    private String contractUndertakeMethod;

    @Schema(description = "是否外协/采购/对外支付合同 1：是 ，2：否")
    private String isOtherContract;

    @Schema(description = "合同签订日期区间(联表 contract_review_sign.contract_sign_time)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] contractSignTime;

    @Schema(description = "合同执行完成日期区间(联表 contract_review_sign.contract_exec_end_time)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] contractExecEndTime;

    @Schema(description = "合同金额最小值(元,与 SummaryDO.contract_amount 比较时 ÷10000)")
    private BigDecimal contractAmountMin;

    @Schema(description = "合同金额最大值(元)")
    private BigDecimal contractAmountMax;

}
