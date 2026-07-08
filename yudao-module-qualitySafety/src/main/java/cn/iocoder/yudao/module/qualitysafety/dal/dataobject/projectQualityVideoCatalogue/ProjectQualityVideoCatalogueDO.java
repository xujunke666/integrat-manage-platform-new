package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 项目关联文件影像目录 DO
 */
@TableName("quality_safety_project_video_catalogue")
@KeySequence("quality_safety_project_video_catalogue_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectQualityVideoCatalogueDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 父菜单ID
     */
    private Long parentId;
    /**
     * 项目ID
     */
    private Long projectId;
    /**
     * 目录类型，1：文件  2：影像
     */
    private String dictType;
    /**
     * 名称
     */
    private String name;
    /**
     * 显示顺序
     */
    private Integer sort;
    /**
     * 同步目录状态
     */
    private String deleteStatus;

}
