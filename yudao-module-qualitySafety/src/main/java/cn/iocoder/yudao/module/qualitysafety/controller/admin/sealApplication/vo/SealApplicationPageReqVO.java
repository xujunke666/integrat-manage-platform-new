package cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 用印申请分页 Request VO")
@Data
public class SealApplicationPageReqVO extends PageParam {

    @Schema(description = "项目管理ID", example = "24563")
    private Long projectManageId;

    @Schema(description = "质量安全文件id", example = "5974")
    private Long qualitySafetyFileId;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "项目名称", example = "王五")
    private String projectName;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "报送单位")
    private String submittingUnit;

    @Schema(description = "合同名称", example = "赵六")
    private String contractName;

    @Schema(description = "报审资料类别")
    private String reviewMaterialCategory;

    @Schema(description = "工程概况")
    private String projectOverview;

    @Schema(description = "报审内容简介")
    private String reviewContentBrief;

    @Schema(description = "附件")
    private String attachment;

    @Schema(description = "填报人")
    private String filler;

    @Schema(description = "填表日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] fillDate;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "流程实例的编号", example = "3962")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;


}
