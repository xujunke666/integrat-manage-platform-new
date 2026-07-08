package cn.iocoder.yudao.module.person.dal.dataobject.hire;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 招聘条件 DO
 *
 * @author xu
 */
@TableName("person_hire_condition")
@KeySequence("person_hire_condition_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HireConditionDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 关联招聘管理ID
     */
    private Long hireId;
    /**
     * 招聘类型
     */
    private String recruitmentType;
    /**
     * 用工类型
     */
    private String employmentTypes;
    /**
     * 年龄
     */
    private String age;
    /**
     * 性别
     */
    private String gender;
    /**
     * 学历
     */
    private String education;
    /**
     * 专业
     */
    private String major;
    /**
     * 工作经历
     */
    private String workExperience;
    /**
     * 职称
     */
    private String title;
    /**
     * 执业资格
     */
    private String professionalQualification;
    /**
     * 身体状况
     */
    private String healthCondition;
    /**
     * 招聘人数
     */
    private String recruitmentNumber;


}
