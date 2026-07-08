package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 人员信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "12456")
    private Long id;

    @Schema(description = "归属部门")
    @ExcelProperty(value = "归属部门")
    private String deptName;

    @Schema(description = "职务名称")
    @ExcelProperty("职务名称")
    private String jobTitle;

    @Schema(description = "职级")
    @ExcelProperty(value = "职级")
    private String jobLevel;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("姓名")
    private String name;

    @Schema(description = "性别")
    @ExcelProperty(value = "性别", converter = DictConvert.class)
    @DictFormat("system_user_sex")
    private Integer sex;

    @Schema(description = "籍贯")
    @ExcelProperty("籍贯")
    private String nativePlace;

    @Schema(description = "民族")
    @ExcelProperty("民族")
    private String ethnicity;

    @Schema(description = "政治面貌", example = "2")
    @ExcelProperty(value = "政治面貌")
    private String politicalStatus;

    @Schema(description = "入党时间")
    @ExcelProperty("入党时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate joinPartyDate;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("手机号码")
    private String mobile;

    @Schema(description = "身份证号")
    @ExcelProperty("身份证号")
    private String idCard;

    @Schema(description = "出生日期")
    @ExcelProperty("出生日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    @Schema(description = "年龄")
    @ExcelProperty("年龄")
    private Integer age;

    @Schema(description = "入职时间")
    @ExcelProperty("入职时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate joinCompanyDate;

    @Schema(description = "初始合同类型", example = "1")
    private String contractType;



    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "归属部门ID", example = "32577")
    private Long deptId;

    @Schema(description = "岗位编号数组")
    private Set<Long> postIds;

    @Schema(description = "体检是否合格")
    private Boolean physicalExamResult;

    @Schema(description = "岗位等级")
    private String positionLevel;

    @Schema(description = "岗位工资")
    private BigDecimal positionSalary;

    @Schema(description = "银行卡号")
    private String bankCardNumber;

    @Schema(description = "开户行名称", example = "")
    private String bankName;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

    @Schema(description = "身份证文件，关联infra_file.id")
    private List<FileRespVO> idCardFileList;

    @Schema(description = "体检附件文件ID，关联infra_file.id")
    private List<FileRespVO> physicalCheckFileList;

    @Schema(description = "个人工作简历文件ID，关联infra_file.id")
    private List<FileRespVO> resumeFileList;

    @Schema(description = "员工履历表文件ID，关联infra_file.id")
    private List<FileRespVO> employeeCvFileList;

    @Schema(description = "基本信息其他资料文件ID，关联infra_file.id")
    private List<FileRespVO> baseOtherFileList;

    @Schema(description = "签名图片ID，关联infra_file.id")
    private FileRespVO signFile;

    @Schema(description = "工作信息其他资料文件ID，关联infra_file.id")
    private List<FileRespVO> jobOtherFileList;

    @Schema(description = "学习经历")
    private List<PersonInfoEducationRespVO> educationList;

    @Schema(description = "职业资格/注册相关证书")
    private List<PersonInfoCertificateRespVO> certificateList;

    @Schema(description = "奖项")
    private List<PersonInfoAwardRespVO> awardList;

    @Schema(description = "职称")
    private List<PersonInfoProfessionalTitleRespVO> professionalTitleList;

    @Schema(description = "合同信息")
    private List<PersonInfoContractRespVO> contractList;

    @Schema(description = "个人业绩")
    private List<PersonInfoPerformanceRespVO> performanceList;

    @Schema(description = "论文信息")
    private List<PersonInfoPaperRespVO> paperList;

    @Schema(description = "最高学历")
    private String educationLevel;

    @Schema(description = "合同到期时间")
    private LocalDate contractEndDate;

    @Schema(description = "奖项")
    private String awards;

    @Schema(description = "职称")
    private String titles;

    @Schema(description = "证书")
    private String certificates;

    private String status;
    // Getter 方法中计算年龄
    public Integer getAge() {
        if (birthDate == null) {
            return null;
        }
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

}
