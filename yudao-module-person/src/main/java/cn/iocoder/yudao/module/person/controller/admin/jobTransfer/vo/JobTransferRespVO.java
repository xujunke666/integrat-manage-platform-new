package cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 调岗管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class JobTransferRespVO {

    @Schema(description = "主键")
    private Long id;

    @Schema(description = "类型  1:内调 2:外调", example = "1")
    @ExcelProperty("类型  1:内调 2:外调")
    private String transferType;

    @Schema(description = "申报日期")
    @ExcelProperty("申报日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime declareDate;

    @Schema(description = "调入项目部（站、室）")
    @ExcelProperty("调入项目部（站、室）")
    private String transferInProjectDepartment;

    @Schema(description = "调出项目部（站、室）")
    @ExcelProperty("调出项目部（站、室）")
    private String transferOutProjectDepartment;

    @Schema(description = "调入单位")
    @ExcelProperty("调入单位")
    private String transferInUnit;

    @Schema(description = "调出单位")
    @ExcelProperty("调出单位")
    private String transferOutUnit;

    @Schema(description = "调入部门")
    @ExcelProperty("调入部门")
    private String transferInDepartment;

    @Schema(description = "调出部门")
    @ExcelProperty("调出部门")
    private String transferOutDepartment;

    @Schema(description = "调动员工姓名", example = "王五")
    @ExcelProperty("调动员工姓名")
    private String employeeName;

    @Schema(description = "身份证号")
    @ExcelProperty("身份证号")
    private String idCard;

    @Schema(description = "调动类别")
    @ExcelProperty("调动类别")
    private String transferCategory;

    @Schema(description = "拟到新岗位日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @ExcelProperty("拟到新岗位日期")
    private LocalDateTime transferInTime;

    @Schema(description = "调出时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @ExcelProperty("调出时间")
    private LocalDateTime transferOutTime;

    @Schema(description = "借调期限开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @ExcelProperty("借调期限开始时间")
    private LocalDateTime secondmentStartTime;

    @Schema(description = "借调期限结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @ExcelProperty("借调期限结束时间")
    private LocalDateTime secondmentEndTime;

    @Schema(description = "调动原因", example = "不香")
    @ExcelProperty("调动原因")
    private String transferReason;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String operator;

    @Schema(description = "调入项目部负责人")
    @ExcelProperty("调入项目部负责人")
    private String transferInProjectLeader;

    @Schema(description = "调出项目部负责人")
    @ExcelProperty("调出项目部负责人")
    private String transferOutProjectLeader;

    @Schema(description = "部门（单位负责人）负责人")
    @ExcelProperty("部门（单位负责人）负责人")
    private String unitLeader;

    @Schema(description = "调入部门负责人")
    @ExcelProperty("调入部门负责人")
    private String transferInDepartmentLeader;

    @Schema(description = "调出部门负责人")
    @ExcelProperty("调出部门负责人")
    private String transferOutDepartmentLeader;

    @Schema(description = "流程实例的编号", example = "23519")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "用户id", example = "22367")
    private Long userId;

    @Schema(description = "用户id", example = "14042")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;
}
