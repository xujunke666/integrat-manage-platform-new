package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 成果审查文件新增/修改 Request VO")
@Data
public class AchievementFileSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14415")
    private Long id;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "文件名不能为空")
    private String filename;

    @Schema(description = "文件id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "文件id")
    private Long fileId;
}
