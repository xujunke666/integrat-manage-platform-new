package cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 人员培训计划审批 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TrainPlanRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21387")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "流程编号", example = "11809")
    @ExcelProperty("流程编号")
    private String bpmId;

    @Schema(description = "培训名称", example = "赵六")
    @ExcelProperty("培训名称")
    private String trainName;

    @Schema(description = "培训人员-选项内容")
    @ExcelProperty("培训人员-选项内容")
    private String trainPersonContent;

    @Schema(description = "培训人员-填写内容")
    @ExcelProperty("培训人员-填写内容")
    private String trainPersonWriteContent;

    @ExcelProperty("培训人员-相关附件-id")
    @Schema(description = "培训人员-相关附件(用于前端传参附件List)")
    private List<FileRespVO> trainPersonLinkList;
    private Set<Long> trainPersonLinkIds;

    @Schema(description = "培训时间-开始时间")
    @ExcelProperty("培训时间-开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date trainStartDate;

    @Schema(description = "培训时间-截止时间")
    @ExcelProperty("培训时间-截止时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date trainEndDate;

    @Schema(description = "培训地点")
    @ExcelProperty("培训地点")
    private String trainLocation;

    @Schema(description = "培训费用")
    @ExcelProperty("培训费用")
    private String trainCost;

    @Schema(description = "培训内容")
    @ExcelProperty("培训内容")
    private String trainContent;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String handler;

    @Schema(description = "申请部门")
    @ExcelProperty("申请部门")
    private String applicantDept;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime createTime;

    @Schema(description = "流程实例的编号", example = "1609")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "用户id", example = "7590")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "用户id", example = "24949")
    @ExcelProperty("用户id")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    @ExcelProperty("存储审批节点动态数据")
    private String formDatas;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate handlerDateTime;
}
