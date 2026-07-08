package cn.iocoder.yudao.module.achievement.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ProjectInfoPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ProjectInfoRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.info.AchievementMediaTreeMapper;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSign.ReviewSignMapper;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectStartInfoDo;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectStartInfoMapper;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import cn.iocoder.yudao.module.system.service.user.AdminUserService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO.PROJECT_ID_ROOT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_NOT_EXISTS;

/**
 * 项目公共服务实现类
 */
@Component
@Slf4j
public class ProjectUtils {
    /** 项目过程目录树模板项目id */
    public static final Long TEMPLATE_PROJECT_ID = 0L;

    /** 节点来源：模板 */
    public static final Integer NS_TEMPLATE = 1;

    /** 节点来源：项目自定义 */
    public static final Integer NS_PROJECT = 2;

    /** 流程审批通过状态名称 */
    public static final String PROCESS_PASSED = "审批通过";

    /** 重点项目 */
    public static final Integer IMPORTANT_PROJECT = 0;

    /** 一般项目 */
    public static final Integer NORMAL_PROJECT = 1;

    /** 项目分类分隔符 */
    private static final String CATEGORY_SPLITTER = "/";

    private static AchievementMediaTreeMapper achievementMediaTreeMapper;

    private static ProjectStartInfoMapper projectStartInfoMapper;

    private static ReviewSignMapper reviewSignMapper;

    private static DeptService deptService;

    private static AdminUserService adminUserService;

    @Resource
    public void setTreeMapper(AchievementMediaTreeMapper achievementMediaTreeMapper) {
        ProjectUtils.achievementMediaTreeMapper = achievementMediaTreeMapper;
    }

    @Resource
    public void setProjectStartInfoMapper(ProjectStartInfoMapper projectStartInfoMapper) {
        ProjectUtils.projectStartInfoMapper = projectStartInfoMapper;
    }

    @Resource
    public void setReviewSignMapper(ReviewSignMapper reviewSignMapper) {
        ProjectUtils.reviewSignMapper = reviewSignMapper;
    }

    @Resource
    public void setDeptApi(DeptService deptService) {
        ProjectUtils.deptService = deptService;
    }

    @Resource
    public void setadminUserService(AdminUserService adminUserService) {
        ProjectUtils.adminUserService = adminUserService;
    }

    /**
     * 根据id获取项目启动信息
     *
     * @param projectId 项目id
     * @param bSimple =true：仅需列表展示信息；=false：需要生成成果审查的全部信息
     * @return 如果存在，返回项目启动信息；否则，返回null
     */
    public static AchievementReviewRespVO getProjectInfo(Long projectId, boolean bSimple) {
        ProjectStartInfoDo info = validateProjectExists(projectId);

        AchievementReviewRespVO vo = BeanUtils.toBean(convert(info), AchievementReviewRespVO.class);
        vo.setProjectStatus(info.getProcessStatus());
        if (bSimple) {
            return vo;
        }

        if (vo.getProjectDeptId() != null) {
            DeptDO dept = deptService.getDept(vo.getProjectDeptId());

            if (dept != null) {
                AdminUserDO user = adminUserService.getUser(dept.getLeaderUserId());
                if (user != null) {
                    vo.setProductionManagerId(dept.getLeaderUserId());
                    vo.setProductionManager(user.getUsername());
                }
            }
        }

        vo.setProjectLeader(info.getProjectLeaderPerson());
        if (StrUtil.isNotBlank(info.getProjectLeaderPerson())) {
            AdminUserDO leader = adminUserService.getUserByUsername(info.getProjectLeaderPerson());
            if (leader != null) {
                vo.setProjectLeaderId(leader.getId());
            }
        }

        if (StrUtil.isNotBlank(info.getContractNumber())) {
            ReviewSignDO contract = reviewSignMapper.selectOne(new LambdaQueryWrapperX<ReviewSignDO>()
                    .eq(ReviewSignDO::getProjectNumber, info.getContractNumber()));
            if (contract != null) {
                vo.setContractContent(contract.getMainContent());
            }
        }

        return vo;
    }

