package cn.iocoder.yudao.module.project.controller.admin.project.projectStart;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoPageReqVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoVo;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoWithProgressPlansSubmitVO;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectStartInfoWithProgressPlansVO;
import cn.iocoder.yudao.module.project.service.ProjectStartInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUser;

@Tag(name = "管理后台 - 项目启动信息")
@RestController
@RequestMapping("/project/start-info")
@Validated
@Slf4j
public class ProjectStartInfoController {

    @Resource
    private ProjectStartInfoService projectStartInfoService;

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目启动信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('project:start-info:delete')")
    public CommonResult<Boolean> deleteProjectStartInfo(@RequestParam("id") Long id) {
        return projectStartInfoService.deleteProjectStartInfo(id);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目启动信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:start-info:query')")
    public CommonResult<ProjectStartInfoVo> getProjectStartInfo(@RequestParam("id") Long id) {
        return projectStartInfoService.getProjectStartInfo(id);
    }

    @GetMapping("/get-by-bpm-id")
    @Operation(summary = "根据BPM流程ID获得项目启动信息")
    @Parameter(name = "processInstanceId", description = "流程实例ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:start-info:query')")
    public CommonResult<ProjectStartInfoVo> getProjectStartInfoByBpmId(@RequestParam("processInstanceId") String processInstanceId) {
        return projectStartInfoService.getProjectStartInfoByBpmId(processInstanceId);
    }

    @GetMapping("/get-with-progress-plans")
    @Operation(summary = "获得项目启动信息（包含进度计划）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('project:start-info:query')")
    public CommonResult<ProjectStartInfoWithProgressPlansVO> getProjectStartInfoWithProgressPlans(@RequestParam("id") Long id) {
        return projectStartInfoService.getProjectStartInfoWithProgressPlans(getLoginUser(), id);
    }

    @PostMapping("/page")
    @Operation(summary = "获得项目启动信息分页列表")
    @PreAuthorize("@ss.hasPermission('project:start-info:query')")
    public CommonResult<PageResult<ProjectStartInfoVo>> getProjectStartInfoPageList(@Valid @RequestBody ProjectStartInfoPageReqVO pageReqVO) {
        return projectStartInfoService.getProjectStartInfoPageList(getLoginUser(), pageReqVO);
    }

    @PostMapping("/create-with-progress-plans")
    @Operation(summary = "创建项目启动信息并包含进度计划")
    @PreAuthorize("@ss.hasPermission('project:start-info:create')")
    public CommonResult<Long> createProjectWithProgressPlans(@Valid @RequestBody ProjectStartInfoWithProgressPlansVO createReqVO) {
        return projectStartInfoService.createProjectWithProgressPlans(getLoginUser(), createReqVO);
    }

    @PutMapping("/update-with-progress-plans")
    @Operation(summary = "更新项目启动信息并包含进度计划")
    @PreAuthorize("@ss.hasPermission('project:start-info:update')")
    public CommonResult<Boolean> updateProjectWithProgressPlans(@Valid @RequestBody ProjectStartInfoWithProgressPlansVO updateReqVO) {
        return projectStartInfoService.updateProjectWithProgressPlans(updateReqVO);
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交项目启动信息审批")
    @PreAuthorize("@ss.hasPermission('project:start-info:create')")
    public CommonResult<String> submitProjectForApproval(@Valid @RequestBody ProjectStartInfoWithProgressPlansSubmitVO submitReqVO) {
        // TODO: 调用 BPM 流程引擎发起审批 (提交审批解耦，业务代码回归业务模块)
        return projectStartInfoService.submitProjectForApproval(getLoginUser(), submitReqVO);
    }

}
