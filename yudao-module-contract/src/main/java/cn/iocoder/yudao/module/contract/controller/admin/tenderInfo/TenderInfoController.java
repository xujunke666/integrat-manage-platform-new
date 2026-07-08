package cn.iocoder.yudao.module.contract.controller.admin.tenderInfo;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import cn.iocoder.yudao.module.contract.service.tenderInfo.TenderInfoService;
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

@Tag(name = "管理后台 - 招标/采购项目信息")
@RestController
@RequestMapping("/contract/vehicle-tender-info")
@Validated
public class TenderInfoController {

    @Resource
    private TenderInfoService vehicleTenderInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建招标/采购项目信息")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:create')")
    public CommonResult<Long> createVehicleTenderInfo(@Valid @RequestBody TenderInfoSaveReqVO createReqVO) {
        return success(vehicleTenderInfoService.createVehicleTenderInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新招标/采购项目信息")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:update')")
    public CommonResult<Boolean> updateVehicleTenderInfo(@Valid @RequestBody TenderInfoSaveReqVO updateReqVO) {
        vehicleTenderInfoService.updateVehicleTenderInfo(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除招标/采购项目信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:delete')")
    public CommonResult<Boolean> deleteVehicleTenderInfo(@RequestParam("id") Long id) {
        vehicleTenderInfoService.deleteVehicleTenderInfo(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除招标/采购项目信息")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:delete')")
    public CommonResult<Boolean> deleteVehicleTenderInfoList(@RequestParam("ids") List<Long> ids) {
        vehicleTenderInfoService.deleteVehicleTenderInfoListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得招标/采购项目信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:query')")
    public CommonResult<TenderInfoRespVO> getVehicleTenderInfo(@RequestParam("id") Long id) {
        TenderInfoDO vehicleTenderInfo = vehicleTenderInfoService.getVehicleTenderInfo(id);
        return success(BeanUtils.toBean(vehicleTenderInfo, TenderInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得招标/采购项目信息分页")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:query')")
    public CommonResult<PageResult<TenderInfoRespVO>> getVehicleTenderInfoPage(@Valid TenderInfoPageReqVO pageReqVO) {
        PageResult<TenderInfoDO> pageResult = vehicleTenderInfoService.getVehicleTenderInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TenderInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出招标/采购项目信息 Excel")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVehicleTenderInfoExcel(@Valid TenderInfoPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TenderInfoDO> list = vehicleTenderInfoService.getVehicleTenderInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "招标/采购项目信息.xls", "数据", TenderInfoRespVO.class,
                BeanUtils.toBean(list, TenderInfoRespVO.class));
    }

    @PostMapping("/submitVehicleTenderInfoForApproval")
    @Operation(summary = "提交审批-投标项目项目")
    @PreAuthorize("@ss.hasPermission('contract:vehicle-tender-info:submitVehicleTenderInfoForApproval')")
    public CommonResult<String> submitVehicleTenderInfoForApproval(@Valid @RequestBody TenderInfoSaveReqVO vehicleTenderInfoVo) {
        return vehicleTenderInfoService.submitVehicleTenderInfoForApproval(getLoginUser(), vehicleTenderInfoVo);
    }

}
