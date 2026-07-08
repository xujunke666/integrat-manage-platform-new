package cn.iocoder.yudao.module.person.controller.admin.check.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 试用期考核 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18015")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "所在单位")
    @ExcelProperty("所在单位")
    private String employOrgan;

    @Schema(description = "姓名", example = "赵六")
    @ExcelProperty("姓名")
    private String name;

    @Schema(description = "试用期开始时间")
    @ExcelProperty("试用期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime trialPeriodStartTime;

    @Schema(description = "试用期结束时间")
    @ExcelProperty("试用期结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime trialPeriodEndTime;

    @Schema(description = "工作绩效")
    @ExcelProperty("工作绩效")
    private String workPerformance;

    @Schema(description = "工作能力")
    @ExcelProperty("工作能力")
    private String workAbility;

    @Schema(description = "工作态度")
    @ExcelProperty("工作态度")
    private String workAttitude;

    @Schema(description = "综合素质")
    @ExcelProperty("综合素质")
    private String compreQuality;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "审批状态")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "流程实例的编号", example = "26710")
    private String processInstanceId;

}
