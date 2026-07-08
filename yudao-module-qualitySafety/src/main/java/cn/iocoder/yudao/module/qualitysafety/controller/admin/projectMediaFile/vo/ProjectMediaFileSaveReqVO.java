package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 项目影像资料新增/修改 Request VO")
@Data
public class ProjectMediaFileSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9190")
    private Long id;

    @Schema(description = "所属项目ID", example = "2664")
    private Long projectId;

    @Schema(description = "所属目录ID", example = "24353")
    private Long directoryId;

    @Schema(description = "媒体类型（0-图片，1-视频）", example = "2")
    private Integer mediaType;

    @Schema(description = "文件名称", example = "李四")
    private String fileName;

    @Schema(description = "文件URL")
    private String filePath;

    @Schema(description = "文件类型", example = "2")
    private String fileType;

    @Schema(description = "上传时间")
    private String uploadTime;

    @Schema(description = "多文件上传")
    private List<FileRespVO> filePathList;
    private Set<Long> filePathIdsList;

}
