package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 项目关联文件影像目录分页 Request VO")
@Data
public class ProjectQualityVideoCataloguePageReqVO extends PageParam {

    @Schema(description = "父菜单ID", example = "11648")
    private Long parentId;

    @Schema(description = "项目ID", example = "9353")
    private Long projectId;

    @Schema(description = "目录类型，1：文件  2：影像", example = "2")
    private String dictType;

    @Schema(description = "名称", example = "张三")
    private String name;

    @Schema(description = "显示顺序")
    private Integer sort;

    @Schema(description = "同步目录状态", example = "2")
    private String deleteStatus;

}
