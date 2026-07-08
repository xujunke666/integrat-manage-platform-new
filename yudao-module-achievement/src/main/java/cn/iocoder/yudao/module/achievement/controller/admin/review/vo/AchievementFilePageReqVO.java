package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - 成果审查文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementFilePageReqVO extends PageParam {

    @Schema(description = "项目id", example = "18582")
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    @Schema(description = "最新文件名", example = "赵六")
    private String filename;

    @Schema(description = "成果类型")
    private String achievementType;

    @Schema(description = "成果级别")
    private String achievementLevel;

    @Schema(description = "用印申请状态列表, 参见数据字典achv_seal_status", example = "1,2")
    private List<Integer> sealStatusList;

}
