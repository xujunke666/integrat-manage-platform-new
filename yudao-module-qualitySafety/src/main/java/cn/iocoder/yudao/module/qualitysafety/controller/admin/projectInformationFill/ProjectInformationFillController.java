package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.service.projectInformationFill.ProjectInformationFillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 项目信息填报")
@RestController
@RequestMapping("/qualitySafety/project-information-fill")
@Validated
public class ProjectInformationFillController {

    @Resource
    private ProjectInformationFillService projectInformationFillService;

    @PostMapping("/create")
    @Operation(summary = "新增项目信息填报")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProjectInformationFillSaveReqVO createReqVO) {
        return success(projectInformationFillService.createProjectInformationFill(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "修改项目信息填报")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:update')")
    public CommonResult<?> update(@Valid @RequestBody ProjectInformationFillSaveReqVO updateReqVO) {
        return success(projectInformationFillService.updateProjectInformationFill(updateReqVO));
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目信息填报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:delete')")
    public CommonResult<?> delete(@RequestParam("id") Long id) {
        return success(projectInformationFillService.deleteProjectInformationFill(id));
    }

    @PostMapping("/get")
    @Operation(summary = "查询项目信息填报详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:get')")
    public CommonResult<ProjectInformationFillRespVO> get(@RequestParam("id") Long id) {
        return success(projectInformationFillService.getProjectInformationFill(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页查询项目信息填报")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:get')")
    public CommonResult<PageResult<ProjectInformationFillRespVO>> page(@Valid @RequestBody ProjectInformationFillPageReqVO pageReqVO) {
        return success(projectInformationFillService.selectProjectInformationFillPageList(pageReqVO));
    }

    @PostMapping("/get-by-bpm-id")
    @Operation(summary = "根据流程ID查询项目信息填报详情")
    @Parameter(name = "bpmId", description = "流程ID", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:get')")
    public CommonResult<ProjectInformationFillRespVO> getByBpmId(@RequestParam("bpmId") String bpmId,
                                                                 @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(projectInformationFillService.getProjectInformationFillByBpmId(bpmId,processInstanceId));
    }

    @PostMapping("/submit")
    @Operation(summary = "审批-项目信息填报")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectInformationFill:submit')")
    public CommonResult<?> submit(@Valid @RequestBody ProjectInformationFillSaveReqVO updateReqVO) {
        return success(projectInformationFillService.submitForApproval(updateReqVO));
    }

}
