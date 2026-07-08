package cn.iocoder.yudao.module.person.controller.admin.resign.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 离职审批 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ResignRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18783")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "申请人-姓名", example = "王五")
    @ExcelProperty("申请人-姓名")
    private String applicantName;

    @Schema(description = "申请人-离职日期")
    @ExcelProperty("申请人-离职日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate applicantResignDate;

    @Schema(description = "申请人-部门")
    @ExcelProperty("申请人-部门")
    private String applicantDept;

    @Schema(description = "离职类型", example = "1")
    @ExcelProperty("离职类型")
    private String resignType;

    @Schema(description = "离职报告--前端传递参数，用于接受附件List")
    private List<FileRespVO> resignReportList;
    private Set<Long> resignReportIds;

    @Schema(description = "流程实例的编号", example = "18608")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;
}
