package cn.iocoder.yudao.module.person.controller.admin.approval.vo;

import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 聘用报批
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "16457")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "申请单位")
    @ExcelProperty("申请单位")
    private String applicantUnit;

    @Schema(description = "招聘岗位说明", example = "你猜")
    @ExcelProperty("招聘岗位说明")
    private String jobDescription;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String operator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "审批状态", example = "1")
    @ExcelProperty("审批状态")
    private String processStatus;

    /**
     * 流程编号
     */
    @Schema(description = "流程编号")
    private String bpmId;

    /**
     * 招聘计划
     */
    @Schema(description = "招聘计划")
    private String hirePlan;

    /**
     * 招聘类型
     */
    @Schema(description = "招聘类型")
    private String hireType;


    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    /**
     * 性别
     */
    @Schema(description = "性别")
    private String gender;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    /**
     * 身份证号码
     */
    @Schema(description = "身份证号码")
    private String idNumber;

    /**
     * 毕业学校
     */
    @Schema(description = "毕业学校")
    private String graduationSchool;

    /**
     * 毕业时间
     */
    @Schema(description = "毕业时间")
    private String graduationTime;

    /**
     * 学历
     */
    @Schema(description = "学历")
    private String educationBackground;

    /**
     * 专业
     */
    @Schema(description = "专业")
    private String major;

    /**
     * 专业技术职称
     */
    @Schema(description = "专业技术职称")
    private String professionalTitle;

    /**
     * 个人工作简历 文件ID，关联infra_file.id
     */
    @Schema(description = "个人工作简历 文件ID，关联infra_file.id")
    private List<FileRespVO> resumeAttachmentList;
    private Set<Long> resumeAttachmentIds;

    /**
     * 员工履历表 文件ID，关联infra_file.id
     */
    @Schema(description = "员工履历表 文件ID，关联infra_file.id")
    private List<FileRespVO> employeeResumeList;
    private Set<Long> employeeResumeIds;

    /**
     * 身份证 文件ID，关联infra_file.id
     */
    @Schema(description = "身份证 文件ID，关联infra_file.id")
    private List<FileRespVO> idCardAttachmentList;
    private Set<Long> idCardAttachmentIds;

    /**
     * 毕业证 文件ID，关联infra_file.id
     */
    @Schema(description = "毕业证 文件ID，关联infra_file.id")
    private List<FileRespVO> graduationCertificateAttachmentList;
    private Set<Long> graduationCertificateAttachmentIds;

    /**
     * 学位证 文件ID，关联infra_file.id
     */
    @Schema(description = "学位证 文件ID，关联infra_file.id")
    private List<FileRespVO> degreeCertificateAttachmentList;
    private Set<Long> degreeCertificateAttachmentIds;

    /**
     * 职称证 文件ID，关联infra_file.id
     */
    @Schema(description = "职称证 文件ID，关联infra_file.id")
    private List<FileRespVO> titleCertificateAttachmentList;
    private Set<Long> titleCertificateAttachmentIds;

    /**
     * 执业资格证 文件ID，关联infra_file.id
     */
    @Schema(description = "执业资格证 文件ID，关联infra_file.id")
    private List<FileRespVO> professionalQualificationAttachmentList;
    private Set<Long> professionalQualificationAttachmentIds;

    /**
     * 登记照（附件）文件ID，关联infra_file.id
     */
    @Schema(description = "登记照（附件）文件ID，关联infra_file.id")
    private List<FileRespVO> photoAttachmentList;
    private Set<Long> photoAttachmentIds;

    /**
     * 中国建设银行卡号
     */
    @Schema(description = "中国建设银行卡号")
    private String ccbCardNumber;

    /**
     * 中国建设银行 文件ID，关联infra_file.id
     */
    @Schema(description = "中国建设银行 文件ID，关联infra_file.id")
    private List<FileRespVO> ccbCardAttachmentList;
    private Set<Long> ccbCardAttachmentIds;

    /**
     * 其他 文件ID，关联infra_file.id
     */
    @Schema(description = "其他 文件ID，关联infra_file.id")
    private List<FileRespVO> otherAttachmentList;
    private Set<Long> otherAttachmentIds;

    /**
     * 体检是否合格
     */
    @Schema(description = "体检是否合格")
    private String physicalExaminationQualified;

    /**
     * 体检报告 文件ID，关联infra_file.id
     */
    @Schema(description = "体检报告 文件ID，关联infra_file.id")
    private List<FileRespVO> checkupAttachmentList;
    private Set<Long> checkupAttachmentIds;


    /**
     * 项目（站、室负责人）
     */
    @Schema(description = "项目（站、室负责人）")
    private String projectLeader;

    /**
     * 综合部复核证件
     */
    @Schema(description = "综合部复核证件")
    private String comprehensiveDepartmentReview;

    /**
     * 复核人
     */
    @Schema(description = "复核人")
    private String reviewer;

    /**
     * 调用类型
     */
    @Schema(description = "调用类型")
    private String dispatchType;

    /**
     * 具体任务描述
     */
    @Schema(description = "具体任务描述")
    private String taskDescription;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private Date startTime;

    /**
     * 截止时间
     */
    @Schema(description = "截止时间")
    private Date endTime;

    /**
     * 期限
     */
    @Schema(description = "期限")
    private String duration;

    /**
     * 岗位等级
     */
    @Schema(description = "岗位等级")
    private String postLevel;

    /**
     * 岗位工资
     */
    @Schema(description = "岗位工资")
    private String postSalary;


    /**
     * 最后修改时间
     */
    @Schema(description = "最后修改时间")
    private Date updateTime;

    /**
     * 流程实例的编号
     */
    @Schema(description = "流程实例的编号")
    private String processInstanceId;


    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long deptId;

    /**
     * 是否删除（0：未删除，1：已删除）
     */
    @Schema(description = "是否删除（0：未删除，1：已删除）")
    private Byte deleted;

    /**
     * 为了实现审批动态效果，意思就是业务表和审批表单分开展示，审批节点不确定所以要做成动态数据存储
     * 用于审批流程图动态增加节点时，存储动态字段
     */
    @Schema(description = "存储审批节点动态数据")
    private List<FormData> formDatas;

    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;

    /**
     * 创建人姓名
     */
    @Schema(description = "创建人姓名")
    private String creator;

    /**
     * 修改人姓名
     */
    @Schema(description = "修改人姓名")
    private String updater;


    // ========== 附件ID提取方法 ==========

    /**
     * 个人工作简历附件ID集合（从文件列表提取）
     */
    public Set<Long> getResumeAttachmentIds() {
        return extractIds(resumeAttachmentList);
    }

    /**
     * 员工履历表附件ID集合（从文件列表提取）
     */
    public Set<Long> getEmployeeResumeIds() {
        return extractIds(employeeResumeList);
    }

    /**
     * 身份证附件ID集合（从文件列表提取）
     */
    public Set<Long> getIdCardAttachmentIds() {
        return extractIds(idCardAttachmentList);
    }

    /**
     * 毕业证附件ID集合（从文件列表提取）
     */
    public Set<Long> getGraduationCertificateAttachmentIds() {
        return extractIds(graduationCertificateAttachmentList);
    }

    /**
     * 学位证附件ID集合（从文件列表提取）
     */
    public Set<Long> getDegreeCertificateAttachmentIds() {
        return extractIds(degreeCertificateAttachmentList);
    }

    /**
     * 职称证附件ID集合（从文件列表提取）
     */
    public Set<Long> getTitleCertificateAttachmentIds() {
        return extractIds(titleCertificateAttachmentList);
    }

    /**
     * 执业资格证附件ID集合（从文件列表提取）
     */
    public Set<Long> getProfessionalQualificationAttachmentIds() {
        return extractIds(professionalQualificationAttachmentList);
    }

    /**
     * 登记照附件ID集合（从文件列表提取）
     */
    public Set<Long> getPhotoAttachmentIds() {
        return extractIds(photoAttachmentList);
    }

    /**
     * 中国建设银行附件ID集合（从文件列表提取）
     */
    public Set<Long> getCcbCardAttachmentIds() {
        return extractIds(ccbCardAttachmentList);
    }

    /**
     * 其他附件ID集合（从文件列表提取）
     */
    public Set<Long> getOtherAttachmentIds() {
        return extractIds(otherAttachmentList);
    }

    /**
     * 体检报告附件ID集合（从文件列表提取）
     */
    public Set<Long> getCheckupAttachmentIds() {
        return extractIds(checkupAttachmentList);
    }

    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
