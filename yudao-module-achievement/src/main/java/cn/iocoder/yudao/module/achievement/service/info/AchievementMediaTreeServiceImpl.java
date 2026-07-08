package cn.iocoder.yudao.module.achievement.service.info;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.FileCountVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ImageCountVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeCountRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeListReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.info.AchievementMediaMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.info.AchievementMediaTreeMapper;
import cn.iocoder.yudao.module.achievement.enums.TreeTypeEnum;
import cn.iocoder.yudao.module.achievement.util.BaseDOUtils;
import cn.iocoder.yudao.module.achievement.util.FlatTreeUtils;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
import com.baomidou.lock.annotation.Lock4j;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO.PROJECT_ID_ROOT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.INIT_PROJECT_TREE_ERROR;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_ID_REQUIRED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NODE_CANT_DELETED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_HAS_CHILDREN;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_HAS_FILES;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_PARENT_ERROR;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_PARENT_IS_CHILD;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_PARENT_NOT_EXITS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.TEMPLATE_NODE_CANT_DELETED;
import static cn.iocoder.yudao.module.achievement.util.ProjectUtils.NS_PROJECT;
import static cn.iocoder.yudao.module.achievement.util.ProjectUtils.NS_TEMPLATE;
import static cn.iocoder.yudao.module.achievement.util.ProjectUtils.TEMPLATE_PROJECT_ID;

