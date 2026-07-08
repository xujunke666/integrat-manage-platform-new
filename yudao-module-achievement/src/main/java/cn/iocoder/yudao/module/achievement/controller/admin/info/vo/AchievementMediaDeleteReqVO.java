package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "技术成果审查 - 影像文件批量删除 Request VO")
@Data
public class AchievementMediaDeleteReqVO {
    @Schema(description = "项目id", example = "8289")
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    @Schema(description = "文件id列表")
    @NotEmpty(message = "文件id不能为空")
    private List<Long> fileIds;
}
