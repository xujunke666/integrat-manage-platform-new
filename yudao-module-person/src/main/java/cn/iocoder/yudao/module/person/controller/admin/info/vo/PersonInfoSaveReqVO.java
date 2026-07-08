package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 人员信息新增/修改 Request VO")
@Data
public class PersonInfoSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "12456")
    private Long id;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "姓名不能为空")
    private String name;

    @Schema(description = "性别：0-未知，1-男，2-女")
    private Integer sex;

    @Schema(description = "民族")
    private String ethnicity;

    @Schema(description = "籍贯")
    private String nativePlace;

    @Schema(description = "出生日期")
    private LocalDate birthDate;

    @Schema(description = "政治面貌", example = "2")
    private String politicalStatus;

    @Schema(description = "入党时间")
    private LocalDate joinPartyDate;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "手机号码不能为空")
    private String mobile;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "身份证文件，关联infra_file.id")
    private List<FileRespVO> idCardFileList;
    private Set<Long> idCardFileIds;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "归属部门ID", example = "32577")
    private Long deptId;

    @Schema(description = "职级")
    private String jobLevel;

    @Schema(description = "职务名称")
    private String jobTitle;

    @Schema(description = "岗位编号数组")
    private Set<Long> postIds;

    @Schema(description = "体检是否合格")
    private Boolean physicalExamResult;

    @Schema(description = "体检附件文件ID，关联infra_file.id")
    private List<FileRespVO> physicalCheckFileList;
    private Set<Long> physicalCheckFileIds;

    @Schema(description = "个人工作简历文件ID，关联infra_file.id")
    private List<FileRespVO> resumeFileList;
    private Set<Long> resumeFileIds;

    @Schema(description = "员工履历表文件ID，关联infra_file.id")
    private List<FileRespVO> employeeCvFileList;
    private Set<Long> employeeCvFileIds;

    @Schema(description = "基本信息其他资料文件ID，关联infra_file.id")
    private List<FileRespVO> baseOtherFileList;
    private Set<Long> baseOtherFileIds;

    @Schema(description = "签名图片ID，关联infra_file.id")
    private FileRespVO signFile;
    private Long signFileId;

    @Schema(description = "入职时间")
    private LocalDate joinCompanyDate;

    @Schema(description = "初始合同类型", example = "1")
    private String contractType;

    @Schema(description = "岗位等级")
    private String positionLevel;

    @Schema(description = "岗位工资")
    private BigDecimal positionSalary;

    @Schema(description = "银行卡号")
    private String bankCardNumber;

    @Schema(description = "开户行名称", example = "")
    private String bankName;

    @Schema(description = "工作信息其他资料文件ID，关联infra_file.id")
    private List<FileRespVO> jobOtherFileList;
    private Set<Long> jobOtherFileIds;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "学习经历")
    private List<PersonInfoEducationSaveReqVO> educationList;

    @Schema(description = "职业资格/注册相关证书")
    private List<PersonInfoCertificateSaveReqVO> certificateList;

    @Schema(description = "奖项")
    private List<PersonInfoAwardSaveReqVO> awardList;

    @Schema(description = "职称")
    private List<PersonInfoProfessionalTitleSaveReqVO> professionalTitleList;

    @Schema(description = "合同信息")
    private List<PersonInfoContractSaveReqVO> contractList;

    @Schema(description = "个人业绩")
    private List<PersonInfoPerformanceSaveReqVO> performanceList;


    @Schema(description = "论文信息")
    private List<PersonInfoPaperSaveReqVO> paperList;


    /**
     * 从身份证文件列表提取文件ID集合
     */
    public Set<Long> getIdCardFileIds() {
        if (CollectionUtils.isEmpty(idCardFileList)) {
            return Collections.emptySet();
        }
        return idCardFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    /**
     * 从体检附件文件列表提取文件ID集合
     */
    public Set<Long> getPhysicalCheckFileIds() {
        if (CollectionUtils.isEmpty(physicalCheckFileList)) {
            return Collections.emptySet();
        }
        return physicalCheckFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    /**
     * 从个人工作简历文件列表提取文件ID集合
     */
    public Set<Long> getResumeFileIds() {
        if (CollectionUtils.isEmpty(resumeFileList)) {
            return Collections.emptySet();
        }
        return resumeFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    /**
     * 从员工履历表文件列表提取文件ID集合
     */
    public Set<Long> getEmployeeCvFileIds() {
        if (CollectionUtils.isEmpty(employeeCvFileList)) {
            return Collections.emptySet();
        }
        return employeeCvFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    /**
     * 从基本信息其他资料文件列表提取文件ID集合
     */
    public Set<Long> getBaseOtherFileIds() {
        if (CollectionUtils.isEmpty(baseOtherFileList)) {
            return Collections.emptySet();
        }
        return baseOtherFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    public Long getSignFileId() {
        if (signFile == null){
            return null;
        }
        return signFile.getId();
    }

    /**
     * 从工作信息其他资料文件列表提取文件ID集合
     */
    public Set<Long> getJobOtherFileIds() {
        if (CollectionUtils.isEmpty(jobOtherFileList)) {
            return Collections.emptySet();
        }
        return jobOtherFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
