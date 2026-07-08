package cn.iocoder.yudao.module.supplier.dal.dataobject.supplier;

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
import java.util.Date;

@Schema(description = "供应商基本信息表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_basic_info")
public class SupplierBasicInfoDO extends BaseDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "company_name")
    @Schema(description = "公司名称")
    private String companyName;

    @TableField(value = "previous_name")
    @Schema(description = "曾用名")
    private String previousName;

    @TableField(value = "company_nature")
    @Schema(description = "企业性质")
    private String companyNature;

    @TableField(value = "province")
    @Schema(description = "所属省市")
    private String province;

    @TableField(value = "unified_social_credit_code")
    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @TableField(value = "business_license_no")
    @Schema(description = "营业执照注册号")
    private String businessLicenseNo;

    @TableField(value = "taxpayer_id")
    @Schema(description = "纳税人识别码")
    private String taxpayerId;

    @TableField(value = "company_type")
    @Schema(description = "企业类型")
    private String companyType;

    @TableField(value = "registered_capital")
    @Schema(description = "注册资本(万元)")
    private String registeredCapital;

    @TableField(value = "paid_in_capital")
    @Schema(description = "实缴资本(万元)")
    private String paidInCapital;

    @TableField(value = "legal_representative")
    @Schema(description = "法定代表人")
    private String legalRepresentative;

    @TableField(value = "legal_representative_id")
    @Schema(description = "法定代表人身份证号码")
    private String legalRepresentativeId;

    @TableField(value = "establishment_date")
    @Schema(description = "成立日期")
    private Date establishmentDate;

    @TableField(value = "registration_status")
    @Schema(description = "登记状态")
    private String registrationStatus;

    @TableField(value = "business_term")
    @Schema(description = "营业期限")
    private String businessTerm;

    @TableField(value = "registered_address")
    @Schema(description = "住所（公司注册地址）")
    private String registeredAddress;

    @TableField(value = "registered_address_zip")
    @Schema(description = "注册地址邮编")
    private String registeredAddressZip;

    @TableField(value = "business_address")
    @Schema(description = "公司营业地址")
    private String businessAddress;

    @TableField(value = "business_address_zip")
    @Schema(description = "营业地址邮编")
    private String businessAddressZip;

    @TableField(value = "business_scope")
    @Schema(description = "经营范围")
    private String businessScope;

    @TableField(value = "bank_name")
    @Schema(description = "开户银行名称")
    private String bankName;

    @TableField(value = "bank_credit_rating")
    @Schema(description = "银行信用等级")
    private String bankCreditRating;

    @TableField(value = "bank_code")
    @Schema(description = "银行行号")
    private String bankCode;

    @TableField(value = "bank_account")
    @Schema(description = "银行帐号")
    private String bankAccount;

    @TableField(value = "business_scale")
    @Schema(description = "经营规模")
    private String businessScale;

    @TableField(value = "main_business")
    @Schema(description = "主营业务")
    private String mainBusiness;

    @TableField(value = "total_employees")
    @Schema(description = "员工总人数")
    private String totalEmployees;

    @TableField(value = "management_employees")
    @Schema(description = "其中管理人员")
    private String managementEmployees;

    @TableField(value = "technical_employees")
    @Schema(description = "其中技术人员")
    private String technicalEmployees;

    @TableField(value = "company_phone")
    @Schema(description = "公司电话")
    private String companyPhone;

    @TableField(value = "fax")
    @Schema(description = "传真")
    private String fax;

    @TableField(value = "website")
    @Schema(description = "公司网址")
    private String website;

    @TableField(value = "credit_enterprise_info")
    @Schema(description = "守信企业信息")
    private String creditEnterpriseInfo;

    @TableField(value = "company_profile")
    @Schema(description = "公司简介")
    private String companyProfile;

    @TableField(value = "business_category")
    @Schema(description = "经营类别")
    private String businessCategory;

    @TableField(value = "create_time")
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @TableField(value = "update_time")
    @Schema(description = "最后修改时间")
    private LocalDateTime updateTime;

    @TableField(value = "user_id")
    @Schema(description = "用户id")
    private Long userId;

    @TableField(value = "creator")
    @Schema(description = "用户姓名")
    private String creator;

    @TableField(value = "updater")
    @Schema(description = "修改人姓名")
    private String updater;

    @TableField(value = "dept_id")
    @Schema(description = "部门id")
    private Long deptId;

    @TableField(value = "deleted")
    @Schema(description = "是否删除（0：未删除，1：已删除）")
    private Boolean deleted;

    @TableField(value = "contract_number")
    @Schema(description = "合同编号")
    private String contractNumber;
}