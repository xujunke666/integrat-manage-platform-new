package cn.iocoder.yudao.module.contract.controller.admin.projectPurchase;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchasePageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseSaveReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseSubmitReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.service.projectPurchase.ProjectPurchaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 合同管理-评审列表")
@RestController
@RequestMapping("/contract/project-purchase")
@Validated
public class ProjectPurchaseController {

    @Resource
    private ProjectPurchaseService projectPurchaseService;

    @PostMapping("/create")
    @Operation(summary = "创建合同管理-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:create')")
    public CommonResult<Long> createProjectPurchase(@Valid @RequestBody ProjectPurchaseSaveReqVO createReqVO) {
        return success(projectPurchaseService.createProjectPurchase(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新合同管理-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:update')")
    public CommonResult<Boolean> updateProjectPurchase(@Valid @RequestBody ProjectPurchaseSaveReqVO updateReqVO) {
        projectPurchaseService.updateProjectPurchase(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除合同管理-评审列表")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:delete')")
    public CommonResult<?> deleteProjectPurchase(@RequestParam("id") Long id) {
        return projectPurchaseService.deleteProjectPurchase(id);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除合同管理-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:delete')")
    public CommonResult<Boolean> deleteProjectPurchaseList(@RequestParam("ids") List<Long> ids) {
        projectPurchaseService.deleteProjectPurchaseListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得合同管理-评审列表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:query')")
    public CommonResult<Object> getProjectPurchase(@RequestParam("id") Long id,
                                                   @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        Object projectPurchase = projectPurchaseService.getProjectPurchase(id,processInstanceId);
        return success(projectPurchase);
    }

    @GetMapping("/page")
    @Operation(summary = "获得合同管理-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:query')")
    public CommonResult<PageResult<ProjectPurchaseRespVO>> getProjectPurchasePage(@Valid ProjectPurchasePageReqVO pageReqVO) {
        PageResult<ProjectPurchaseDO> pageResult = projectPurchaseService.getProjectPurchasePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProjectPurchaseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出合同管理-评审列表 Excel")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectPurchaseExcel(@Valid ProjectPurchasePageReqVO pageReqVO,
                                           HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectPurchaseDO> list = projectPurchaseService.getProjectPurchasePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "合同管理-项目/采购评审.xls", "数据", ProjectPurchaseRespVO.class,
                BeanUtils.toBean(list, ProjectPurchaseRespVO.class));
    }

    @PostMapping("/selectProjectPurchaseDetailByBpmId")
    @Operation(summary = "根据表单类型ID查询对应表详情-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:query')")
    public CommonResult<?> selectProjectPurchaseDetailByBpmId(@RequestBody ProjectPurchaseRespVO projectPurchaseVo) {
        return projectPurchaseService.selectProjectPurchaseDetailByBpmId(projectPurchaseVo);
    }

    @PostMapping("/selectDistinctProjectName")
    @Operation(summary = "项目名称去重-评审列表")
    @PreAuthorize("@ss.hasPermission('contract:project-purchase:query')")
    public CommonResult<?> selectDistinctProjectName(@RequestBody ProjectPurchaseRespVO projectPurchaseVo) {
        return projectPurchaseService.selectDistinctProjectName(projectPurchaseVo);
    }

}
