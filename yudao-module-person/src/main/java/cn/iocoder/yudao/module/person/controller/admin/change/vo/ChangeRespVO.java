package cn.iocoder.yudao.module.person.controller.admin.change.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.person.dal.dataobject.change.PersonEmployeeChanges;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 人员增减 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ChangeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32004")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "年月")
    @ExcelProperty("年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "李四")
    @ExcelProperty("部门单位名称")
    private String deptUnitName;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String handler;

    @Schema(description = "填表日期")
    @ExcelProperty("填表日期")
    private LocalDateTime fillTableDate;

    @Schema(description = "审批状态", example = "2")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "表格数据JSON")
    private List<PersonEmployeeChanges> tableData;

    @Schema(description = "标签类型", example = "6454")
    private String labelType;
    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;

    @Schema(description = "流程实例的编号", example = "1347")
    private String processInstanceId;
}
