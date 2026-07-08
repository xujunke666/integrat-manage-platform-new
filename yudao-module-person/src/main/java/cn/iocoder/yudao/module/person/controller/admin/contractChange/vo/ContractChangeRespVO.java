package cn.iocoder.yudao.module.person.controller.admin.contractChange.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableOne;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableTwo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 劳动合同续订变更 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ContractChangeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32135")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "年月")
    @ExcelProperty("年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "李四")
    @ExcelProperty("部门单位名称")
    private String deptUnitName;

    @Schema(description = "部门经办人")
    @ExcelProperty("部门经办人")
    private String handler;

    @Schema(description = "填表日期")
    @ExcelProperty("填表日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime fillTableDate;

    @Schema(description = "审批状态", example = "1")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "旧表格数据JSON-进行前后对比")
    private List<PersonContractRenewalChangeTableOne> oldTableData;
    @Schema(description = "新表格数据JSON-进行前后对比")
    private List<PersonContractRenewalChangeTableTwo> newTableData;

}
