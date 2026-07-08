package cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 培训信息汇总分页 Request VO")
@Data
public class TrainingInfoPageReqVO extends PageParam {

    @Schema(description = "培训班名称", example = "赵六")
    private String trainingName;

    @Schema(description = "培训内容")
    private String trainingContent;

    @Schema(description = "培训形式")
    private String trainingFormat;

    @Schema(description = "培训开始时间")
    private String[] startTime;

    @Schema(description = "培训结束时间")
    private String[] endTime;

    @Schema(description = "主办单位")
    private String sponsorUnit;

    @Schema(description = "承办单位")
    private String organizerUnit;

    @Schema(description = "培训学时")
    private BigDecimal trainingHours;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    private String[] createTime;

}
