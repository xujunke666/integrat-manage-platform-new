package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "项目管理 - 项目文件树 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AchievementMediaTreeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4068")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13820")
    @ExcelProperty("项目id")
    private Long projectId;

    @Schema(description = "项目类型", example = "13820")
    private String projectCategory;

    @Schema(description = "目录类型: 1-成果技术文件目录, 101-成果技术影像目录", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer treeType;

    @Schema(description = "节点来源: 1-模板, 2-项目", example = "1")
    private Integer source;

    @Schema(description = "父节点", requiredMode = Schema.RequiredMode.REQUIRED, example = "24481")
    @ExcelProperty("父节点")
    private Long parentId;

    @Schema(description = "节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("节点名称")
    private String name;

    @Schema(description = "级数")
    private Integer nodeLevel;

    @Schema(description = "显示顺序", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("显示顺序")
    private Integer sort;

    @Schema(description = "创建者")
    @ExcelProperty("创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updater;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "本节点下的文件数量")
    private Long fileCounts;

    @Schema(description = "本节点下的视频数量")
    private Long videoCounts;

    @Schema(description = "本节点下的图片数量")
    private Long pictureCounts;
}
