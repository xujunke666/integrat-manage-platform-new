package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "成果技术审查 - 单个成果修订文件新增/修改 Request VO")
@Data
public class AchievementRevisedFileSaveReqVO {
    @Schema(description = "技术成果文件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2763")
    @NotNull(message = "技术成果文件id不能为空")
    private Long fileId;

    @Schema(description = "修订文件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2763")
    @NotNull(message = "修订文件id不能为空")
    private Long reviseFileId;

    @Schema(description = "修订文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "修订文件名不能为空")
    private String filename;
}
