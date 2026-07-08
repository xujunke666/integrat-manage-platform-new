package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 供应商信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierInfoPageReqVO extends PageParam {

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "法定代表人")
    private String legalRepresentative;

    @Schema(description = "企业性质")
    private String companyNature;

    @Schema(description = "所属省市")
    private String province;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "部门id")
    private Long deptId;

}