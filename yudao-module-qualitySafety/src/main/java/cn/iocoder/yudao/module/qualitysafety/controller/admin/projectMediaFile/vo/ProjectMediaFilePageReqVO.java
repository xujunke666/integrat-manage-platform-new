package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 项目影像资料分页 Request VO")
@Data
public class ProjectMediaFilePageReqVO extends PageParam {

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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] uploadTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
