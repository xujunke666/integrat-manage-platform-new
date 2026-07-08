package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 成果修订文件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AchievementRevisedFileRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "22463")
    private Long id;

    @Schema(description = "修订任务id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Long reviseId;

    @Schema(description = "技术成果文件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2763")
    private Long fileId;

    @Schema(description = "修订文件id")
    private Long reviseFileId;

    @Schema(description = "修订文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    private String filename;

    @Schema(description = "修订文件下载地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
