package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "项目管理 - 项目文件树新增/修改 Request VO")
@Data
public class AchievementMediaTreeSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4068")
    private Long id;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13820")
    private Long projectId;

    @Schema(description = "项目类型, 来自数据字典项目类别bpm_project_type", example = "13820")
    private String projectCategory;

    @Schema(description = "目录类型: 1-成果技术文件目录, 101-成果技术影像目录", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "目录类型不能为空")
    private Integer treeType;

    @Schema(description = "节点来源: 1-模板, 2-项目", example = "1")
    private Integer source;

    @Schema(description = "父节点", requiredMode = Schema.RequiredMode.REQUIRED, example = "24481")
    @NotNull(message = "父节点不能为空")
    private Long parentId;

    @Schema(description = "节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "节点名称不能为空")
    private String name;

    @Schema(description = "显示顺序")
    private Integer sort;

}
