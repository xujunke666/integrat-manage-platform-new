package cn.iocoder.yudao.module.achievement.dal.dataobject.info;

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
 * 项目文件树 DO
 *
 * @author wang
 */
@TableName("achievement_media_tree")
@KeySequence("achievement_media_tree_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementMediaTreeDO extends BaseDO {

    public static final Long PROJECT_ID_ROOT = 0L;

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目id
     */
    private Long projectId;
    /**
     * 项目类型
     */
    private String projectCategory;
    /**
     * 目录类型: 1-成果技术文件目录, 101-成果技术影像目录
     */
    private Integer treeType;
    /**
     * 节点来源: 1-模板, 2-项目
     */
    private Integer source;
    /**
     * 父节点
     */
    private Long parentId;
    /**
     * 节点名称
     */
    private String name;
    /**
     * 显示顺序
     */
    private Integer sort;
    /**
     * 级数
     */
    private Integer nodeLevel;
}
