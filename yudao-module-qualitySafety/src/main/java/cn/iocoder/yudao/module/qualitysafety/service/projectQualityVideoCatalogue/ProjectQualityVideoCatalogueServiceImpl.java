package cn.iocoder.yudao.module.qualitysafety.service.projectQualityVideoCatalogue;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCataloguePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile.ProjectMediaFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile.QualitySafetyFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectMediaFile.ProjectMediaFileMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile.QualitySafetyFileMapper;
import cn.iocoder.yudao.module.system.enums.permission.MenuTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.system.dal.dataobject.permission.MenuDO.ID_ROOT;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Slf4j
@Service
public class ProjectQualityVideoCatalogueServiceImpl implements ProjectQualityVideoCatalogueService {

    @Resource
    private ProjectQualityVideoCatalogueMapper projectQualityVideoCatalogueMapper;

    @Resource
    private QualitySafetyFileMapper qualitySafetyFileMapper;
    @Resource
    private ProjectMediaFileMapper projectMediaFileMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProjectQualityVideoCatalogue(ProjectQualityVideoCatalogueSaveReqVO createReqVO) {
        // 校验父菜单存在
        validateParentMenu(createReqVO.getParentId(), null);
        // 校验菜单（自己）
        validateMenu(createReqVO.getParentId(), createReqVO.getName(), null);
        // 插入数据库
        ProjectQualityVideoCatalogueDO bean = BeanUtils.toBean(createReqVO, ProjectQualityVideoCatalogueDO.class);
        projectQualityVideoCatalogueMapper.insert(bean);
        return bean.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long submitProjectQualityVideoCatalogue(ProjectQualityVideoCatalogueSaveReqVO submitReqVO) {
        ProjectQualityVideoCatalogueDO bean = BeanUtils.toBean(submitReqVO, ProjectQualityVideoCatalogueDO.class);
        bean.setParentId(0L);
        projectQualityVideoCatalogueMapper.insert(bean);
        return bean.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> updateProjectQualityVideoCatalogue(ProjectQualityVideoCatalogueSaveReqVO updateReqVO) {
        // 校验更新的菜单是否存在
        if (projectQualityVideoCatalogueMapper.selectById(updateReqVO.getId()) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // 校验父菜单存在
        validateParentMenu(updateReqVO.getParentId(), updateReqVO.getId());
        // 校验菜单（自己）
        validateMenu(updateReqVO.getParentId(), updateReqVO.getName(), updateReqVO.getId());

        // 更新到数据库
        ProjectQualityVideoCatalogueDO updateObj = BeanUtils.toBean(updateReqVO, ProjectQualityVideoCatalogueDO.class);
        projectQualityVideoCatalogueMapper.updateById(updateObj);
        return CommonResult.success("修改成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProjectQualityVideoCatalogue(Long id) {
        // 校验是否还有子菜单
        Long count = projectQualityVideoCatalogueMapper.selectCount(new LambdaQueryWrapper<ProjectQualityVideoCatalogueDO>()
                .eq(ProjectQualityVideoCatalogueDO::getParentId, id)
        );
        if (count > 0) {
            throw exception(MENU_EXISTS_CHILDREN);
        }
        // 校验删除的菜单是否存在
        ProjectQualityVideoCatalogueDO bean = projectQualityVideoCatalogueMapper.selectById(id);
        if (bean == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        if ("0".equals(bean.getDeleteStatus())) {
            throw exception(MENU_VIDEO_NOT_DELETE);
        }
        Set<Long> condition = getMenuCondition(bean.getId());
        List<QualitySafetyFileDO> qualitySafetyFileDOS = qualitySafetyFileMapper.selectList(new LambdaQueryWrapper<QualitySafetyFileDO>()
                .in(QualitySafetyFileDO::getDirectoryId, condition)
        );
        if (ObjectUtils.isNotEmpty(qualitySafetyFileDOS)) {
            throw exception(MENU_HAS_DATA_NOT_DELETE);
        }
        List<ProjectMediaFileDO> projectMediaFileDOS = projectMediaFileMapper.selectList(new LambdaQueryWrapper<ProjectMediaFileDO>()
                .in(ProjectMediaFileDO::getDirectoryId, condition)
        );
        if (ObjectUtils.isNotEmpty(projectMediaFileDOS)) {
            throw exception(MENU_HAS_DATA_NOT_DELETE);
        }
        // 标记删除
        projectQualityVideoCatalogueMapper.deleteById(id);
    }

    @Override
    public ProjectQualityVideoCatalogueRespVO getProjectQualityVideoCatalogue(Long id) {
        ProjectQualityVideoCatalogueDO bean = projectQualityVideoCatalogueMapper.selectById(id);
        return BeanUtils.toBean(bean, ProjectQualityVideoCatalogueRespVO.class);
    }

    @Override
    public PageResult<ProjectQualityVideoCatalogueRespVO> selectProjectQualityVideoCataloguePage(ProjectQualityVideoCataloguePageReqVO pageReqVO) {
        LambdaQueryWrapper<ProjectQualityVideoCatalogueDO> queryWrapper = new LambdaQueryWrapper<>();
        if (pageReqVO.getProjectId() != null) {
            queryWrapper.eq(ProjectQualityVideoCatalogueDO::getProjectId, pageReqVO.getProjectId());
        }
        if (StringUtils.isNotEmpty(pageReqVO.getDictType())) {
            queryWrapper.eq(ProjectQualityVideoCatalogueDO::getDictType, pageReqVO.getDictType());
        }
        if (StringUtils.isNotEmpty(pageReqVO.getName())) {
            queryWrapper.like(ProjectQualityVideoCatalogueDO::getName, pageReqVO.getName());
        }
        List<ProjectQualityVideoCatalogueDO> list = projectQualityVideoCatalogueMapper.selectList(queryWrapper);
        list.sort(Comparator.comparing(ProjectQualityVideoCatalogueDO::getSort));
        List<ProjectQualityVideoCatalogueRespVO> voList = BeanUtils.toBean(list, ProjectQualityVideoCatalogueRespVO.class);
        return new PageResult<>(voList, (long) list.size());
    }


    /**
     * 校验父菜单是否合法
     * <p>
     * 1. 不能设置自己为父菜单
     * 2. 父菜单不存在
     * 3. 父菜单必须是 {@link MenuTypeEnum#MENU} 菜单类型
     *
     * @param parentId 父菜单编号
     * @param childId  当前菜单编号
     */
    @VisibleForTesting
    void validateParentMenu(Long parentId, Long childId) {
        if (parentId == null || ID_ROOT.equals(parentId)) {
            return;
        }
        // 不能设置自己为父菜单
        if (parentId.equals(childId)) {
            throw exception(MENU_PARENT_ERROR);
        }
        ProjectQualityVideoCatalogueDO menu = projectQualityVideoCatalogueMapper.selectById(parentId);
        // 父菜单不存在
        if (menu == null) {
            throw exception(MENU_PARENT_NOT_EXISTS);
        }
    }

    /**
     * 校验菜单是否合法
     * <p>
     * 1. 校验相同父菜单编号下，是否存在相同的菜单名
     *
     * @param name     菜单名字
     * @param parentId 父菜单编号
     * @param id       菜单编号
     */
    @VisibleForTesting
    void validateMenu(Long parentId, String name, Long id) {
        ProjectQualityVideoCatalogueDO menu = projectQualityVideoCatalogueMapper.selectOne(new LambdaQueryWrapper<ProjectQualityVideoCatalogueDO>()
                .eq(ProjectQualityVideoCatalogueDO::getParentId, parentId)
                .eq(ProjectQualityVideoCatalogueDO::getName, name)
        );
        if (menu == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的菜单
        if (id == null) {
            throw exception(MENU_NAME_DUPLICATE);
        }
        if (!menu.getId().equals(id)) {
            throw exception(MENU_NAME_DUPLICATE);
        }
    }

    private Set<Long> getMenuCondition(Long directoryId) {
        if (directoryId == null) {
            return Collections.emptySet();
        }
        Set<Long> directoryIds = convertSet(getChildMenuList(Collections.singleton(directoryId)), ProjectQualityVideoCatalogueDO::getId);
        directoryIds.add(directoryId); // 包括自身
        return directoryIds;
    }

    public List<ProjectQualityVideoCatalogueDO> getChildMenuList(Collection<Long> ids) {
        List<ProjectQualityVideoCatalogueDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = ids;
        for (int i = 0; i < Short.MAX_VALUE; i++) { // 使用 Short.MAX_VALUE 避免 bug 场景下，存在死循环
            // 查询当前层，所有的子部门
            List<ProjectQualityVideoCatalogueDO> categories = projectQualityVideoCatalogueMapper
                    .selectList(ProjectQualityVideoCatalogueDO::getParentId, parentIds);
            // 1. 如果没有子部门，则结束遍历
            if (CollUtil.isEmpty(categories)) {
                break;
            }
            // 2. 如果有子部门，继续遍历
            children.addAll(categories);
            parentIds = convertSet(categories, ProjectQualityVideoCatalogueDO::getId);
        }
        return children;
    }
}
