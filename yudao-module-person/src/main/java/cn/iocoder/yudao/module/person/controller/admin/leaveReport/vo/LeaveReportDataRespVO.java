package cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 请假报告关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LeaveReportDataRespVO {

    // @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "30990")
    // @ExcelProperty("唯一标识符")
    // private Long id;

    @Schema(description = "请假报告ID，关联person_leave_report.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1807")
    @ExcelProperty("请假报告ID，关联person_leave_report.id")
    private Long personLeaveReportId;

    @Schema(description = "起止时间")
    @ExcelProperty("起止时间")
    private String startEndTime;

    @Schema(description = "地点")
    @ExcelProperty("地点")
    private String location;

    @Schema(description = "事由", example = "不香")
    @ExcelProperty("事由")
    private String reason;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
