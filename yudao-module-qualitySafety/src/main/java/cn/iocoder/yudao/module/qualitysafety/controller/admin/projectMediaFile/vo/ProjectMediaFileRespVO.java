package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 项目影像资料 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectMediaFileRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9190")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "所属项目ID", example = "2664")
    @ExcelProperty("所属项目ID")
    private Long projectId;

    @Schema(description = "所属目录ID", example = "24353")
    @ExcelProperty("所属目录ID")
    private Long directoryId;
    @ExcelProperty("目录名称")
    private String directoryName;

    @Schema(description = "媒体类型（0-图片，1-视频）", example = "2")
    @ExcelProperty("媒体类型（0-图片，1-视频）")
    private Integer mediaType;

    @Schema(description = "文件名称", example = "李四")
    @ExcelProperty("文件名称")
    private String fileName;

    @Schema(description = "文件URL")
    @ExcelProperty("文件URL")
    private String filePath;

    @Schema(description = "文件类型", example = "2")
    @ExcelProperty("文件类型")
    private String fileType;

    @Schema(description = "上传时间")
    @ExcelProperty("上传时间")
    private String uploadTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "多文件上传")
    private List<FileRespVO> filePathList;

    @Schema(description = "文件URL")
    private String fileUrl;
}
