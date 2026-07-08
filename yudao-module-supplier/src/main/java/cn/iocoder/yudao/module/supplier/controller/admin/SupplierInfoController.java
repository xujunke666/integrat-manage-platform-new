package cn.iocoder.yudao.module.supplier.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoPageReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.service.SupplierInfoService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

@Tag(name = "管理后台 - 供应商信息")
@RestController
@RequestMapping("/supplier/info")
public class SupplierInfoController {

    @Resource
    private SupplierInfoService supplierInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建供应商")
    @PreAuthorize("@ss.hasPermission('supplier:info:create')")
    public CommonResult<Long> createInfo(@RequestBody SupplierInfoSaveReqVO createReqVO) {
        return success(supplierInfoService.createInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新供应商")
    @PreAuthorize("@ss.hasPermission('supplier:info:update')")
    public CommonResult<Boolean> updateInfo(@RequestBody SupplierInfoSaveReqVO updateReqVO) {
        supplierInfoService.updateInfo(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除供应商")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('supplier:info:delete')")
    public CommonResult<Boolean> deleteInfo(@RequestParam("id") Long id) {
        supplierInfoService.deleteInfo(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除供应商")
    @PreAuthorize("@ss.hasPermission('supplier:info:delete')")
    public CommonResult<Boolean> deleteInfoList(@RequestParam("ids") List<Long> ids) {
        supplierInfoService.deleteInfoListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得供应商信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('supplier:info:query')")
    public CommonResult<SupplierInfoRespVO> getInfo(@RequestParam("id") Long id) {
        return success(supplierInfoService.getInfo(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得供应商信息分页")
    @PreAuthorize("@ss.hasPermission('supplier:info:query')")
    public CommonResult<PageResult<SupplierInfoRespVO>> getInfoPage(SupplierInfoPageReqVO pageReqVO) {
        PageResult<SupplierInfoRespVO> pageResult = supplierInfoService.getInfoPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出供应商信息 Excel")
    @PreAuthorize("@ss.hasPermission('supplier:info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInfoExcel(SupplierInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SupplierInfoRespVO> list = supplierInfoService.getInfoPage(pageReqVO).getList();
        ExcelUtils.write(response, "供应商信息.xls", "数据", SupplierInfoRespVO.class,
                list);
    }

}