package cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateRespVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateDO;
import cn.iocoder.yudao.module.system.service.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 质量安全目录模板")
@RestController
@RequestMapping("/system/safety-project-video-catalogue-template")
@Validated
public class SafetyProjectVideoCatalogueTemplateController {

    @Resource
    private SafetyProjectVideoCatalogueTemplateService templateService;

    @PostMapping("/create")
    @Operation(summary = "新增目录模板")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:create')")
    public CommonResult<Long> create(@Valid @RequestBody SafetyProjectVideoCatalogueTemplateSaveReqVO createReqVO) {
        return success(templateService.createSafetyProjectVideoCatalogueTemplate(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "修改目录模板")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody SafetyProjectVideoCatalogueTemplateSaveReqVO updateReqVO) {
        templateService.updateSafetyProjectVideoCatalogueTemplate(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Parameter(name = "id", description = "编号", required = true)
    @Operation(summary = "删除目录模板")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        templateService.deleteSafetyProjectVideoCatalogueTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Parameter(name = "id", description = "编号", required = true)
    @Operation(summary = "查询目录模板详情")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:query')")
    public CommonResult<SafetyProjectVideoCatalogueTemplateRespVO> get(@RequestParam("id") Long id) {
        SafetyProjectVideoCatalogueTemplateDO node = templateService.getSafetyProjectVideoCatalogueTemplate(id);
        return success(BeanUtils.toBean(node, SafetyProjectVideoCatalogueTemplateRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获取目录模板列表")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:query')")
    public CommonResult<List<SafetyProjectVideoCatalogueTemplateRespVO>> getList(SafetyProjectVideoCatalogueTemplateListReqVO reqVO) {
        return success(templateService.getSafetyProjectVideoCatalogueTemplateList(reqVO));
    }

    @PostMapping("/page")
    @Operation(summary = "分页查询目录模板")
    @PreAuthorize("@ss.hasPermission('system:safety-project-video-catalogue-template:query')")
    public CommonResult<PageResult<SafetyProjectVideoCatalogueTemplateDO>> getPage(SafetyProjectVideoCatalogueTemplateListReqVO reqVO) {
        return success(templateService.getSafetyProjectVideoCatalogueTemplatePage(reqVO));
    }

    @PostMapping("/tree-by-category")
    @Parameter(name = "category", description = "项目类型", required = true)
    @Operation(summary = "按项目类型（一级菜单 name LIKE）匹配整棵树")
    public CommonResult<List<SafetyProjectVideoCatalogueTemplateRespVO>> getTreeByCategory(@RequestParam("category") String category) {
        return success(templateService.getTreeByProjectCategory(category));
    }

    @GetMapping("/tree-by-type")
    @Parameter(name = "type", description = "一级菜单 type", required = true)
    @Operation(summary = "按 type 精确匹配整棵树")
    public CommonResult<List<SafetyProjectVideoCatalogueTemplateRespVO>> getTreeByType(@RequestParam("type") String type) {
        return success(templateService.getTreeByType(type));
    }

}
