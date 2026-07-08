package cn.iocoder.yudao.module.qualitysafety.service.projectQualityVideoCatalogue;

/**
 * 项目目录同步 Service
 *
 * 把系统模板表（quality_safety_project_video_catalogue_template）里的整棵树
 * "实例化" 一份到项目工作目录表（quality_safety_project_video_catalogue），
 * 每个节点打上 projectId。
 *
 * 老业务（QualitySafetyFileServiceImpl / ProjectMediaFileServiceImpl）继续
 * 按 WHERE project_id=? 查询实例表，无须改动。
 */
public interface ProjectCatalogueSyncService {

    /**
     * 把系统模板表里 projectCategory 对应的整棵树，实例化一份到项目工作目录表
     *
     * @param projectId       项目 ID
     * @param projectCategory 项目类型（中文，如"工程监理"，匹配一级菜单 name）
     * @return 实例化成功的节点数（0 表示模板不存在或项目已初始化）
     */
    int initProjectCatalogueTree(Long projectId, String projectCategory);

}