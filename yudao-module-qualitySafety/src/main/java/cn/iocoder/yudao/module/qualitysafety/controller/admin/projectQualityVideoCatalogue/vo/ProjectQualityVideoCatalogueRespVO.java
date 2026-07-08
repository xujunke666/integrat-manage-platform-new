package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo;


import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 项目关联文件影像目录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectQualityVideoCatalogueRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11555")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "父菜单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11648")
    @ExcelProperty("父菜单ID")
    private Long parentId;

    @Schema(description = "项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9353")
    @ExcelProperty("项目ID")
    private Long projectId;

    @Schema(description = "目录类型，1：文件  2：影像", example = "2")
    @ExcelProperty("目录类型，1：文件  2：影像")
    private String dictType;

    @Schema(description = "名称", example = "张三")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "显示顺序")
    @ExcelProperty("显示顺序")
    private Integer sort;

    @Schema(description = "同步目录状态", example = "2")
    @ExcelProperty("同步目录状态")
    private String deleteStatus;
}
