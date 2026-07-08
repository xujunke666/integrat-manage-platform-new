package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.service.projectMediaFile.ProjectMediaFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 影像资料")
@RestController
@RequestMapping("/qualitySafety/project-media-file")
@Validated
public class ProjectMediaFileController {

    @Resource
    private ProjectMediaFileService projectMediaFileService;

    @PostMapping("/page")
    @Operation(summary = "获得影像资料分页")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectMediaFile:get')")
    public CommonResult<PageResult<ProjectMediaFileRespVO>> page(@Valid @RequestBody ProjectMediaFilePageReqVO pageReqVO) {
        return success(projectMediaFileService.selectProjectMediaFilePage(pageReqVO));
    }

    @PostMapping("/get")
    @Operation(summary = "获得影像资料详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectMediaFile:get')")
    public CommonResult<ProjectMediaFileRespVO> get(@RequestParam("id") Long id) {
        return success(projectMediaFileService.getProjectMediaFile(id));
    }

    @PostMapping("/create")
    @Operation(summary = "创建影像资料")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectMediaFile:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProjectMediaFileSaveReqVO createReqVO) {
        return success(projectMediaFileService.createProjectMediaFile(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新影像资料")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectMediaFile:update')")
    public CommonResult<Long> update(@Valid @RequestBody ProjectMediaFileSaveReqVO updateReqVO) {
        return success(projectMediaFileService.updateProjectMediaFile(updateReqVO));
    }

    @PostMapping("/delete")
    @Operation(summary = "删除影像资料")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectMediaFile:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        projectMediaFileService.deleteProjectMediaFile(id);
        return success(true);
    }

}
