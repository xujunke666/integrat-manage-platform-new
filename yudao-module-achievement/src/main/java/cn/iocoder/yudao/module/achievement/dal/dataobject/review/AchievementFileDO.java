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
 * 成果审查文件 DO
 *
 * @author wang
 */
@TableName("achievement_file")
@KeySequence("achievement_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementFileDO extends BaseDO {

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
     * 初始文件id
     */
    private Long initFileId;
    /**
     * 初始文件名
     */
    private String initFilename;
    /**
     * 最新文件id
     */
    private Long fileId;
    /**
     * 最新文件名
     */
    private String filename;
    /**
     * 最新版本
     */
    private Integer rev;
    /**
     * 审批状态
     */
    private Integer processStatus;
    /**
     * 用印申请id
     */
    private Long sealId;
    /**
     * 用印申请状态
     */
    private Integer sealedStatus;
    /**
     * 盖章件id
     */
    private Long sealedFileId;
}
