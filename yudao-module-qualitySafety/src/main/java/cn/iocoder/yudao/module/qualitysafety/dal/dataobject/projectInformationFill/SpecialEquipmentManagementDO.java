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
 * 特种设备管理表
 */
@Schema(description = "特种设备管理表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_special_equipment_management")
public class SpecialEquipmentManagementDO {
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
     * 设备名称/种类
     */
    @TableField(value = "equipment_name_type")
    @Schema(description = "设备名称/种类")
    private String equipmentNameType;

    /**
     * 检验检测证书编号
     */
    @TableField(value = "inspection_certificate_number")
    @Schema(description = "检验检测证书编号")
    private String inspectionCertificateNumber;

    /**
     * 备案号
     */
    @TableField(value = "record_number")
    @Schema(description = "备案号")
    private String recordNumber;

    /**
     * 安装/拆除时间
     */
    @TableField(value = "installation_removal_time")
    @Schema(description = "安装/拆除时间")
    private String installationRemovalTime;

    /**
     * 安装/拆除手续办理情况
     */
    @TableField(value = "procedure_handling_status")
    @Schema(description = "安装/拆除手续办理情况")
    private String procedureHandlingStatus;

    /**
     * 安装/拆除单位
     */
    @TableField(value = "installation_removal_unit")
    @Schema(description = "安装/拆除单位")
    private String installationRemovalUnit;

    /**
     * 基础验收情况
     */
    @TableField(value = "foundation_acceptance_status")
    @Schema(description = "基础验收情况")
    private String foundationAcceptanceStatus;

    /**
     * 设备验收情况
     */
    @TableField(value = "equipment_acceptance_status")
    @Schema(description = "设备验收情况")
    private String equipmentAcceptanceStatus;

    /**
     * 维修保养情况
     */
    @TableField(value = "maintenance_status")
    @Schema(description = "维修保养情况")
    private String maintenanceStatus;

    /**
     * 使用状态
     */
    @TableField(value = "usage_status")
    @Schema(description = "使用状态")
    private String usageStatus;
}
