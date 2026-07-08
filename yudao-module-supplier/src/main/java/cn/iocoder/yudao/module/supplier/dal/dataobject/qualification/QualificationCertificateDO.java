package cn.iocoder.yudao.module.supplier.dal.dataobject.qualification;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Schema(description = "资质证书表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_qualification_certificate")
public class QualificationCertificateDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "material_category")
    @Schema(description = "资料类别")
    private String materialCategory;

    @TableField(value = "is_provided")
    @Schema(description = "是否提供")
    private String isProvided;

    @TableField(value = "file_name")
    @Schema(description = "文件名称")
    private String fileName;

    @TableField(value = "start_date")
    @Schema(description = "期限开始日期")
    private String startDate;

    @TableField(value = "end_date")
    @Schema(description = "期限结束日期")
    private String endDate;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;

    @TableField(value = "attachment_name")
    @Schema(description = "附件上传文件名")
    private String attachmentName;

    @TableField(value = "created_at")
    @Schema(description = "")
    private Date createdAt;

    @TableField(value = "updated_at")
    @Schema(description = "")
    private Date updatedAt;
}