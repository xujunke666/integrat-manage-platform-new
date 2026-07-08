package cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 质量安全目录模板列表 Request VO")
@Data
public class SafetyProjectVideoCatalogueTemplateListReqVO extends PageParam {

    @Schema(description = "父菜单ID", example = "0")
    private Long parentId;

    @Schema(description = "类型标识（仅一级菜单有意义）", example = "project_supervision")
    private String type;

    @Schema(description = "目录类型，1 文件 2 影像", example = "1")
    private String dictType;

    @Schema(description = "名称（模糊匹配）", example = "工程监理")
    private String name;

    @Schema(description = "显示顺序", example = "0")
    private Integer sort;

    @Schema(description = "同步目录状态", example = "1")
    private String deleteStatus;

}