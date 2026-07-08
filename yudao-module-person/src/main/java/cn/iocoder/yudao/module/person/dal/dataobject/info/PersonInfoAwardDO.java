package cn.iocoder.yudao.module.person.dal.dataobject.info;

import lombok.*;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 人员奖项 DO
 *
 * @author xu
 */
@TableName("person_info_award")
@KeySequence("person_info_award_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoAwardDO extends BaseDO {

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
     * 奖项名称
     */
    private String awardName;
    /**
     * 奖项类型
     */
    private String awardType;
    /**
     * 奖项文件ID，关联infra_file.id
     */
    private String awardFileIds;
    /**
     * 获得时间
     */
    private LocalDate awardTime;
    /**
     * 备注
     */
    private String remark;


}
