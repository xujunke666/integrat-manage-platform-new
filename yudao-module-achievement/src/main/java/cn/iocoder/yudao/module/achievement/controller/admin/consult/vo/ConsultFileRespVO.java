package cn.iocoder.yudao.module.achievement.controller.admin.consult.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "成果技术审查 - 技术咨询文件 Response VO")
@Data
public class ConsultFileRespVO {

    @Schema(description = "技术咨询文件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14415")
    private Long id;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("文件名")
    private String filename;

    @Schema(description = "下载地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "文件id")
    private Long fileId;
}
