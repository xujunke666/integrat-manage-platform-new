package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "项目关联文件影像目录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectQualityVideoCatalogueVo {
    @Schema(description = "ID")
    private Long id;

    @Schema(description = "父菜单ID")
    private Long parentId;

    @Schema(description = "项目ID")
    private Long projectId;

    @Schema(description = "目录类型，1：文件  2：影像")
    private String dictType;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "显示顺序")
    private Integer sort;
}
