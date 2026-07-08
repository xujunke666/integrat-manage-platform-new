package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.Collection;

@Schema(description = "项目管理 - 项目文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementMediaPageReqVO extends PageParam {

    @Schema(description = "项目id", example = "8289")
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    @Schema(description = "目录类型，1-成果技术文件, 101-成果技术影像资料", requiredMode = Schema.RequiredMode.REQUIRED, example = "1", hidden = true)
    private Integer treeType;

    @Schema(description = "文件分类，1-过程文件，2-视频，3-图片，默认1", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer fileType;

    @Schema(description = "文件目录id", example = "1")
    private Long treeId;

    @Schema(description = "视频/图片类型，视频类型参照achievement_video_type，图片类型参数achievement_picture_type", hidden = true)
    private Integer imageType;

    @Schema(description = "文件目录id及其下所有子节点id", hidden = true)
    private Collection<Long> treeIds;

    @Schema(description = "文件名", example = "李四")
    private String filename;

}
