package cn.iocoder.yudao.module.person.controller.admin.check.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 试用期考核分页 Request VO")
@Data
public class CheckPageReqVO extends PageParam {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18015")
    private Long id;

    @Schema(description = "姓名", example = "赵六")
    private String name;

    @Schema(description = "所在单位")
    private String employOrgan;

    @Schema(description = "试用期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date trialPeriodStartTime;

    @Schema(description = "试用期结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date trialPeriodEndTime;

    @Schema(description = "审批状态")
    private String processStatus;

}
