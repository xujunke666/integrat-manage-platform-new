package cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 请假报告 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LeaveReportRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28785")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "请假类型", example = "1")
    @ExcelProperty("请假类型")
    private String leaveReportType;

    @Schema(description = "单位", example = "")
    @ExcelProperty("单位")
    private String deptUnitName;

    @Schema(description = "姓名", example = "赵六")
    @ExcelProperty("姓名")
    private String applicantName;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程实例的编号", example = "27513")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "用户id", example = "10438")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "用户id", example = "24250")
    @ExcelProperty("用户id")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    @ExcelProperty("存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "填表日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fillTableDate;

    @Schema(description = "表格数据")
    private List<LeaveReportDataRespVO> reportDataList;

}
