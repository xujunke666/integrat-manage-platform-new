package cn.iocoder.yudao.module.person.dal.dataobject.info;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 人员-论文信息 DO
 *
 * @author 张喆
 */
@TableName("person_info_paper")
@KeySequence("person_info_paper_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoPaperDO extends BaseDO {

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
     * 论文名称
     */
    private String paperName;
    /**
     * 期刊名称
     */
    private String journalName;
    /**
     * 期刊类别
     */
    private String journalType;
    /**
     * 论文期刊编号
     */
    private String journalNo;


}
