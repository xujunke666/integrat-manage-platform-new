package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "技术成果审查 - 影像文件 VO")
@Data
public class AchievementMediaAttachmentVO {
    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "文件名不能为空")
    private String filename;

    @Schema(description = "文件id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "文件id不能为空")
    private Long fileId;

    @Schema(description = "缩略图id")
    private Long thumbnailId;
}
