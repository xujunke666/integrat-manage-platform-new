package cn.iocoder.yudao.module.achievement.dal.dataobject.review;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 成果交付和用印申请关联文件 DO
 *
 * @author wang
 */
@TableName("achievement_relative_file")
@KeySequence("achievement_relative_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementRelativeFileDO {
    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 审查类型: 3-交付, 4-用印申请
     */
    private Integer reviewType;
    /**
     * 成果交付和用印申请id
     */
    private Long achievementId;
    /**
     * 关联成果文件id
     */
    private Long fileId;
}
