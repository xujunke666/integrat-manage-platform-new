package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCataloguePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.service.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 质量安全文件-目录")
@RestController
@RequestMapping("/qualitySafety/project-quality-video-catalogue")
@Validated
public class ProjectQualityVideoCatalogueController {

    @Resource
    private ProjectQualityVideoCatalogueService projectQualityVideoCatalogueService;

    @PostMapping("/page")
    @Operation(summary = "分页查询质量安全文件-目录")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:get')")
    public CommonResult<PageResult<ProjectQualityVideoCatalogueRespVO>> page(@Valid @RequestBody ProjectQualityVideoCataloguePageReqVO pageReqVO) {
        return success(projectQualityVideoCatalogueService.selectProjectQualityVideoCataloguePage(pageReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "新增质量安全文件-子目录")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProjectQualityVideoCatalogueSaveReqVO createReqVO) {
        return success(projectQualityVideoCatalogueService.createProjectQualityVideoCatalogue(createReqVO));
    }

    @PostMapping("/add")
    @Operation(summary = "新增质量安全文件-顶级目录")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:create')")
    public CommonResult<Long> submit(@Valid @RequestBody ProjectQualityVideoCatalogueSaveReqVO submitReqVO) {
        return success(projectQualityVideoCatalogueService.submitProjectQualityVideoCatalogue(submitReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改质量安全文件-目录")
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:update')")
    public CommonResult<?> update(@Valid @RequestBody ProjectQualityVideoCatalogueSaveReqVO updateReqVO) {
        return success(projectQualityVideoCatalogueService.updateProjectQualityVideoCatalogue(updateReqVO));
    }

    @PostMapping("/delete")
    @Operation(summary = "删除质量安全文件-目录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        projectQualityVideoCatalogueService.deleteProjectQualityVideoCatalogue(id);
        return success(true);
    }

    @PostMapping("/get")
    @Operation(summary = "查询质量安全文件-目录详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:projectQualityVideoCatalogue:get')")
    public CommonResult<ProjectQualityVideoCatalogueRespVO> get(@RequestParam("id") Long id) {
        return success(projectQualityVideoCatalogueService.getProjectQualityVideoCatalogue(id));
    }

}
