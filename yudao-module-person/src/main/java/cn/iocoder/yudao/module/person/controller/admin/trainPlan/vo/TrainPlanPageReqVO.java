package cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 人员培训计划审批分页 Request VO")
@Data
public class TrainPlanPageReqVO extends PageParam {

    @Schema(description = "流程编号", example = "11809")
    private String bpmId;

    @Schema(description = "培训名称", example = "赵六")
    private String trainName;

    @Schema(description = "培训人员-选项内容")
    private String trainPersonContent;

    @Schema(description = "培训人员-填写内容")
    private String trainPersonWriteContent;

    @Schema(description = "培训人员-相关附件-id")
    private String trainPersonLinkIds;

    @Schema(description = "培训时间-开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime trainStartDate;

    @Schema(description = "培训时间-截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime trainEndDate;

    @Schema(description = "培训地点")
    private String trainLocation;

    @Schema(description = "培训费用")
    private String trainCost;

    @Schema(description = "培训内容")
    private String trainContent;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "申请部门")
    private String applicantDept;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "流程实例的编号", example = "1609")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "7590")
    private Long userId;

    @Schema(description = "用户id", example = "24949")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

}
