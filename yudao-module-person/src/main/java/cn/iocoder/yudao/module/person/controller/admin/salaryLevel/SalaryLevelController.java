package cn.iocoder.yudao.module.person.controller.admin.salaryLevel;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.SalaryLevelDO;
import cn.iocoder.yudao.module.person.service.salaryLevel.SalaryLevelService;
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

@Tag(name = "管理后台 - 新增人员工资定级")
@RestController
@RequestMapping("/person/salary-level")
@Validated
public class SalaryLevelController {

    @Resource
    private SalaryLevelService salaryLevelService;

    @PostMapping("/create")
    @Operation(summary = "创建新增人员工资定级")
    @PreAuthorize("@ss.hasPermission('person:salary-level:create')")
    public CommonResult<Long> createSalaryLevel(@Valid @RequestBody SalaryLevelSaveReqVO createReqVO) {
        return success(salaryLevelService.createSalaryLevel(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新新增人员工资定级")
    @PreAuthorize("@ss.hasPermission('person:salary-level:update')")
    public CommonResult<Boolean> updateSalaryLevel(@Valid @RequestBody SalaryLevelSaveReqVO updateReqVO) {
        salaryLevelService.updateSalaryLevel(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除新增人员工资定级")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:salary-level:delete')")
    public CommonResult<Boolean> deleteSalaryLevel(@RequestParam("id") Long id) {
        salaryLevelService.deleteSalaryLevel(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除新增人员工资定级")
    @PreAuthorize("@ss.hasPermission('person:salary-level:delete')")
    public CommonResult<Boolean> deleteSalaryLevelList(@RequestParam("ids") List<Long> ids) {
        salaryLevelService.deleteSalaryLevelListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得新增人员工资定级")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:salary-level:query')")
    public CommonResult<SalaryLevelRespVO> getSalaryLevel(@RequestParam("id") Long id,
                                                          @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(salaryLevelService.getSalaryLevel(id, processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得新增人员工资定级分页")
    @PreAuthorize("@ss.hasPermission('person:salary-level:query')")
    public CommonResult<PageResult<SalaryLevelRespVO>> getSalaryLevelPage(@Valid SalaryLevelPageReqVO pageReqVO) {
        PageResult<SalaryLevelDO> pageResult = salaryLevelService.getSalaryLevelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SalaryLevelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出新增人员工资定级 Excel")
    @PreAuthorize("@ss.hasPermission('person:salary-level:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSalaryLevelExcel(@Valid SalaryLevelPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SalaryLevelDO> list = salaryLevelService.getSalaryLevelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "新增人员工资定级.xls", "数据", SalaryLevelRespVO.class,
                BeanUtils.toBean(list, SalaryLevelRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交新增人员工资定级审批")
    @PreAuthorize("@ss.hasPermission('person:salary-level:create')")
    public CommonResult<String> submitSalaryLevel(@Valid @RequestBody SalaryLevelSaveReqVO submitReqVO) {
        return salaryLevelService.submitForApproval(getLoginUser(), submitReqVO);
    }

    @PostMapping("/findAllSalaryLevelList")
    @Operation(summary = "提交新增人员工资定级审批")
    public CommonResult<SalaryLevelRespVO> findAllSalaryLevelList(@RequestBody SalaryLevelSaveReqVO createReqVO) {
        return salaryLevelService.findAllSalaryLevelList(getLoginUser(), createReqVO);
    }
}
