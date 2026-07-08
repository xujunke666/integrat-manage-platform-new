package cn.iocoder.yudao.module.system.service.safetyprojectvideocatalogue;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateRespVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateDO;
import cn.iocoder.yudao.module.system.dal.mysql.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 质量安全目录模板 Service 实现
 */
@Service
@Validated
@Slf4j
public class SafetyProjectVideoCatalogueTemplateServiceImpl implements SafetyProjectVideoCatalogueTemplateService {

    @Resource
    private SafetyProjectVideoCatalogueTemplateMapper templateMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSafetyProjectVideoCatalogueTemplate(SafetyProjectVideoCatalogueTemplateSaveReqVO createReqVO) {
        if (createReqVO.getParentId() == null) {
            createReqVO.setParentId(SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT);
        }
        validateParentNode(null, createReqVO.getParentId());
        validateNameUnique(null, createReqVO.getParentId(), createReqVO.getName());

        SafetyProjectVideoCatalogueTemplateDO node = BeanUtils.toBean(createReqVO, SafetyProjectVideoCatalogueTemplateDO.class);
        templateMapper.insert(node);
        return node.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSafetyProjectVideoCatalogueTemplate(SafetyProjectVideoCatalogueTemplateSaveReqVO updateReqVO) {
        if (updateReqVO.getParentId() == null) {
            updateReqVO.setParentId(SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT);
        }
        validateTemplateExists(updateReqVO.getId());
        validateParentNode(updateReqVO.getId(), updateReqVO.getParentId());
        validateNameUnique(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());

        SafetyProjectVideoCatalogueTemplateDO updateObj = BeanUtils.toBean(updateReqVO, SafetyProjectVideoCatalogueTemplateDO.class);
        templateMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSafetyProjectVideoCatalogueTemplate(Long id) {
        validateTemplateExists(id);
        Long childrenCount = templateMapper.selectCount(SafetyProjectVideoCatalogueTemplateDO::getParentId, id);
        if (childrenCount > 0) {
            throw exception(DEPT_EXITS_CHILDREN);
        }
        templateMapper.deleteById(id);
    }

    @Override
    public SafetyProjectVideoCatalogueTemplateDO getSafetyProjectVideoCatalogueTemplate(Long id) {
        return templateMapper.selectById(id);
    }

    @Override
    public List<SafetyProjectVideoCatalogueTemplateRespVO> getSafetyProjectVideoCatalogueTemplateList(SafetyProjectVideoCatalogueTemplateListReqVO reqVO) {
        LambdaQueryWrapper<SafetyProjectVideoCatalogueTemplateDO> qw = new LambdaQueryWrapper<>();
        if (reqVO.getParentId() != null) qw.eq(SafetyProjectVideoCatalogueTemplateDO::getParentId, reqVO.getParentId());
        if (reqVO.getType() != null && !reqVO.getType().isEmpty())
            qw.eq(SafetyProjectVideoCatalogueTemplateDO::getType, reqVO.getType());
        if (reqVO.getDictType() != null && !reqVO.getDictType().isEmpty())
            qw.eq(SafetyProjectVideoCatalogueTemplateDO::getDictType, reqVO.getDictType());
        if (reqVO.getName() != null && !reqVO.getName().isEmpty())
            qw.like(SafetyProjectVideoCatalogueTemplateDO::getName, reqVO.getName());
        if (reqVO.getDeleteStatus() != null && !reqVO.getDeleteStatus().isEmpty())
            qw.eq(SafetyProjectVideoCatalogueTemplateDO::getDeleteStatus, reqVO.getDeleteStatus());
        if (reqVO.getSort() != null) qw.eq(SafetyProjectVideoCatalogueTemplateDO::getSort, reqVO.getSort());
        qw.orderByAsc(SafetyProjectVideoCatalogueTemplateDO::getSort).orderByDesc(SafetyProjectVideoCatalogueTemplateDO::getId);
        List<SafetyProjectVideoCatalogueTemplateDO> list = templateMapper.selectList(qw);
        list.sort(Comparator.comparing(SafetyProjectVideoCatalogueTemplateDO::getSort,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return BeanUtils.toBean(list, SafetyProjectVideoCatalogueTemplateRespVO.class);
    }

    @Override
    public PageResult<SafetyProjectVideoCatalogueTemplateDO> getSafetyProjectVideoCatalogueTemplatePage(SafetyProjectVideoCatalogueTemplateListReqVO reqVO) {
        return templateMapper.selectPage(reqVO);
    }

    @Override
    public List<SafetyProjectVideoCatalogueTemplateRespVO> getTreeByProjectCategory(String projectCategory) {
        if (projectCategory == null || projectCategory.isEmpty()) {
            return Collections.emptyList();
        }
        SafetyProjectVideoCatalogueTemplateDO root = templateMapper.selectRootByName(projectCategory);
        if (root == null) return Collections.emptyList();
        return getTreeByRootId(root.getId());
    }

    @Override
    public List<SafetyProjectVideoCatalogueTemplateRespVO> getTreeByType(String type) {
        if (type == null || type.isEmpty()) return Collections.emptyList();
        SafetyProjectVideoCatalogueTemplateDO root = templateMapper.selectRootByType(type);
        if (root == null) return Collections.emptyList();
        return getTreeByRootId(root.getId());
    }

    /**
     * 取整棵树（root + 所有后代），BFS 一次取一层，**保证父节点先于子节点返回**。
     */
    private List<SafetyProjectVideoCatalogueTemplateRespVO> getTreeByRootId(Long rootId) {
        List<SafetyProjectVideoCatalogueTemplateDO> all = new ArrayList<>();
        SafetyProjectVideoCatalogueTemplateDO root = templateMapper.selectById(rootId);
        if (root == null) return Collections.emptyList();
        all.add(root);
        Collection<Long> parentIds = Collections.singleton(rootId);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            List<SafetyProjectVideoCatalogueTemplateDO> children = templateMapper.selectListByParentIds(parentIds);
            if (CollUtil.isEmpty(children)) break;
            all.addAll(children);
            Set<Long> nextParentIds = convertSet(children, SafetyProjectVideoCatalogueTemplateDO::getId);
            if (nextParentIds.containsAll(parentIds)) break; // 环路防护
            parentIds = nextParentIds;
        }
        all.sort(Comparator.comparing(SafetyProjectVideoCatalogueTemplateDO::getSort,
                Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(Comparator.comparing(SafetyProjectVideoCatalogueTemplateDO::getId).reversed()));
        return BeanUtils.toBean(all, SafetyProjectVideoCatalogueTemplateRespVO.class);
    }

    @VisibleForTesting
    void validateTemplateExists(Long id) {
        if (id == null) return;
        if (templateMapper.selectById(id) == null) throw exception(DEPT_NOT_FOUND);
    }

    @VisibleForTesting
    void validateParentNode(Long id, Long parentId) {
        if (parentId == null || SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT.equals(parentId)) return;
        if (Objects.equals(id, parentId)) throw exception(DEPT_PARENT_ERROR);
        SafetyProjectVideoCatalogueTemplateDO parent = templateMapper.selectById(parentId);
        if (parent == null) throw exception(DEPT_PARENT_NOT_EXITS);
        if (id == null) return;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            Long ppId = parent.getParentId();
            if (Objects.equals(id, ppId)) throw exception(DEPT_PARENT_IS_CHILD);
            if (ppId == null || SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT.equals(ppId)) break;
            parent = templateMapper.selectById(ppId);
            if (parent == null) break;
        }
    }

    @VisibleForTesting
    void validateNameUnique(Long id, Long parentId, String name) {
        SafetyProjectVideoCatalogueTemplateDO existing = templateMapper.selectOne(
                new LambdaQueryWrapper<SafetyProjectVideoCatalogueTemplateDO>()
                        .eq(SafetyProjectVideoCatalogueTemplateDO::getParentId, parentId)
                        .eq(SafetyProjectVideoCatalogueTemplateDO::getName, name));
        if (existing == null) return;
        if (id == null) {
            throw exception(DEPT_NAME_DUPLICATE);
        }
        if (!Objects.equals(existing.getId(), id)) throw exception(DEPT_NAME_DUPLICATE);
    }

}