package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 成果报告表
 */
@Schema(description = "成果报告表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_achievement_report")
public class AchievementReportDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联项目信息填报ID
     */
    @TableField(value = "project_information_fill_id")
    @Schema(description = "关联项目信息填报ID")
    private Long projectInformationFillId;

    /**
     * 年度
     */
    @TableField(value = "`year`")
    @Schema(description = "年度")
    private String year;

    /**
     * 季度
     */
    @TableField(value = "quarter")
    @Schema(description = "季度")
    private String quarter;

    /**
     * 成果报告类型
     */
    @TableField(value = "report_type")
    @Schema(description = "成果报告类型")
    private String reportType;

    /**
     * 成果名称
     */
    @TableField(value = "achievement_name")
    @Schema(description = "成果名称")
    private String achievementName;

    /**
     * 编制、审查情况
     */
    @TableField(value = "preparation_review_status")
    @Schema(description = "编制、审查情况")
    private String preparationReviewStatus;

    /**
     * 审查类型
     */
    @TableField(value = "review_type")
    @Schema(description = "审查类型")
    private String reviewType;

    /**
     * 审查单位
     */
    @TableField(value = "review_unit")
    @Schema(description = "审查单位")
    private String reviewUnit;

    /**
     * 外部审查单位
     */
    @TableField(value = "external_review_unit")
    @Schema(description = "外部审查单位")
    private String externalReviewUnit;

    /**
     * 审查负责人
     */
    @TableField(value = "review_leader")
    @Schema(description = "审查负责人")
    private String reviewLeader;
}
