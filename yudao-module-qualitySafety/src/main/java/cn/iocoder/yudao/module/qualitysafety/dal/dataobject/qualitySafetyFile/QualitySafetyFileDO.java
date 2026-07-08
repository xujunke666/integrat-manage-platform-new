package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 质量安全文件表
 */
@Schema(description = "质量安全文件表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_file")
public class QualitySafetyFileDO extends BaseDO {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Long id;

    /**
     * 文件名称
     */
    @TableField(value = "file_name")
    @Schema(description = "文件名称")
    private String fileName;

    /**
     * 文件URL
     */
    @TableField(value = "file_path")
    @Schema(description = "文件URL")
    private String filePath;

    /**
     * 所属目录ID
     */
    @TableField(value = "directory_id")
    @Schema(description = "所属目录ID")
    private Long directoryId;

    /**
     * 保管期限至
     */
    @TableField(value = "retention_period_end")
    @Schema(description = "保管期限至")
    private String retentionPeriodEnd;

    /**
     * 归档单位
     */
    @TableField(value = "filing_unit")
    @Schema(description = "归档单位")
    private String filingUnit;

    /**
     * 负责人
     */
    @TableField(value = "person_in_charge")
    @Schema(description = "负责人")
    private String personInCharge;

    /**
     * 上传时间
     */
    @TableField(value = "upload_time")
    @Schema(description = "上传时间")
    private String uploadTime;

    /**
     * 有无文件
     */
    @TableField(value = "has_file")
    @Schema(description = "有无文件")
    private String hasFile;

    /**
     * 状态
     */
    @TableField(value = "status")
    @Schema(description = "状态")
    private String status;

    /**
     * 所属项目ID，关联projects.id
     */
    @TableField(value = "project_id")
    @Schema(description = "所属项目ID，关联projects.id")
    private Integer projectId;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    /**
     * 状态（0-正常，1-删除）
     */
    @TableField(value = "`deleted`")
    @Schema(description = "状态（0-正常，1-删除）")
    private Boolean deleted;

    /**
     * 流程实例的编号
     */
    @TableField(value = "process_instance_id")
    private String processInstanceId;

    /**
     * 是否需要申请用印 0-否 1-是
     */
    @TableField(value = "need_seal")
    @Schema(description = "是否需要申请用印 0-否 1-是")
    private String needSeal;
}
