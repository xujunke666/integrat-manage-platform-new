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
 * 项目技术体系文件表
 */
@Schema(description = "项目技术体系文件表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_project_tech_system_file")
public class ProjectTechSystemFileDO {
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
     * 年度（如果适用）
     */
    @TableField(value = "`year`")
    @Schema(description = "年度（如果适用）")
    private String year;

    /**
     * 季度（如果适用）
     */
    @TableField(value = "quarter")
    @Schema(description = "季度（如果适用）")
    private String quarter;

    /**
     * 文件名称
     */
    @TableField(value = "file_ids")
    @Schema(description = "文件名称")
    private String fileIds;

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
     * 内部审查单位
     */
    @TableField(value = "internal_review_unit")
    @Schema(description = "内部审查单位")
    private String internalReviewUnit;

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
