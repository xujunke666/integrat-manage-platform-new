package cn.iocoder.yudao.module.achievement.controller.admin.seal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "成果技术管理 - 盖章件 VO")
@Data
public class SealedFileVO {
    @Schema(description = "技术成果id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14415")
    @NotNull(message = "技术成果id不能为空")
    private Long id;

    @Schema(description = "盖章件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24415")
    @NotNull(message = "盖章件id不能为空")
    private Long sealedFileId;
}
