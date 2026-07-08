package cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 调岗管理分页 Request VO")
@Data
public class JobTransferPageReqVO extends PageParam {

    @Schema(description = "类型  1:内调 2:外调", example = "1")
    private String transferType;

    @Schema(description = "申报日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] declareDate;

    @Schema(description = "审批状态")
    private String processStatus;

}