    /**
     * 校验指定项目是否存在
     *
     * @param id 项目id
     * @return 如果存在，返回对应启动信息；否则，抛出异常
     */
    public static ProjectStartInfoDo validateProjectExists(Long id) {
        ProjectStartInfoDo projectInfo = projectStartInfoMapper.selectById(id);
        if (projectInfo == null) {
            throw exception(PROJECT_NOT_EXIST);
        }

        return projectInfo;
    }

    /**
     * 验证项目过程文件节点是否存在
     *
     * @param projectId 项目id，目前=0，采用统一的过程文件目录模板
     * @param treeType 目录类型
     * @param nodeId 节点id
     * @throws cn.iocoder.yudao.framework.common.exception.ServiceException 如果不存在，抛出异常
     */
    public static void validateNodeExists(Long projectId, Integer treeType, Long nodeId) {
        if (achievementMediaTreeMapper.selectByProjectAndId(projectId, treeType, nodeId) == null) {
            throw exception(PROJECT_TREE_NOT_EXISTS);
        }
    }

    public static void setNodeName(AchievementMediaRespVO vo) {
        if (vo == null) {
            return;
        }

        AchievementMediaTreeDO node = achievementMediaTreeMapper.selectById(vo.getTreeId());
        if (node == null) {
            return;
        }

        vo.setNodeName(node.getName());
    }

    public static void setNodeName(List<AchievementMediaRespVO> voList) {
        if (CollUtil.isEmpty(voList) || voList.get(0) == null) {
            return;
        }

        Map<Long, AchievementMediaTreeDO> mapNode = achievementMediaTreeMapper.getNodeMapByProjectIdAndTreeType(
                voList.get(0).getProjectId(), voList.get(0).getTreeType());
        for (AchievementMediaRespVO vo : voList) {
            AchievementMediaTreeDO node = mapNode.get(vo.getTreeId());
            if (node == null) {
                continue;
            }
            vo.setNodeName(node.getName());
        }
    }

    private static void setNodeName(AchievementMediaRespVO vo, AchievementMediaTreeDO node, AchievementMediaTreeDO parentNode) {
        if (parentNode != null) {
            vo.setNodeName(parentNode.getName());
            vo.setArchiveScopeName(node.getName());
        } else {
            vo.setNodeName(node.getName());
        }
    }

    /**
     * 获得项目过程节点下所有子节点
     *
     * @param projectId 项目id
     * @param treeType 目录类型
     * @param nodeId 节点id
     * @return 返回指定节点及所有下级节点
     */
    public static Collection<Long> getChildIds(Long projectId, Integer treeType, Long nodeId) {
        Set<Long> childIdSet = new HashSet<>();
        childIdSet.add(nodeId);

        Map<Long, List<AchievementMediaTreeDO>> parentToChildrenMap = CollectionUtils.convertMultiMap(
                achievementMediaTreeMapper.selectListByProjectIdAndTreeType(projectId, treeType), AchievementMediaTreeDO::getParentId);

        FlatTreeUtils.visitChildren(parentToChildrenMap, AchievementMediaTreeDO::getId, nodeId, true,
                x -> childIdSet.addAll(x));

        return childIdSet;
    }

