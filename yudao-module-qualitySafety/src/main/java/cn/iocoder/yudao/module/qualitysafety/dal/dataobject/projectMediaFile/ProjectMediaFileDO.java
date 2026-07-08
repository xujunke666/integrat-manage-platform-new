package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 项目影像资料 DO
 *
 * @author xu
 */
@TableName("quality_safety_media_file")
@KeySequence("quality_safety_media_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMediaFileDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 所属项目ID
     */
    private Long projectId;
    /**
     * 所属目录ID
     */
    private Long directoryId;
    @TableField(exist = false)
    private String directoryName;
    /**
     * 媒体类型（0-图片，1-视频）
     */
    private Integer mediaType;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 文件URL
     */
    private String filePath;
    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 上传时间
     */
    private String uploadTime;
}
