package cn.iocoder.yudao.module.achievement.controller.admin.seal.vo;

import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "成果技术管理 - 用印文件 Response VO")
@Data
public class SealFileRespVO {
    @Schema(description = "技术成果文件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14415")
    private Long id;

    @Schema(description = "技术成果文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    private String filename;

    @Schema(description = "技术成果下载地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "盖章件文件名")
    private String sealFilename;

    @Schema(description = "盖章件下载地址")
    private String sealUrl;

    @Schema(description = "成果分类")
    private String achievementCategory;

    @Schema(description = "成果类型")
    private String achievementType;

    @Schema(description = "成果级别")
    private String achievementLevel;
}
