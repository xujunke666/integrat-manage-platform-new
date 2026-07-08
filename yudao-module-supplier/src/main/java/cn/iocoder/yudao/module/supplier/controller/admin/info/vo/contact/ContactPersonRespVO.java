package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.contact;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 主要联系人信息 Response VO")
@Data
public class ContactPersonRespVO {

    @Schema(description = "")
    private Long id;

    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @Schema(description = "联系人类别")
    private String contactType;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "职务")
    private String position;

    @Schema(description = "办公电话")
    private String officePhone;

    @Schema(description = "手机")
    private String mobile;

    @Schema(description = "电子邮件")
    private String email;

    @Schema(description = "传真")
    private String fax;

    @Schema(description = "备注")
    private String remarks;
}