package cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 请假报告关联新增/修改 Request VO")
@Data
public class LeaveReportDataSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "30990")
    private Long id;

    @Schema(description = "请假报告ID，关联person_leave_report.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1807")
    private Long personLeaveReportId;

    @Schema(description = "起止时间")
    private String startEndTime;

    @Schema(description = "地点")
    private String location;

    @Schema(description = "事由", example = "不香")
    private String reason;

}
