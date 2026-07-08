package cn.iocoder.yudao.module.achievement.dal.dataobject.review;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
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
 * 成果修订文件 DO
 *
 * @author Wang
 */
@TableName("achievement_revised_file")
@KeySequence("achievement_revised_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementRevisedFileDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 成果审查id
     */
    private Long achievementId;
    /**
     * 项目id
     */
    private Long projectId;
    /**
     * 修订任务id
     */
    private Long reviseId;
    /**
     * 文件id
     */
    private Long fileId;
    /**
     * 退回节点名称
     */
    private String returnNodeName;
    /**
     * 修订文件id
     */
    private Long reviseFileId;
    /**
     * 修订文件名
     */
    private String filename;
    /**
     * 版本
     */
    private Integer rev;
}
