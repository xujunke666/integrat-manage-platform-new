package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 成果修订文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementRevisedFilePageReqVO extends PageParam {

    @Schema(description = "成果审查id", example = "12102")
    private Long achievementId;

    @Schema(description = "项目id", example = "27427")
    private Long projectId;

    @Schema(description = "文件id", example = "2763")
    private Long fileId;

}
