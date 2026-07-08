package cn.iocoder.yudao.module.person.dal.dataobject.info;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 人员信息 DO
 * @author xu
 */
@TableName("person_info")
@KeySequence("person_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoDO extends BaseDO {

    /**
     * 唯一标识符
     */
    @TableId
    private Long id;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 民族
     */
    private String ethnicity;
    /**
     * 籍贯
     */
    private String nativePlace;
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    /**
     * 政治面貌
     * 枚举 {@link TODO politics_status 对应的类}
     */
    private String politicalStatus;
    /**
     * 入党时间
     */
    private LocalDate joinPartyDate;
    /**
     * 手机号码
     */
    private String mobile;
    /**
     * 身份证号
     */
    private String idCard;
    /**
     * 身份证文件ID，关联infra_file.id
     */
    private String idCardFileIds;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 归属部门ID
     */
    private Long deptId;
    /**
     * 职级
     * 枚举 {@link TODO position_level 对应的类}
     */
    private String jobLevel;
    /**
     * 职务名称
     */
    private String jobTitle;
    /**
     * 岗位编号数组
     */
    private String postIds;
    /**
     * 体检是否合格
     */
    private Boolean physicalExamResult;
    /**
     * 体检附件文件ID，关联infra_file.id
     */
    private String physicalCheckFileIds;
    /**
     * 个人工作简历文件ID，关联infra_file.id
     */
    private String resumeFileIds;
    /**
     * 员工履历表文件ID，关联infra_file.id
     */
    private String employeeCvFileIds;
    /**
     * 基本信息其他资料文件ID，关联infra_file.id
     */
    private String baseOtherFileIds;
    /**
     * 签名图片ID，关联infra_file.id
     */
    private Long signFileId;
    /**
     * 入职时间
     */
    private LocalDate joinCompanyDate;
    /**
     * 初始合同类型
     */
    private String contractType;
    /**
     * 岗位等级
     */
    private String positionLevel;
    /**
     * 岗位工资
     */
    private BigDecimal positionSalary;
    /**
     * 银行卡号
     */
    private String bankCardNumber;
    /**
     * 开户行名称
     */
    private String bankName;
    /**
     * 工作信息其他资料文件ID，关联infra_file.id
     */
    private String jobOtherFileIds;
    /**
     * 备注
     */
    private String remark;
    /**
     * 归属部门名称
     */
    @TableField(exist = false)
    private String deptName;

    /**
     * 最高学历
     */
    @TableField(exist = false)
    private String educationLevel;

    /**
     * 合同到期时间
     */
    @TableField(exist = false)
    private LocalDate contractEndDate;

    /**
     * 奖项
     */
    @TableField(exist = false)
    private String awards;

    /**
     * 职称
     */
    @TableField(exist = false)
    private String titles;

    /**
     * 证书
     */
    @TableField(exist = false)
    private String certificates;

    private String status;

}
