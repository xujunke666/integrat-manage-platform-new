package cn.iocoder.yudao.module.person.dal.dataobject.info;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

import java.time.LocalDate;

/**
 * 人员学历 DO
 *
 * @author xu
 */
@TableName("person_info_education")
@KeySequence("person_info_education_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoEducationDO extends BaseDO {

    /**
     * 唯一标识符
     */
    @TableId
    private Long id;
    /**
     * 人员ID，关联person_info.id
     */
    private Long personId;
    /**
     * 学历
     */
    private String educationLevel;
    /**
     * 是否全日制
     */
    private String isFullTime;
    /**
     * 毕业院校
     */
    private String graduationSchool;
    /**
     * 专业
     */
    private String major;
    /**
     * 学位
     */
    private String degree;
    /**
     * 学位文件ID，关联infra_file.id
     */
    private String degreeFileIds;
    /**
     * 学历文件ID，关联infra_file.id
     */
    private String educationFileIds;
    /**
     * 开始时间
     */
    private LocalDate beginTime;
    /**
     * 毕业时间
     */
    private LocalDate graduationDate;


}
