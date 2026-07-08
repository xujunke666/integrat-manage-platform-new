package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 项目关联文件影像目录新增/修改 Request VO")
@Data
public class ProjectQualityVideoCatalogueSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11555")
    private Long id;

    @Schema(description = "父菜单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11648")
    private Long parentId;

    @Schema(description = "项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9353")
    @NotNull(message = "项目ID不能为空")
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
