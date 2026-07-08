package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "成果技术审查 - 成果修订文件新增/修改 Request VO")
@Data
public class AchievementRevisedFileBatchSaveReqVO {
    @Schema(description = "成果审查id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2763")
    @NotNull(message = "成果审查id不能为空")
    private Long achievementId;

    @Schema(description = "成果文件修改稿列表")
    @Valid
    private List<AchievementRevisedFileSaveReqVO> revisedFiles;
}
