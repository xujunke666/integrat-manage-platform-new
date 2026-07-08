package cn.iocoder.yudao.module.project.service;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoPageReqVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoVo;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoWithProgressPlansSubmitVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoWithProgressPlansVO;

import javax.validation.Valid;

public interface ProjectStartInfoService {

    CommonResult<Long> createProjectStartInfo(LoginUser loginUser, @Valid ProjectStartInfoVo createReqVO);

    CommonResult<Boolean> updateProjectStartInfo(@Valid ProjectStartInfoVo updateReqVO);

    CommonResult<Boolean> deleteProjectStartInfo(Long id);

    CommonResult<ProjectStartInfoVo> getProjectStartInfo(Long id);

    CommonResult<ProjectStartInfoVo> getProjectStartInfoByBpmId(String processInstanceId);

    CommonResult<PageResult<ProjectStartInfoVo>> getProjectStartInfoPageList(LoginUser loginUser, @Valid ProjectStartInfoPageReqVO pageReqVO);

    CommonResult<Long> createProjectWithProgressPlans(LoginUser loginUser, @Valid ProjectStartInfoWithProgressPlansVO createReqVO);

    CommonResult<Boolean> updateProjectWithProgressPlans(@Valid ProjectStartInfoWithProgressPlansVO updateReqVO);

    CommonResult<ProjectStartInfoWithProgressPlansVO> getProjectStartInfoWithProgressPlans(LoginUser loginUser, Long id);

    Integer updateStatusByProcessInstanceId(String processInstanceId, String status);

    CommonResult<String> submitProjectForApproval(LoginUser loginUser, @Valid ProjectStartInfoWithProgressPlansSubmitVO submitReqVO);
}
