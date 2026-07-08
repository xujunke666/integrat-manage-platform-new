package cn.iocoder.yudao.module.person.dal.dataobject.info;

import lombok.*;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 人员职称 DO
 *
 * @author xu
 */
@TableName("person_info_professional_title")
@KeySequence("person_info_professional_title_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoProfessionalTitleDO extends BaseDO {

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
     * 职称等级
     */
    private String titleLevel;
    /**
     * 职称
     */
    private String title;
    /**
     * 职称专业
     */
    private String titleMajor;
    /**
     * 职称文件ID，关联infra_file.id
     */
    private String titleFileIds;
    /**
     * 取得时间
     */
    private LocalDate titleTime;
    /**
     * 备注
     */
    private String remark;


}
