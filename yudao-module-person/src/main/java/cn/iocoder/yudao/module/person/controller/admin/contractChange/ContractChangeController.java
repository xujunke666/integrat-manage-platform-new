package cn.iocoder.yudao.module.person.controller.admin.contractChange;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.ContractChangeDO;
import cn.iocoder.yudao.module.person.service.contractChange.ContractChangeService;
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

@Tag(name = "管理后台 - 劳动合同续订变更")
@RestController
@RequestMapping("/person/contract-change")
@Validated
public class ContractChangeController {

    @Resource
    private ContractChangeService contractChangeService;

    @PostMapping("/create")
    @Operation(summary = "创建劳动合同续订变更")
    @PreAuthorize("@ss.hasPermission('person:contract-change:create')")
    public CommonResult<Long> createContractChange(@Valid @RequestBody ContractChangeSaveReqVO createReqVO) {
        return success(contractChangeService.createContractChange(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新劳动合同续订变更")
    @PreAuthorize("@ss.hasPermission('person:contract-change:update')")
    public CommonResult<Boolean> updateContractChange(@Valid @RequestBody ContractChangeSaveReqVO updateReqVO) {
        contractChangeService.updateContractChange(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除劳动合同续订变更")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:contract-change:delete')")
    public CommonResult<Boolean> deleteContractChange(@RequestParam("id") Long id) {
        contractChangeService.deleteContractChange(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除劳动合同续订变更")
    @PreAuthorize("@ss.hasPermission('person:contract-change:delete')")
    public CommonResult<Boolean> deleteContractChangeList(@RequestParam("ids") List<Long> ids) {
        contractChangeService.deleteContractChangeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得劳动合同续订变更")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:contract-change:query')")
    public CommonResult<ContractChangeRespVO> getContractChange(@RequestParam("id") Long id) {
        return success(contractChangeService.getContractChange(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得劳动合同续订变更分页")
    @PreAuthorize("@ss.hasPermission('person:contract-change:query')")
    public CommonResult<PageResult<ContractChangeRespVO>> getContractChangePage(@Valid ContractChangePageReqVO pageReqVO) {
        PageResult<ContractChangeDO> pageResult = contractChangeService.getContractChangePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ContractChangeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出劳动合同续订变更 Excel")
    @PreAuthorize("@ss.hasPermission('person:contract-change:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportContractChangeExcel(@Valid ContractChangePageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ContractChangeDO> list = contractChangeService.getContractChangePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "劳动合同续订变更.xls", "数据", ContractChangeRespVO.class,
                BeanUtils.toBean(list, ContractChangeRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交劳动合同续订变更审批")
    @PreAuthorize("@ss.hasPermission('person:contract-change:create')")
    public CommonResult<String> submitContractChange(@Valid @RequestBody ContractChangeSaveReqVO submitReqVO) {
        return contractChangeService.submitForApproval(getLoginUser(), submitReqVO);
    }

    @PostMapping("/findContractChangeList")
    @Operation(summary = "综合部查询所有合同本月到期数据")
    public CommonResult<?> findContractChangeList(@RequestBody ChangeSaveReqVO changeSaveReqVO) {
        return contractChangeService.findContractChangeList(changeSaveReqVO);
    }

    @PostMapping("/findApproveContractChangeList")
    @Operation(summary = "获取审批表2的数据")
    public CommonResult<?> findApproveContractChangeList(@RequestBody ChangeSaveReqVO changeSaveReqVO) {
        return contractChangeService.findApproveContractChangeList(changeSaveReqVO);
    }
}
