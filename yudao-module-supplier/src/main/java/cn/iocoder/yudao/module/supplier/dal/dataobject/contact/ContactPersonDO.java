package cn.iocoder.yudao.module.supplier.dal.dataobject.contact;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "主要联系人表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_contact_person")
public class ContactPersonDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "contact_type")
    @Schema(description = "联系人类别")
    private String contactType;

    @TableField(value = "`name`")
    @Schema(description = "姓名")
    private String name;

    @TableField(value = "`position`")
    @Schema(description = "职务")
    private String position;

    @TableField(value = "office_phone")
    @Schema(description = "办公电话")
    private String officePhone;

    @TableField(value = "mobile")
    @Schema(description = "手机")
    private String mobile;

    @TableField(value = "email")
    @Schema(description = "电子邮件")
    private String email;

    @TableField(value = "fax")
    @Schema(description = "传真")
    private String fax;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;
}