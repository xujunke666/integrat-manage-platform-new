package cn.iocoder.yudao.module.person.controller.admin.retirement.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 退休员工审核分页 Request VO")
@Data
public class RetirementPageReqVO extends PageParam {

    @Schema(description = "部门单位", example = "李四")
    private String deptUnitName;

    @Schema(description = "员工姓名", example = "张三")
    private String applicantName;

    @Schema(description = "退休时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] retireTime;

    @Schema(description = "经办人")
    private String operator;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "申报日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] declareDate;

}
