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
 * 项目进展情况表
 */
@Schema(description = "项目进展情况表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_project_progress_info")
public class ProjectProgressInfoDO {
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
    @TableField(value = "year")
    @Schema(description = "年度")
    private String year;

    /**
     * 季度(1-4)
     */
    @TableField(value = "quarter")
    @Schema(description = "季度(1-4)")
    private String quarter;

    /**
     * 项目建设情况（截止本季度）
     */
    @TableField(value = "construction_situation")
    @Schema(description = "项目建设情况（截止本季度）")
    private String constructionSituation;

    /**
     * 本季度完成形象进度(%)
     */
    @TableField(value = "quarter_progress_rate")
    @Schema(description = "本季度完成形象进度(%)")
    private String quarterProgressRate;

    /**
     * 工程总形象进度(%)
     */
    @TableField(value = "total_progress_rate")
    @Schema(description = "工程总形象进度(%)")
    private String totalProgressRate;

    /**
     * 是否滞后合同约定进度(0:否,1:是)
     */
    @TableField(value = "is_behind_schedule")
    @Schema(description = "是否滞后合同约定进度(0:否,1:是)")
    private String isBehindSchedule;

    /**
     * 完工时间
     */
    @TableField(value = "completion_date")
    @Schema(description = "完工时间")
    private String completionDate;

    /**
     * 竣工时间
     */
    @TableField(value = "completion_acceptance_date")
    @Schema(description = "竣工时间")
    private String completionAcceptanceDate;
}
