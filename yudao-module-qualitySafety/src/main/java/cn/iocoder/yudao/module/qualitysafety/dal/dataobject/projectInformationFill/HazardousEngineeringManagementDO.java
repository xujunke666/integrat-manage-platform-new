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
 * 危险性较大工程管理表
 */
@Schema(description = "危险性较大工程管理表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_hazardous_engineering_management")
public class HazardousEngineeringManagementDO {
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
     * 设计图纸（含设计变更）涉及的危险性较大工程名称
     */
    @TableField(value = "hazardous_engineering_name")
    @Schema(description = "设计图纸（含设计变更）涉及的危险性较大工程名称")
    private String hazardousEngineeringName;

    /**
     * 专项方案审查情况
     */
    @TableField(value = "special_scheme_review_status")
    @Schema(description = "专项方案审查情况")
    private String specialSchemeReviewStatus;

    /**
     * 是否属超过一定规模的危险性较大工程
     */
    @TableField(value = "is_large_scale_hazardous_engineering")
    @Schema(description = "是否属超过一定规模的危险性较大工程")
    private String isLargeScaleHazardousEngineering;

    /**
     * 危险性较大工程专家论证情况
     */
    @TableField(value = "expert_argumentation_status")
    @Schema(description = "危险性较大工程专家论证情况")
    private String expertArgumentationStatus;

    /**
     * 危险性较大工程实施情况
     */
    @TableField(value = "implementation_status")
    @Schema(description = "危险性较大工程实施情况")
    private String implementationStatus;
}
