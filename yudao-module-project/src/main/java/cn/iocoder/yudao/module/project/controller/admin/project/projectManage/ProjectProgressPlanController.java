package cn.iocoder.yudao.module.project.controller.admin.project.projectManage;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanPageReqVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectProgressPlanVo;
import cn.iocoder.yudao.module.project.service.ProjectProgressPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@Tag(name = "管理后台 - 项目进度计划")
@RestController
@RequestMapping("/project/progress-plan")
@Validated
@Slf4j
public class ProjectProgressPlanController {

    @Resource
    private ProjectProgressPlanService projectProgressPlanService;

    @PostMapping("/delete")
    @Operation(summary = "删除项目进度计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('project:progress-plan:delete')")
    public CommonResult<Boolean> deleteProjectProgressPlan(@RequestParam("id") Long id) {
        return projectProgressPlanService.deleteProjectProgressPlan(id);
    }

    @PostMapping("/list-by-project-id")
    @Operation(summary = "获得项目进度计划列表（通过项目ID）")
    @Parameter(name = "projectId", description = "项目ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:query')")
    public CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanByProjectId(@RequestParam("projectId") Long projectId) {
        return projectProgressPlanService.getProjectProgressPlanByProjectId(projectId);
    }

    @PostMapping("/create")
    @Operation(summary = "创建项目进度计划")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:create')")
    public CommonResult<Long> createProjectProgressPlan(@Valid @RequestBody ProjectProgressPlanVo vo) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        return projectProgressPlanService.createProjectProgressPlan(loginUser, vo);
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目进度计划")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:update')")
    public CommonResult<Boolean> updateProjectProgressPlan(@Valid @RequestBody ProjectProgressPlanVo vo) {
        return projectProgressPlanService.updateProjectProgressPlan(vo);
    }

    @PostMapping("/page")
    @Operation(summary = "获得项目进度计划分页列表")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:query')")
    public CommonResult<PageResult<ProjectProgressPlanVo>> getProjectProgressPlanPageList(@Valid ProjectProgressPlanPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        return projectProgressPlanService.getProjectProgressPlanPageList(loginUser, pageReqVO);
    }

    @PostMapping("/get")
    @Operation(summary = "获得项目进度计划详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:query')")
    public CommonResult<ProjectProgressPlanVo> getProjectProgressPlan(@RequestParam("id") Long id) {
        return projectProgressPlanService.getProjectProgressPlan(id);
    }

    @PostMapping("/tree-by-project-id")
    @Operation(summary = "获得项目进度计划树形结构（通过项目ID）")
    @Parameter(name = "projectId", description = "项目ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:progress-plan:query')")
    public CommonResult<List<ProjectProgressPlanVo>> getProjectProgressPlanTreeByProjectId(@RequestBody Map<String, Long> params) {
        Long projectId = params.get("projectId");
        return projectProgressPlanService.getProjectProgressPlanTreeByProjectId(projectId);
    }

}