/**
 * 项目文件节点 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
@Slf4j
public class AchievementMediaTreeServiceImpl implements AchievementMediaTreeService {
    @Value("${yudao.project.tree.max-level:3}")
    private Integer maxLevel;

    @Resource
    private AchievementMediaTreeMapper achievementMediaTreeMapper;

    @Resource
    private AchievementMediaMapper achievementMediaMapper;

    @Override
    @Lock4j(keys = {"#projectId"})
    public Long createTree(AchievementMediaTreeSaveReqVO reqVO) {
        if (reqVO.getProjectId() == null) {
            reqVO.setProjectId(TEMPLATE_PROJECT_ID);
        } else if (reqVO.getProjectId() > TEMPLATE_PROJECT_ID) {
            ProjectUtils.validateProjectExists(reqVO.getProjectId());
        }

        // 校验项目id的有效性
        AchievementMediaTreeDO parent = validateParentTree(null, reqVO.getProjectId(), reqVO.getTreeType(), reqVO.getParentId());
        // 校验节点名称的唯一性
        validateTreeNameUnique(reqVO);

        // 插入
        AchievementMediaTreeDO tree = BeanUtils.toBean(reqVO, AchievementMediaTreeDO.class);
        if (parent != null) {
            tree.setNodeLevel(parent.getNodeLevel() + 1);
        } else {
            tree.setNodeLevel(1);
        }
        achievementMediaTreeMapper.insert(tree);

        // 返回
        return tree.getId();
    }

    @Override
    @Lock4j(keys = {"#projectId"})
    public void updateTree(AchievementMediaTreeSaveReqVO reqVO) {
        if (reqVO.getProjectId() == null) {
            reqVO.setProjectId(TEMPLATE_PROJECT_ID);
        }

        // 校验存在
        AchievementMediaTreeDO dbObj = validateTreeExists(reqVO.getId());
        if (reqVO.getProjectId() > TEMPLATE_PROJECT_ID) {
            ProjectUtils.validateProjectExists(reqVO.getProjectId());
            if (dbObj.getSource().equals(NS_TEMPLATE)) {
                // 源自模板的节点只允许调整显示顺序
                if (reqVO.getSort() != null && !reqVO.getSort().equals(dbObj.getSort())) {
                    dbObj.setSort(reqVO.getSort());
                    achievementMediaTreeMapper.updateById(dbObj);
                }
                return;
            }
        }

        // 校验项目id的有效性
        AchievementMediaTreeDO parent = validateParentTree(reqVO.getId(), reqVO.getProjectId(), reqVO.getTreeType(), reqVO.getParentId());
        Integer nodeLevel = 1;
        if (parent != null) {
            nodeLevel = parent.getNodeLevel() + 1;
        }
        // 校验节点名称的唯一性
        validateTreeNameUnique(reqVO);
        // 校验并更新子节点层数
        if (!dbObj.getParentId().equals(reqVO.getParentId())) {
            validateDepth(reqVO.getProjectId(), reqVO.getTreeType(), reqVO.getId(), nodeLevel, true);
        }

        // 更新
        AchievementMediaTreeDO updateObj = BeanUtils.toBean(reqVO, AchievementMediaTreeDO.class);
        updateObj.setNodeLevel(nodeLevel);
        achievementMediaTreeMapper.updateById(updateObj);
    }

    @Override
    public void deleteTree(Long id, Boolean templateNode) {
        // 校验存在
        AchievementMediaTreeDO tree = validateTreeExists(id);
        if (templateNode) {
            if (NS_PROJECT.equals(tree.getSource())) {
                throw exception(PROJECT_NODE_CANT_DELETED);
            }
        } else if (NS_TEMPLATE.equals(tree.getSource())) {
            throw exception(TEMPLATE_NODE_CANT_DELETED);
        }

        // 校验是否有子项目文件节点
        if (achievementMediaTreeMapper.selectCountByParentId(id) > 0) {
            throw exception(PROJECT_TREE_HAS_CHILDREN);
        }
        if (achievementMediaMapper.countByNodeId(id) > 0) {
            throw exception(PROJECT_TREE_HAS_FILES);
        }
        // 删除
        achievementMediaTreeMapper.deleteById(id);
    }

    private AchievementMediaTreeDO validateTreeExists(Long id) {
        AchievementMediaTreeDO dbObj = achievementMediaTreeMapper.selectById(id);
        if (dbObj == null) {
            throw exception(PROJECT_TREE_NOT_EXISTS);
        }
        return dbObj;
    }

    private AchievementMediaTreeDO validateParentTree(Long id, Long projectId, Integer treeType, Long parentId) {
        if (parentId == null || PROJECT_ID_ROOT.equals(parentId)) {
            return null;
        }
        // 1. 不能设置自己为父项目文件节点
        if (Objects.equals(id, parentId)) {
            throw exception(PROJECT_TREE_PARENT_ERROR);
        }
        // 2. 父项目文件节点不存在
        AchievementMediaTreeDO parentTree = achievementMediaTreeMapper.selectByProjectAndId(projectId, treeType, parentId);
        if (parentTree == null) {
            throw exception(PROJECT_TREE_PARENT_NOT_EXITS);
        }
        // 2.1 检查层数
//        if (parentTree.getNodeLevel() >= maxLevel) {
//            throw exception(PROJECT_TREE_LEVEL_TOO_MUCH, maxLevel);
//        }
        // 3. 递归校验父项目文件节点，如果父项目文件节点是自己的子项目文件节点，则报错，避免形成环路
        if (id == null) { // id 为空，说明新增，不需要考虑环路
            return parentTree;
        }
        AchievementMediaTreeDO pTree = parentTree;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 3.1 校验环路
            parentId = parentTree.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(PROJECT_TREE_PARENT_IS_CHILD);
            }
            // 3.2 继续递归下一级父项目文件节点
            if (parentId == null || PROJECT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentTree = achievementMediaTreeMapper.selectByProjectAndId(projectId, treeType, parentId);
            if (parentTree == null) {
                break;
            }
        }

        return pTree;
    }

    private void validateTreeNameUnique(AchievementMediaTreeSaveReqVO reqVO) {
        AchievementMediaTreeDO tree = achievementMediaTreeMapper.selectBySaveReq(reqVO);
        if (tree == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的项目文件节点
        if (reqVO.getId() == null) {
            throw exception(PROJECT_TREE_NAME_DUPLICATE);
        }
        if (!Objects.equals(tree.getId(), reqVO.getId())) {
            throw exception(PROJECT_TREE_NAME_DUPLICATE);
        }
    }

    private void validateDepth(Long projectId, Integer treeType, Long id, Integer nodeLevel, boolean updateChildren) {
        List<AchievementMediaTreeDO> treeList = achievementMediaTreeMapper.selectListByProjectIdAndTreeType(projectId, treeType);
        Map<Long, List<AchievementMediaTreeDO>> parentToChildrenMap = CollectionUtils.convertMultiMap(treeList, AchievementMediaTreeDO::getParentId);
//        Map<Long, ProjectTreeDO> nodesMap = CollectionUtils.convertMap(treeList, ProjectTreeDO::getId);
//        int childDepth = FlatTreeUtils.calculateDepth(nodesMap, parentToChildrenMap, ProjectTreeDO::getId, id) - 1;
//        if (nodeLevel + childDepth >  maxLevel) {
//            throw exception(PROJECT_TREE_LEVEL_TOO_MUCH, maxLevel);
//        }

        if (updateChildren) {
            updateChildrenLevel(parentToChildrenMap, id, nodeLevel);
        }
    }

    private void updateChildrenLevel (Map<Long, List<AchievementMediaTreeDO>> parentToChildrenMap, Long id, Integer nodeLevel) {
        Set<Long> updatedSet = new HashSet<>();
        AtomicInteger level = new AtomicInteger(nodeLevel);
        FlatTreeUtils.visitChildren(parentToChildrenMap, AchievementMediaTreeDO::getId, id, false, x -> {
            updatedSet.addAll(x);
            int currentLevel = level.incrementAndGet();
            achievementMediaTreeMapper.update(new AchievementMediaTreeDO(), new LambdaUpdateWrapper<AchievementMediaTreeDO>()
                    .in(AchievementMediaTreeDO::getId, x)
                    .set(AchievementMediaTreeDO::getNodeLevel, currentLevel));
        });
    }

    @Override
    public AchievementMediaTreeDO getTree(Long id) {
        AchievementMediaTreeDO treeDO = achievementMediaTreeMapper.selectById(id);
        BaseDOUtils.setOperator(treeDO);
        return treeDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<AchievementMediaTreeDO> getTreeList(AchievementMediaTreeListReqVO listReqVO) {
        if (listReqVO.getProjectId() == null) {
            listReqVO.setProjectId(0L);
        }

        return achievementMediaTreeMapper.selectList(listReqVO);
    }

    @Override
    public List<AchievementMediaTreeCountRespVO> getTreeCountList(AchievementMediaTreeListReqVO listReqVO) {
        if (listReqVO.getProjectId() == null || TEMPLATE_PROJECT_ID.equals(listReqVO.getProjectId())) {
            throw exception(PROJECT_ID_REQUIRED);
        }

        List<AchievementMediaTreeDO> treeDOList = achievementMediaTreeMapper.selectList(listReqVO);
        if (CollectionUtil.isEmpty(treeDOList)) {
            return Collections.emptyList();
        }

        List<AchievementMediaTreeCountRespVO> respVOList = BeanUtils.toBean(treeDOList, AchievementMediaTreeCountRespVO.class);
        if (TreeTypeEnum.isMedia(listReqVO.getTreeType())) {
            List<ImageCountVO> counts = achievementMediaMapper.countImage(listReqVO.getProjectId(), listReqVO.getTreeType());
            Map<Long, ImageCountVO> mapCounts = CollectionUtils.convertMap(counts, ImageCountVO::getTreeId);
            respVOList.stream().forEach(x -> {
                ImageCountVO count = mapCounts.get(x.getId());
                if (count == null) {
                    x.setPictureCounts(0L).setVideoCounts(0L);
                } else {
                    x.setPictureCounts(count.getPictureCounts()).setVideoCounts(count.getVideoCounts());
                }
            });
        } else {
            List<FileCountVO> counts = achievementMediaMapper.countProcessFile(listReqVO.getProjectId(), listReqVO.getTreeType());
            Map<Long, FileCountVO> mapCounts = CollectionUtils.convertMap(counts, FileCountVO::getTreeId);
            respVOList.stream().forEach(x -> {
                FileCountVO count = mapCounts.get(x.getId());
                x.setFileCounts(count == null ? 0L : count.getCounts());
            });
        }

        return respVOList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"'init-tree-'+#projectId"})
    public void initProjectTree(Long projectId, String projectCategory) {
        if (achievementMediaTreeMapper.selectCount(new LambdaQueryWrapperX<AchievementMediaTreeDO>()
                        .eq(AchievementMediaTreeDO::getProjectId, projectId)
                        .eq(AchievementMediaTreeDO::getTreeType, TreeTypeEnum.ACHIEVEMENT_FILE.getType())
                        .eq(AchievementMediaTreeDO::getProjectCategory, projectCategory)) > 0) {
            return;
        }

        AchievementMediaTreeListReqVO listReqVO = new AchievementMediaTreeListReqVO();
        listReqVO.setProjectId(TEMPLATE_PROJECT_ID);
        listReqVO.setTreeType(TreeTypeEnum.ACHIEVEMENT_FILE.getType());
        listReqVO.setProjectCategory(projectCategory);
        List<AchievementMediaTreeDO> nodes = achievementMediaTreeMapper.selectList(listReqVO);
        if (CollectionUtil.isNotEmpty(nodes)) {
            Map<Long, AchievementMediaTreeDO> nodesMap = CollectionUtils.convertMap(nodes, AchievementMediaTreeDO::getId);
            Map<Long, List<AchievementMediaTreeDO>> parentToChildrenMap = CollectionUtils.convertMultiMap(nodes, AchievementMediaTreeDO::getParentId);

            FlatTreeUtils.visitChildren(parentToChildrenMap, AchievementMediaTreeDO::getId, PROJECT_ID_ROOT, false, x -> {
                List<AchievementMediaTreeDO> children = new ArrayList<>(x.size());
                x.stream().forEach(nodeId -> {
                    AchievementMediaTreeDO node = nodesMap.get(nodeId);
                    if (node == null) {
                        String message = StrUtil.format("初始化项目(projectId={})目录树时，节点(id={})不存在",
                                listReqVO.getProjectId(), nodeId);
                        log.error(message);
                        throw exception(INIT_PROJECT_TREE_ERROR, message);
                    }
                    Long parentId = null;
                    if (!PROJECT_ID_ROOT.equals(node.getParentId())) {
                        AchievementMediaTreeDO parentNode = nodesMap.get(node.getParentId());
                        if (parentNode != null) {
                            parentId = parentNode.getId();
                        } else {
                            log.error("初始化项目(projectId={})目录树时，节点(id={})的父节点(parentId={})不存在",
                                    listReqVO.getProjectId(), nodeId, node.getParentId());
                        }
                    } else {
                        parentId = PROJECT_ID_ROOT;
                    }
                    if (parentId != null) {
                        node.setId(null);
                        node.setParentId(parentId);
                        node.setProjectId(projectId);
                        node.setSource(NS_TEMPLATE);
                        BaseDOUtils.clearOperateInfo(node);
                        children.add(node);
                    }
                });
                achievementMediaTreeMapper.insertBatch(children);
            });
        }
    }
}