    /**
     * 在目标目录中查找相同层级的节点
     *
     * @param projectId 项目id
     * @param sourceTreeType 源目录类型
     * @param nodeId 节点id
     * @param targetTreeType 目标目录类型
     * @return 如果存在，返回对应的目标节点id；如果不存在，则在目标目录中复制相同层级的节点
     */
    public static Long getOrCopyNode(Long projectId, Integer sourceTreeType, Long nodeId, Integer targetTreeType) {
        List<AchievementMediaTreeDO> pathList = getNodePath(projectId, sourceTreeType, nodeId);
        if (pathList == null) {
            log.error("源节点(projectId={}, sourceTreeType={}, nodeId={})不存在",
                    projectId, sourceTreeType, nodeId);
            return null;
        }

        if (!PROJECT_ID_ROOT.equals(pathList.get(0).getParentId())) {
            log.error("源节点(projectId={}, sourceTreeType={}, nodeId={}, topNodeId={})的根节点不存在",
                    projectId, sourceTreeType, nodeId, pathList.get(0).getParentId());
            return null;
        }

        List<AchievementMediaTreeDO> targetNodes = achievementMediaTreeMapper.selectListByProjectIdAndTreeType(projectId, targetTreeType);
        Map<Long, List<AchievementMediaTreeDO>> parentToChildrenMap = CollectionUtils.convertMultiMap(targetNodes, AchievementMediaTreeDO::getParentId);
        Long parentId = PROJECT_ID_ROOT;
        Integer index = 0;
        for (AchievementMediaTreeDO source : pathList) {
            List<AchievementMediaTreeDO> targets = parentToChildrenMap.get(parentId);
            if (CollUtil.isEmpty(targets)) {
                break;
            }

            AchievementMediaTreeDO target = null;
            for (AchievementMediaTreeDO node : targets) {
                if (node.getName().equalsIgnoreCase(source.getName())) {
                    target = node;
                    parentId = node.getId();
                    break;
                }
            }

            if (target == null) {
                break;
            }

            index++;
        }

        if (index >= pathList.size()) {
            return parentId;
        }

        for (; index < pathList.size(); index++) {
            AchievementMediaTreeDO source =  pathList.get(index);
            source.setId(null);
            source.setTreeType(targetTreeType);
            source.setSource(NS_PROJECT);
            source.setParentId(parentId);
            BaseDOUtils.clearOperateInfo(source);
            achievementMediaTreeMapper.insert(source);
            parentId = source.getId();
        }

        return parentId;
    }

    /**
     * 获取指定节点及其所有上级节点，从根节点开始
     *
     * @param projectId 项目id
     * @param treeType 目录类型
     * @param nodeId 节点id
     * @return 如果存在，则返回对应的节点列表；否则，返回null
     */
    private static List<AchievementMediaTreeDO> getNodePath(Long projectId, Integer treeType, Long nodeId) {
        List<AchievementMediaTreeDO> nodes = achievementMediaTreeMapper.selectListByProjectIdAndTreeType(projectId, treeType);
        Map<Long, AchievementMediaTreeDO> mapNode = CollectionUtils.convertMap(nodes, AchievementMediaTreeDO::getId);
        AchievementMediaTreeDO node = mapNode.get(nodeId);
        if (node == null) {
            return null;
        }

        List<AchievementMediaTreeDO> pathList = new ArrayList<>();
        do {
            pathList.add(node);
            node = mapNode.get(node.getParentId());
        } while (node != null);

        Collections.reverse(pathList);
        return pathList;
    }

