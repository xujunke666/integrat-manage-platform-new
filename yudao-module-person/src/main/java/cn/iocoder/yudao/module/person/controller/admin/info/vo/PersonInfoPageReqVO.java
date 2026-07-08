package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;


@Schema(description = "管理后台 - 人员信息分页 Request VO")
@Data
public class PersonInfoPageReqVO extends PageParam {

    @Schema(description = "归属部门ID", example = "32577")
    private Long deptId;

    @Schema(description = "姓名", example = "李四")
    private String name;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "入职时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] joinCompanyDate;

    @Schema(description = "政治面貌", example = "2")
    private String[] politicalStatus;

    @Schema(description = "职级")
    private String[] jobLevel;

    @Schema(description = "证书类型")
    private String[] certificateType;

    @Schema(description = "奖项类型")
    private String[] awardType;

    @Schema(description = "职称")
    private String[] professionalTitle;

    @Schema(description = "ID列表")
    private Long[] excludeIds;

}
