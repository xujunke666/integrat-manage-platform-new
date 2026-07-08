package cn.iocoder.yudao.module.system.dal.dataobject.safetyprojectvideocatalogue;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量安全目录模板 DO
 *
 * 表 {@code quality_safety_project_video_catalogue_template} 是系统级模板表，
 * 不绑定具体项目，由系统管理员统一维护。
 */
@TableName("quality_safety_project_video_catalogue_template")
@KeySequence("quality_safety_project_video_catalogue_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class SafetyProjectVideoCatalogueTemplateDO extends TenantBaseDO {

    /**
     * 父菜单ID，0 表示顶级（一级菜单 / 树根）
     */
    public static final Long PARENT_ID_ROOT = 0L;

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
     * 类型标识，仅一级菜单有意义，与项目 projectCategory 匹配
     */
    private String type;

    /**
     * 目录类型：1 文件 / 2 影像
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