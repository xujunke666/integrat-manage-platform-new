package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 成果审查文件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AchievementFileRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14415")
    private Long id;

    @Schema(description = "成果审查id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15096")
    @ExcelProperty("成果审查id")
    private Long achievementId;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18582")
    @ExcelProperty("项目id")
    private Long projectId;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("文件名")
    private String filename;

    @Schema(description = "最新下载地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @ExcelProperty("最新下载地址")
    private String url;

    @Schema(description = "初始文件名，有修订版本时有值；否则，为空")
    @ExcelProperty("初始文件名")
    private String initFilename;

    @Schema(description = "初始下载地址，有修订版本时有值；否则，为空")
    @ExcelProperty("初始下载地址")
    private String initUrl;

    @Schema(description = "审批状态", example = "待审批")
    @ExcelProperty("审批状态，参见数据字典bpm_task_status, -1:待提交")
    private Integer processStatus;

    @Schema(description = "用印申请id", example = "5304")
    @ExcelProperty("用印申请id")
    private Long sealId;

    @Schema(description = "用印状态", example = "待用印")
    @ExcelProperty("用印状态")
    private Integer sealedStatus;

    @Schema(description = "用印下载地址")
    @ExcelProperty("用印下载地址")
    private String sealedUrl;

    @Schema(description = "创建者")
    @ExcelProperty("创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "成果分类")
    private String achievementCategory;

    @Schema(description = "成果类型")
    private String achievementType;

    @Schema(description = "成果级别")
    private String achievementLevel;

    @Schema(description = "成果审查通过时间")
    private LocalDateTime approveEndTime;

    @Schema(description = "成果审查流程实例id")
    private String approveInstanceId;

    @Schema(description = "用印申请流程实例id")
    private String sealInstanceId;

    @Schema(description = "初始文件id")
    private Long initFileId;

    @Schema(description = "最新文件id")
    private Long fileId;

    @Schema(description = "盖章件id")
    private Long sealedFileId;
}
