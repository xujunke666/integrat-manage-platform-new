package cn.iocoder.yudao.module.person.controller.admin.salaryChange;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;
import cn.iocoder.yudao.module.person.service.salaryChange.SalaryChangeService;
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

@Tag(name = "管理后台 - 在职职工工资变更")
@RestController
@RequestMapping("/person/salary-change")
@Validated
public class SalaryChangeController {

    @Resource
    private SalaryChangeService salaryChangeService;

    @PostMapping("/create")
    @Operation(summary = "创建在职职工工资变更")
    @PreAuthorize("@ss.hasPermission('person:salary-change:create')")
    public CommonResult<Long> createSalaryChange(@Valid @RequestBody SalaryChangeSaveReqVO createReqVO) {
        return success(salaryChangeService.createSalaryChange(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新在职职工工资变更")
    @PreAuthorize("@ss.hasPermission('person:salary-change:update')")
    public CommonResult<Boolean> updateSalaryChange(@Valid @RequestBody SalaryChangeSaveReqVO updateReqVO) {
        salaryChangeService.updateSalaryChange(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除在职职工工资变更")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:salary-change:delete')")
    public CommonResult<Boolean> deleteSalaryChange(@RequestParam("id") Long id) {
        salaryChangeService.deleteSalaryChange(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除在职职工工资变更")
    @PreAuthorize("@ss.hasPermission('person:salary-change:delete')")
    public CommonResult<Boolean> deleteSalaryChangeList(@RequestParam("ids") List<Long> ids) {
        salaryChangeService.deleteSalaryChangeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得在职职工工资变更")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:salary-change:query')")
    public CommonResult<SalaryChangeRespVO> getSalaryChange(@RequestParam("id") Long id,
                                                            @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(salaryChangeService.getSalaryChange(id, processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得在职职工工资变更分页")
    @PreAuthorize("@ss.hasPermission('person:salary-change:query')")
    public CommonResult<PageResult<SalaryChangeRespVO>> getSalaryChangePage(@Valid SalaryChangePageReqVO pageReqVO) {
        PageResult<SalaryChangeDO> pageResult = salaryChangeService.getSalaryChangePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SalaryChangeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出在职职工工资变更 Excel")
    @PreAuthorize("@ss.hasPermission('person:salary-change:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSalaryChangeExcel(@Valid SalaryChangePageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SalaryChangeDO> list = salaryChangeService.getSalaryChangePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "在职职工工资变更.xls", "数据", SalaryChangeRespVO.class,
                BeanUtils.toBean(list, SalaryChangeRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交在职职工工资变更审批")
    @PreAuthorize("@ss.hasPermission('person:salary-change:create')")
    public CommonResult<String> submitSalaryChange(@Valid @RequestBody SalaryChangeSaveReqVO submitReqVO) {
        return salaryChangeService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
