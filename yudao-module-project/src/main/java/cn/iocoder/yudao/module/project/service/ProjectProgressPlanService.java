package cn.iocoder.yudao.module.project.service;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanPageReqVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanVo;

import javax.validation.Valid;
import java.util.List;

public interface ProjectProgressPlanService {

    CommonResult<Long> createProjectProgressPlan(LoginUser loginUser, @Valid ProjectProgressPlanVo createReqVO);

    CommonResult<Boolean> updateProjectProgressPlan(@Valid ProjectProgressPlanVo updateReqVO);

    CommonResult<Boolean> deleteProjectProgressPlan(Long id);

    CommonResult<ProjectProgressPlanVo> getProjectProgressPlan(Long id);

    CommonResult<PageResult<ProjectProgressPlanVo>> getProjectProgressPlanPageList(LoginUser loginUser, @Valid ProjectProgressPlanPageReqVO pageReqVO);

    CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanByProjectId(Long projectId);

    CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanTreeByProjectId(Long projectId);

}
