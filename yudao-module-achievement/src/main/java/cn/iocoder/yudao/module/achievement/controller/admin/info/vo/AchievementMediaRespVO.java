package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.annotation.write.style.ColumnWidth;
import cn.idev.excel.annotation.write.style.ContentStyle;
import cn.idev.excel.annotation.write.style.HeadFontStyle;
import cn.idev.excel.enums.poi.HorizontalAlignmentEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.module.achievement.enums.CommonConstants.EXCEL_HEAD_FONT_SIZE;

@Schema(description = "项目管理 - 项目文件 Response VO")
@Data
@ExcelIgnoreUnannotated
@HeadFontStyle(fontHeightInPoints = EXCEL_HEAD_FONT_SIZE)
@ContentStyle(horizontalAlignment= HorizontalAlignmentEnum.CENTER)
@ColumnWidth(14)
public class AchievementMediaRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8738")
    private Long id;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("文件名")
    @ColumnWidth(30)
    private String filename;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8289")
    private Long projectId;

    @Schema(description = "目录类型: 1-成果技术文件目录, 101-成果技术影像目录", requiredMode = Schema.RequiredMode.REQUIRED, example = "8289")
    private Integer treeType;

    @Schema(description = "文件类型，1-过程文件", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer fileType;

    @Schema(description = "所属节点id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long treeId;

    @Schema(description = "视频/图片类型，视频类型参照achievement_video_type，图片类型参数achievement_picture_type")
    private Integer imageType;

    @Schema(description = "所属节点")
    @ExcelProperty("所属节点")
    private String nodeName;

    @Schema(description = "归档范围")
    private String archiveScopeName;

    @Schema(description = "下载地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String url;

    @Schema(description = "缩略图地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String thumbnail;

    @Schema(description = "保管类型，参考achievement_storage_type", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "保管类型", converter = DictConvert.class)
    @DictFormat("achievement_storage_type")
    private Integer storageType;

    @Schema(description = "保管期限", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("保管期限")
    private Integer storageYear;

    @Schema(description = "归档单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("归档单位")
    @ColumnWidth(20)
    private String archiveUnit;

    @Schema(description = "负责人")
    @ExcelProperty("负责人")
    private String personCharge;

    @Schema(description = "上传人")
    private String creator;

    @Schema(description = "上传时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("上传时间")
    @ColumnWidth(18)
    private LocalDateTime createTime;

    @Schema(description = "更新人")
    private String updater;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

}
