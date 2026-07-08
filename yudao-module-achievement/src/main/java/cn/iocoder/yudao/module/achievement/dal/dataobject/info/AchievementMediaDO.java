package cn.iocoder.yudao.module.achievement.dal.dataobject.info;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 项目文件 DO
 *
 * @author wang
 */
@TableName("achievement_media")
@KeySequence("achievement_media_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementMediaDO extends BaseDO {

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
     * 目录类型，1-成果技术文件, 101-成果技术影像资料
     */
    private Integer treeType;
    /**
     * 文件类型: 1-过程文件, 2-视频, 3-图片
     */
    private Integer fileType;
    /**
     * 文件目录id
     */
    private Long treeId;
    /**
     * 影像资料类型
     */
    private Integer imageType;
    /**
     * 文件名
     */
    private String filename;
    /**
     * 文件id
     */
    private Long fileId;
    /**
     * 缩略图id
     */
    private Long thumbnailId;
    /**
     * 保管类型: 0-永久, 1-定期
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private Integer storageType;
    /**
     * 保管期限
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private Integer storageYear;
    /**
     * 归档单位
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String archiveUnit;
    /**
     * 负责人
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String personCharge;
}
