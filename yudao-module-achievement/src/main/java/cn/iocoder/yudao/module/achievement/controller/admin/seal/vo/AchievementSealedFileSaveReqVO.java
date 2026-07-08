package cn.iocoder.yudao.module.achievement.controller.admin.seal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "成果技术管理 - 用印申请盖章件保存 Request VO")
@Data
public class AchievementSealedFileSaveReqVO {

    @Schema(description = "用印申请id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31317")
    private Long id;

    @Schema(description = "盖章件列表")
    @NotEmpty(message = "盖章件不能为空")
    @Valid
    private List<SealedFileVO> sealedFiles;
}
