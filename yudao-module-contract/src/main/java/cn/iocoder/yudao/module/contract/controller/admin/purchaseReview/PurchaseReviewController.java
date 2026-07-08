package cn.iocoder.yudao.module.contract.controller.admin.purchaseReview;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;
import cn.iocoder.yudao.module.contract.service.purchaseReview.PurchaseReviewService;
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
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUser;

@Tag(name = "管理后台 - 采购评审")
@RestController
@RequestMapping("/contract/vehicle-purchase-review")
@Validated
public class PurchaseReviewController {

    @Resource
    private PurchaseReviewService vehiclePurchaseReviewService;

    @PostMapping("/create")
    @Operation(summary = "创建采购评审")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:create')")
    public CommonResult<Long> createVehiclePurchaseReview(@Valid @RequestBody PurchaseReviewSaveReqVO createReqVO) {
        return success(vehiclePurchaseReviewService.createVehiclePurchaseReview(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新采购评审")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:update')")
    public CommonResult<Boolean> updateVehiclePurchaseReview(@Valid @RequestBody PurchaseReviewSaveReqVO updateReqVO) {
        vehiclePurchaseReviewService.updateVehiclePurchaseReview(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除采购评审")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:delete')")
    public CommonResult<Boolean> deleteVehiclePurchaseReview(@RequestParam("id") Long id) {
        vehiclePurchaseReviewService.deleteVehiclePurchaseReview(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除采购评审")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:delete')")
    public CommonResult<Boolean> deleteVehiclePurchaseReviewList(@RequestParam("ids") List<Long> ids) {
        vehiclePurchaseReviewService.deleteVehiclePurchaseReviewListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采购评审")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:query')")
    public CommonResult<PurchaseReviewRespVO> getVehiclePurchaseReview(@RequestParam("id") Long id) {
        PurchaseReviewDO vehiclePurchaseReview = vehiclePurchaseReviewService.getVehiclePurchaseReview(id);
        return success(BeanUtils.toBean(vehiclePurchaseReview, PurchaseReviewRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采购评审分页")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:query')")
    public CommonResult<PageResult<PurchaseReviewRespVO>> getVehiclePurchaseReviewPage(@Valid PurchaseReviewPageReqVO pageReqVO) {
        PageResult<PurchaseReviewDO> pageResult = vehiclePurchaseReviewService.getVehiclePurchaseReviewPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PurchaseReviewRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出采购评审 Excel")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVehiclePurchaseReviewExcel(@Valid PurchaseReviewPageReqVO pageReqVO,
                                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PurchaseReviewDO> list = vehiclePurchaseReviewService.getVehiclePurchaseReviewPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "采购评审.xls", "数据", PurchaseReviewRespVO.class,
                BeanUtils.toBean(list, PurchaseReviewRespVO.class));
    }

    @PostMapping("/submitPurchaseReviewForApproval")
    @Operation(summary = "提交审批-采购评审")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-purchase-review:submitPurchaseReviewForApproval')")
    public CommonResult<String> submitPurchaseReviewForApproval(@Valid @RequestBody PurchaseReviewSaveReqVO vehiclePurchaseReviewVo) {
        return vehiclePurchaseReviewService.submitVehiclePurchaseReviewForApproval(getLoginUser(), vehiclePurchaseReviewVo);
    }

}
