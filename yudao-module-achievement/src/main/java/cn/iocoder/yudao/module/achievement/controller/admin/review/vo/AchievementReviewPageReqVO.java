package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 成果审查分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementReviewPageReqVO extends PageParam {
    @Schema(description = "项目名称", example = "李四")
    private String projectName;

    @Schema(description = "委托单位", example = "张三")
    private String clientName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    private Long projectDeptId;

    @Schema(description = "生产单位（部门）id", example = "28543")
    private Long productionDeptId;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "是否重大项目: 0-重大, 1-一般")
    private Integer isMajorProject;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "成果分类")
    private String achievementCategory;

    @Schema(description = "成果类型", example = "1")
    private String achievementType;

    @Schema(description = "成果级别")
    private String achievementLevel;

    @Schema(description = "审批状态，参见数据字典bpm_task_status, -1:待提交", example = "1")
    private Integer processStatus;

}
