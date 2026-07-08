package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "成果技术审查 - 成果文件修订 VO")
@Data
public class AchievementFileReviseVO {
    @Schema(description = "文件修改id")
    private Long id;

    @Schema(description = "技术成果审查id")
    private Long achievementId;

    @Schema(description = "退回节点名称")
    private String returnNodeName;

    @Schema(description = "填表人")
    private String updater;

    @Schema(description = "填表日期")
    private LocalDateTime updateTime;

    @Schema(description = "成果文件修改稿列表")
    private List<AchievementRevisedFileRespVO> reviseFiles;
}
