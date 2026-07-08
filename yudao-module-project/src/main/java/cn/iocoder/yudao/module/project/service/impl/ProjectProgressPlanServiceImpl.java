package cn.iocoder.yudao.module.project.service.impl;

import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanPageReqVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanVo;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectProgressPlanDo;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectProgressPlanMapper;
import cn.iocoder.yudao.module.project.service.ProjectProgressPlanService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Service
public class ProjectProgressPlanServiceImpl implements ProjectProgressPlanService {

    @Resource
    private ProjectProgressPlanMapper projectProgressPlanMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Long> createProjectProgressPlan(LoginUser loginUser, @Valid ProjectProgressPlanVo createReqVO) {
        ProjectProgressPlanDo entity = BeanUtils.toBean(createReqVO, ProjectProgressPlanDo.class);
        entity.setUserId(loginUser.getId());
        entity.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());

        projectProgressPlanMapper.insert(entity);
        return success(entity.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> updateProjectProgressPlan(@Valid ProjectProgressPlanVo updateReqVO) {
        ProjectProgressPlanDo updateObj = BeanUtils.toBean(updateReqVO, ProjectProgressPlanDo.class);
        projectProgressPlanMapper.updateById(updateObj);
        return success(true);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> deleteProjectProgressPlan(Long id) {
        projectProgressPlanMapper.deleteById(id);
        return success(true);
    }

    @Override
    public CommonResult<ProjectProgressPlanVo> getProjectProgressPlan(Long id) {
        ProjectProgressPlanDo entity = projectProgressPlanMapper.selectById(id);
        if (entity == null) {
            return CommonResult.error(GlobalErrorCodeConstants.NOT_FOUND.getCode(), "项目进度计划不存在");
        }
        return success(BeanUtils.toBean(entity, ProjectProgressPlanVo.class));
    }

    @Override
    public CommonResult<PageResult<ProjectProgressPlanVo>> getProjectProgressPlanPageList(LoginUser loginUser, @Valid ProjectProgressPlanPageReqVO pageReqVO) {
        LambdaQueryWrapperX<ProjectProgressPlanDo> queryWrapper = new LambdaQueryWrapperX<ProjectProgressPlanDo>()
                .eqIfPresent(ProjectProgressPlanDo::getProjectId, pageReqVO.getProjectId())
                .eqIfPresent(ProjectProgressPlanDo::getNodeLevel, pageReqVO.getNodeLevel())
                .eqIfPresent(ProjectProgressPlanDo::getStatus, pageReqVO.getStatus())
                .likeIfPresent(ProjectProgressPlanDo::getLabel, pageReqVO.getLabel())
                .likeIfPresent(ProjectProgressPlanDo::getDetailTask, pageReqVO.getDetailTask())
                .likeIfPresent(ProjectProgressPlanDo::getExecutor, pageReqVO.getExecutor())
                .betweenIfPresent(ProjectProgressPlanDo::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(ProjectProgressPlanDo::getUpdateTime);

        Page<ProjectProgressPlanDo> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<ProjectProgressPlanDo> resultPage = projectProgressPlanMapper.selectPage(page, queryWrapper);

        return success(new PageResult<>(
                BeanUtils.toBean(resultPage.getRecords(), ProjectProgressPlanVo.class),
                resultPage.getTotal()
        ));
    }

    @Override
    public CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanByProjectId(Long projectId) {
        LambdaQueryWrapperX<ProjectProgressPlanDo> queryWrapper = new LambdaQueryWrapperX<ProjectProgressPlanDo>()
                .eq(ProjectProgressPlanDo::getProjectId, projectId)
                .orderByDesc(ProjectProgressPlanDo::getUpdateTime);

        List<ProjectProgressPlanDo> resultList = projectProgressPlanMapper.selectList(queryWrapper);
        if (resultList == null) {
            return success(Collections.emptyList());
        }
        return success(BeanUtils.toBean(resultList, ProjectProgressPlanVo.class));
    }

    @Override
    public CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanTreeByProjectId(Long projectId) {
        List<ProjectProgressPlanDo> allPlans = projectProgressPlanMapper.selectList(
                new LambdaQueryWrapperX<ProjectProgressPlanDo>()
                        .eq(ProjectProgressPlanDo::getProjectId, projectId)
                        .orderByAsc(ProjectProgressPlanDo::getNodeLevel)
                        .orderByAsc(ProjectProgressPlanDo::getId)
        );

        if (allPlans == null || allPlans.isEmpty()) {
            return success(Collections.emptyList());
        }

        List<ProjectProgressPlanVo> voList = BeanUtils.toBean(allPlans, ProjectProgressPlanVo.class);

        List<ProjectProgressPlanVo> treeRoots = voList.stream()
                .filter(plan -> plan.getParentId() == null || plan.getParentId() == 0)
                .collect(Collectors.toList());

        treeRoots.forEach(root -> {
            @SuppressWarnings("unchecked")
            List<ProjectProgressPlanVo> children = (List<ProjectProgressPlanVo>) (List<?>) voList.stream()
                    .filter(plan -> plan.getParentId() != null && plan.getParentId().equals(root.getId()))
                    .collect(Collectors.toList());
            root.setChildren(children);
        });

        return success(treeRoots);
    }

}
