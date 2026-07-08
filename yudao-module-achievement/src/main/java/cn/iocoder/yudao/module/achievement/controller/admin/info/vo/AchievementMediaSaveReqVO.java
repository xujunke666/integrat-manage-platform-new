package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "项目管理 - 项目文件新增/修改 Request VO")
@Data
public class AchievementMediaSaveReqVO {

    @Schema(description = "主键", example = "8738")
    private Long id;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8289")
    @NotNull(message = "项目id不能为空")
    @Min(value = 1, message = "项目id必须大于0")
    private Long projectId;

    @Schema(description = "目录类型，1-成果技术文件, 101-成果技术影像资料", hidden = true)
    private Integer treeType;

    @Schema(description = "影视资料目录类型，101-成果技术影像资料", hidden = true)
    private Integer mediaTreeType;

    @Schema(description = "文件类型，1-过程文件，2-视频，3-图片，默认1", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer fileType;

    @Schema(description = "文件目录id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long treeId;

    @Schema(description = "视频/图片类型，视频类型参照achievement_video_type，图片类型参数achievement_picture_type", hidden = true)
    private Integer imageType;

    @Schema(description = "批量新增文件列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    private List<AchievementMediaAttachmentVO> files;

    @Schema(description = "批量新增图片列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    private List<AchievementMediaAttachmentVO> images;

    @Schema(description = "批量新增视频列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    private List<AchievementMediaAttachmentVO> videos;

    @Schema(description = "修改时文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String filename;

    @Schema(description = "保管类型，参考achievement_storage_type", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer storageType;

    @Schema(description = "保管期限", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer storageYear;

    @Schema(description = "归档单位", requiredMode = Schema.RequiredMode.REQUIRED)
    private String archiveUnit;

    @Schema(description = "负责人", requiredMode = Schema.RequiredMode.REQUIRED)
    private String personCharge;

}
