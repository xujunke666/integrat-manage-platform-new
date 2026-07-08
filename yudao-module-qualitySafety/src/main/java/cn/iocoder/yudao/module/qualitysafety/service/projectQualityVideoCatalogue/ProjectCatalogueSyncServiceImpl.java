package cn.iocoder.yudao.module.qualitysafety.service.projectQualityVideoCatalogue;

import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueDO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueMapper;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateRespVO;
import cn.iocoder.yudao.module.system.service.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Validated
@Slf4j
public class ProjectCatalogueSyncServiceImpl implements ProjectCatalogueSyncService {

    @Resource
    private SafetyProjectVideoCatalogueTemplateService templateService;

    @Resource
    private ProjectQualityVideoCatalogueMapper instanceMapper;

    /**
     * 模板 type 字段 → 老业务 dict_type 编码
     *   1 文件 → qualitysafety_file_category
     *   2 影像 → qualitysafety_img_category
     */
    private static final String DICT_TYPE_FILE = "qualitysafety_file_category";
    private static final String DICT_TYPE_IMG  = "qualitysafety_img_category";

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int initProjectCatalogueTree(Long projectId, String projectCategory) {
        if (projectId == null) {
            throw new IllegalArgumentException("projectId 不能为空");
        }
        if (projectCategory == null || projectCategory.isEmpty()) {
            log.warn("[initProjectCatalogueTree] projectId={} 的 projectCategory 为空，跳过", projectId);
            return 0;
        }

        // 1) 前置检查：该 projectId 是否已有目录节点（幂等）
        Long existing = instanceMapper.selectCount(
                ProjectQualityVideoCatalogueDO::getProjectId, projectId);
        if (existing != null && existing > 0) {
            log.info("[initProjectCatalogueTree] projectId={} 已有 {} 个目录节点，跳过初始化",
                    projectId, existing);
            return 0;
        }

        // 2) 拉模板树（按 projectCategory 匹配一级菜单 name，BFS 顺序：父→子）
        List<SafetyProjectVideoCatalogueTemplateRespVO> templateTree =
                templateService.getTreeByProjectCategory(projectCategory);
        if (templateTree == null || templateTree.isEmpty()) {
            log.warn("[initProjectCatalogueTree] projectCategory={} 未找到模板树", projectCategory);
            return 0;
        }

        // 3) 数据转换 + 顺序插入
        Map<Long, Long> oldIdToNewIdMap = new HashMap<>();
        oldIdToNewIdMap.put(0L, 0L); // 虚拟根

        int inserted = 0;
        for (SafetyProjectVideoCatalogueTemplateRespVO tpl : templateTree) {
            ProjectQualityVideoCatalogueDO ins = new ProjectQualityVideoCatalogueDO();
            ins.setProjectId(projectId);
            ins.setName(tpl.getName());
            ins.setSort(tpl.getSort() == null ? 0 : tpl.getSort());
            ins.setDeleteStatus(tpl.getDeleteStatus() == null ? "1" : tpl.getDeleteStatus());
            ins.setDictType(translateDictType(tpl.getType()));

            Long mappedParentId = oldIdToNewIdMap.get(tpl.getParentId());
            ins.setParentId(mappedParentId == null ? 0L : mappedParentId);

            instanceMapper.insert(ins);
            oldIdToNewIdMap.put(tpl.getId(), ins.getId());
            inserted++;
        }
        log.info("[initProjectCatalogueTree] projectId={}（category={}）初始化完成，共 {} 个节点",
                projectId, projectCategory, inserted);
        return inserted;
    }

    /**
     * type 字段 → 老业务 dict_type 翻译
     *   "1" 文件 → qualitysafety_file_category
     *   "2" 影像 → qualitysafety_img_category
     *   兜底：原值透传（不阻断同步）
     */
    private String translateDictType(String type) {
        if (type == null) return null;
        switch (type) {
            case "1":
                return DICT_TYPE_FILE;
            case "2":
                return DICT_TYPE_IMG;
            default:
                return type;
        }
    }

}