    /**
     * 分页查询项目信息
     * 用于技术成果审查选择项目
     *
     * @param pageReqVO 分页查询条件
     * @return 返回满足条件的项目
     */
    public static PageResult<ProjectInfoRespVO> getProjectInfoPage(ProjectInfoPageReqVO pageReqVO) {
        // 构建查询条件
        LambdaQueryWrapper<ProjectStartInfoDo> queryWrapper = new LambdaQueryWrapperX<ProjectStartInfoDo>()
                        .likeIfPresent(ProjectStartInfoDo::getProjectName, pageReqVO.getProjectName())
                        .likeIfPresent(ProjectStartInfoDo::getContractName, pageReqVO.getContractName())
                        .likeIfPresent(ProjectStartInfoDo::getContractNumber, pageReqVO.getContractNumber())
                        .eqIfPresent(ProjectStartInfoDo::getIsMajorProject, pageReqVO.getIsMajorProject())
                        .eq(ProjectStartInfoDo::getProcessStatus, PROCESS_PASSED)
                        .likeRight(StrUtil.isNotBlank(pageReqVO.getProjectCategory()), ProjectStartInfoDo::getProjectCategory, pageReqVO.getProjectCategory())
                        .select(ProjectStartInfoDo::getId, ProjectStartInfoDo::getProjectName, ProjectStartInfoDo::getClientName, ProjectStartInfoDo::getProjectUnit,
                                ProjectStartInfoDo::getProjectCategory, ProjectStartInfoDo::getIsMajorProject, ProjectStartInfoDo::getProjectStartTime,
                                ProjectStartInfoDo::getContractNumber, ProjectStartInfoDo::getContractName, ProjectStartInfoDo::getContractSignTime);
        if (pageReqVO.getListQuery()) {
            queryWrapper.orderByDesc(ProjectStartInfoDo::getProjectStartTime);
        } else {
            queryWrapper.orderByAsc(ProjectStartInfoDo::getProjectName)
                    .orderByDesc(ProjectStartInfoDo::getId);
        }

        // 执行分页查询
        IPage<ProjectStartInfoDo> mpPage = MyBatisUtils.buildPage(pageReqVO);
        IPage<ProjectStartInfoDo> pageResult = projectStartInfoMapper.selectPage(mpPage, queryWrapper);

        // 转换为 PageResult
        PageResult<ProjectStartInfoDo> pageResultTemp = new PageResult<>(pageResult.getRecords(), pageResult.getTotal());
        PageResult<ProjectInfoRespVO> respPageResult = new PageResult<>();
        respPageResult.setTotal(pageResultTemp.getTotal());
        respPageResult.setList(pageResultTemp.getList().stream()
                .map(x -> convert(x))
                .collect(Collectors.toList()));

        return respPageResult;
    }

    /**
     * 截取项目大类
     *
     * @param category 项目分类
     * @return 如果不为空，返回项目大类；否则，返回null
     */
    public static String getMajorCategory(String category) {
        if (StrUtil.isBlank(category)) {
            return null;
        }

        List<String> parts = StrUtil.split(category.trim(), CATEGORY_SPLITTER);
        if (parts.isEmpty()) {
            return null;
        }

        String first = parts.get(0).trim();
        return StrUtil.isBlank(first) ? null : first;
    }

    private static ProjectInfoRespVO convert(ProjectStartInfoDo info) {
        ProjectInfoRespVO vo = new ProjectInfoRespVO();
        vo.setProjectId(info.getId());
        vo.setProjectName(info.getProjectName());
        vo.setClientName(info.getClientName());
        if (StrUtil.isNotBlank(info.getProjectUnit())) {
            setDeptFromJson(vo, info.getProjectUnit());
        } else {
            setDeptFromJson(vo, info.getProductionUnit());
        }
        vo.setProjectCategory(getMajorCategory(info.getProjectCategory()));
        vo.setIsMajorProject(convertIsMajorProject(info.getIsMajorProject()));
        vo.setProjectStartTime(info.getProjectStartTime());
        vo.setContractName(info.getContractName());
        vo.setContractNumber(info.getContractNumber());
        vo.setContractSignTime(info.getContractSignTime());
        return vo;
    }

    private static void setDeptFromJson(ProjectInfoRespVO vo, String json) {
        if (StrUtil.isNotBlank(json)) {
            try {
                // 尝试解析为JSON数组
                JSONArray jsonArray = JSON.parseArray(json);
                if (jsonArray != null && !jsonArray.isEmpty()) {
                    // 如果是JSON数组，提取第一个元素的id和name
                    JSONObject firstItem = jsonArray.getJSONObject(0);
                    if (firstItem != null) {
                        vo.setProjectDept(firstItem.getString("name"));
                        vo.setProjectDeptId(firstItem.getLong("id"));
                    }
                }
            } catch (Exception e) {
                // 如果不是JSON格式，直接赋值给projectDept
                vo.setProjectDept(json);
            }
        }
    }

    private static int convertIsMajorProject(String isMajor) {
        return ObjectUtils.equalsAny(isMajor, "是", "0") ? 0 : 1;
    }
}
