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
@TableName("achievement_revise_task")
@KeySequence("achievement_revised_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementReviseTaskDO extends BaseDO {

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
     * 修订流程任务实例id
     */
    private String taskInstanceId;
    /**
     * 退回节点名称
     */
    private String returnNodeName;
    /**
     * 退回节点顺序
     */
    private Integer returnNodeSort;
    /**
     * 状态: 1-有效, 0-失效
     */
    private Integer status;

}
