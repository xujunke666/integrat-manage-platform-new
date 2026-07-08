package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier;

import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.contact.ContactPersonSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.material.MaterialInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.performance.PerformanceInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.qualification.QualificationCertificateSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.service.ServiceProvidedSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.shareholder.ShareholderInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supervisor.SupervisorInfoSaveReqVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 供应商信息保存 Request VO")
@Data
public class SupplierInfoSaveReqVO {

    @Schema(description = "供应商ID", example = "1")
    private Long id;

    @Schema(description = "公司名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String companyName;

    @Schema(description = "曾用名")
    private String previousName;

    @Schema(description = "企业性质")
    private String companyNature;

    @Schema(description = "所属省市")
    private String province;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "营业执照注册号")
    private String businessLicenseNo;

    @Schema(description = "纳税人识别码")
    private String taxpayerId;

    @Schema(description = "企业类型")
    private String companyType;

    @Schema(description = "注册资本(万元)")
    private String registeredCapital;

    @Schema(description = "实缴资本(万元)")
    private String paidInCapital;

    @Schema(description = "法定代表人")
    private String legalRepresentative;

    @Schema(description = "法定代表人身份证号码")
    private String legalRepresentativeId;

    @Schema(description = "成立日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date establishmentDate;

    @Schema(description = "登记状态")
    private String registrationStatus;

    @Schema(description = "营业期限")
    private String businessTerm;

    @Schema(description = "住所（公司注册地址）")
    private String registeredAddress;

    @Schema(description = "注册地址邮编")
    private String registeredAddressZip;

    @Schema(description = "公司营业地址")
    private String businessAddress;

    @Schema(description = "营业地址邮编")
    private String businessAddressZip;

    @Schema(description = "经营范围")
    private String businessScope;

    @Schema(description = "开户银行名称")
    private String bankName;

    @Schema(description = "银行信用等级")
    private String bankCreditRating;

    @Schema(description = "银行行号")
    private String bankCode;

    @Schema(description = "银行帐号")
    private String bankAccount;

    @Schema(description = "经营规模")
    private String businessScale;

    @Schema(description = "主营业务")
    private String mainBusiness;

    @Schema(description = "员工总人数")
    private String totalEmployees;

    @Schema(description = "其中管理人员")
    private String managementEmployees;

    @Schema(description = "其中技术人员")
    private String technicalEmployees;

    @Schema(description = "公司电话")
    private String companyPhone;

    @Schema(description = "传真")
    private String fax;

    @Schema(description = "公司网址")
    private String website;

    @Schema(description = "守信企业信息")
    private String creditEnterpriseInfo;

    @Schema(description = "公司简介")
    private String companyProfile;

    @Schema(description = "经营类别")
    private String businessCategory;

    @Schema(description = "股东信息")
    private List<ShareholderInfoSaveReqVO> shareholderInfoList;

    @Schema(description = "监事信息")
    private List<SupervisorInfoSaveReqVO> supervisorInfoList;

    @Schema(description = "主要联系人信息")
    private List<ContactPersonSaveReqVO> contactPersonList;

    @Schema(description = "资料信息")
    private List<MaterialInfoSaveReqVO> materialInfoList;

    @Schema(description = "所提供服务信息")
    private List<ServiceProvidedSaveReqVO> serviceProvidedList;

    @Schema(description = "业绩信息")
    private List<PerformanceInfoSaveReqVO> performanceInfoList;

    @Schema(description = "资质证书")
    private List<QualificationCertificateSaveReqVO> qualificationCertificateList;

    @Schema(description = "合同编号")
    private List<String> contractNumber;

}