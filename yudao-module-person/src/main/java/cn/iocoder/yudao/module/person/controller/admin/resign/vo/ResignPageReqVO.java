package cn.iocoder.yudao.module.person.controller.admin.resign.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 离职审批分页 Request VO")
@Data
public class ResignPageReqVO extends PageParam {

    @Schema(description = "申请人-离职日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] applicantResignDate;

    @Schema(description = "申请人-部门")
    private String applicantDept;

    @Schema(description = "离职类型", example = "1")
    private String resignType;

    @Schema(description = "审批状态")
    private String processStatus;
}
