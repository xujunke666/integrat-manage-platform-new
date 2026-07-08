package cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 人员培训计划审批新增/修改 Request VO")
@Data
public class TrainPlanSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21387")
    private Long id;

    @Schema(description = "流程编号", example = "11809")
    private String bpmId;

    @Schema(description = "培训名称", example = "赵六")
    private String trainName;

    @Schema(description = "培训人员-选项内容")
    private String trainPersonContent;

    @Schema(description = "培训人员-填写内容")
    private String trainPersonWriteContent;

    @Schema(description = "培训人员-相关附件(用于前端传参附件List)")
    private List<FileRespVO> trainPersonLinkList;
    private Set<Long> trainPersonLinkIds;

    @Schema(description = "培训时间-开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date trainStartDate;

    @Schema(description = "培训时间-截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date trainEndDate;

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

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate handlerDateTime;

    /**
     * 相关附件附件ID集合（从文件列表提取）
     */
    public Set<Long> getTrainPersonLinkIds() {
        return extractIds(trainPersonLinkList);
    }

    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

}
