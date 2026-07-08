package cn.iocoder.yudao.module.person.dal.dataobject.approval;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 聘用报批 DO
 *
 * @author xu
 */
@TableName("person_approval")
@KeySequence("person_approval_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 流程编号
     */
    private String bpmId;
    /**
     * 招聘类型
     */
    private String hireType;
    /**
     * 招聘计划
     */
    private String hirePlan;
    /**
     * 申请单位
     */
    private String applicantUnit;
    /**
     * 招聘岗位说明
     */
    private String jobDescription;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     * <p>
     * 枚举 {@link TODO system_user_sex 对应的类}
     */
    private String gender;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 身份证号码
     */
    private String idNumber;
    /**
     * 毕业学校
     */
    private String graduationSchool;
    /**
     * 毕业时间
     */
    private String graduationTime;
    /**
     * 学历
     * <p>
     * 枚举 {@link TODO education_options 对应的类}
     */
    private String educationBackground;
    /**
     * 专业
     */
    private String major;
    /**
     * 专业技术职称
     */
    private String professionalTitle;
    /**
     * 个人工作简历 文件ID，关联infra_file.id
     */
    private String resumeAttachmentIds;
    /**
     * 员工履历表 文件ID，关联infra_file.id
     */
    private String employeeResumeIds;
    /**
     * 身份证 文件ID，关联infra_file.id）
     */
    private String idCardAttachmentIds;
    /**
     * 毕业证 文件ID，关联infra_file.id
     */
    private String graduationCertificateAttachmentIds;
    /**
     * 学位证 文件ID，关联infra_file.id
     */
    private String degreeCertificateAttachmentIds;
    /**
     * 职称证 文件ID，关联infra_file.id
     */
    private String titleCertificateAttachmentIds;
    /**
     * 执业资格证 文件ID，关联infra_file.id
     */
    private String professionalQualificationAttachmentIds;
    /**
     * 登记照（附件）文件ID，关联infra_file.id
     */
    private String photoAttachmentIds;
    /**
     * 银行卡号
     */
    private String ccbCardNumber;
    /**
     * 中国建设银行 文件ID，关联infra_file.id
     */
    private String ccbCardAttachmentIds;
    /**
     * 其他 文件ID，关联infra_file.id
     */
    private String otherAttachmentIds;
    /**
     * 体检是否合格
     */
    private String physicalExaminationQualified;
    /**
     * 体检报告 文件ID，关联infra_file.id
     */
    private String checkupAttachmentIds;
    /**
     * 经办人
     */
    private String operator;
    /**
     * 项目（站、室负责人）
     */
    private String projectLeader;
    /**
     * 综合部复核证件
     */
    private String comprehensiveDepartmentReview;
    /**
     * 复核人
     */
    private String reviewer;
    /**
     * 调用类型
     */
    private String dispatchType;
    /**
     * 具体任务描述
     */
    private String taskDescription;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 截止时间
     */
    private LocalDateTime endTime;
    /**
     * 期限
     */
    private String duration;
    /**
     * 岗位等级
     */
    private String postLevel;
    /**
     * 岗位工资
     */
    private String postSalary;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 审批状态
     */
    private String processStatus;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户id
     */
    private Long deptId;
    /**
     * 存储审批节点动态数据
     */
    private String formDatas;

    /**
     * 流程结束时间
     */
    private LocalDate processEndTime;

}
