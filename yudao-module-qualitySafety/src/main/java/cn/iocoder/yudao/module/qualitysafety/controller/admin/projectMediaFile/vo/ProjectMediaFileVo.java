package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 影像资料 Request/Response VO")
@Data
public class ProjectMediaFileVo extends PageParam {

    @Schema(description = "主键ID", example = "1")
    private Long id;

    @Schema(description = "所属项目ID")
    private Long projectId;

    @Schema(description = "所属目录ID")
    private Long directoryId;

    @Schema(description = "媒体类型（0-图片，1-视频）")
    private Integer mediaType;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件名称")
    private String fileUrl;

    @Schema(description = "文件URL")
    private String filePath;

    @Schema(description = "多文件上传")
    private List filePathList;

    @Schema(description = "文件类型")
    private String fileType;

    @Schema(description = "上传时间")
    private String uploadTime;

}
