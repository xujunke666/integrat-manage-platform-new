package cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
import org.springframework.util.CollectionUtils;

@Schema(description = "管理后台 - 培训信息汇总新增/修改 Request VO")
@Data
public class TrainingInfoSaveReqVO {

    @Schema(description = "序号（主键）", requiredMode = Schema.RequiredMode.REQUIRED, example = "12228")
    private Long id;

    @Schema(description = "培训班名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "培训班名称不能为空")
    private String trainingName;

    @Schema(description = "培训内容")
    private String trainingContent;

    @Schema(description = "培训形式")
    private String trainingFormat;

    @Schema(description = "培训开始时间")
    private LocalDateTime startTime;

    @Schema(description = "培训结束时间")
    private LocalDateTime endTime;

    @Schema(description = "主办单位")
    private String sponsorUnit;

    @Schema(description = "承办单位")
    private String organizerUnit;

    @Schema(description = "培训学时")
    private BigDecimal trainingHours;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "学习附件(用于前端传参附件List)")
    private List<FileRespVO> studyAttachmentList;
    private Set<Long> studyAttachmentIds;

    /**
     * 学习附件 ID 集合(从文件列表提取)
     */
    public Set<Long> getStudyAttachmentIds() {
        return extractIds(studyAttachmentList);
    }

    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

}
