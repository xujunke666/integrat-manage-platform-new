package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "项目管理 - 项目文件树列表 Request VO")
@Data
public class AchievementMediaTreeListReqVO {
    @Schema(description = "项目id", example = "13820")
    private Long projectId;

    @Schema(description = "父节点", example = "24481")
    private Long parentId;

    @Schema(description = "目录类型: 1-成果技术文件目录, 101-成果技术影像目录", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "目录类型不能为空")
    private Integer treeType;

    @Schema(description = "项目类型", example = "13820")
    private String projectCategory;

    @Schema(description = "节点来源: 1-模板, 2-项目", example = "1")
    private Integer source;

    @Schema(description = "节点名称")
    private String name;
}
