package cn.iocoder.yudao.module.person.controller.admin.retirement;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementRespVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;
import cn.iocoder.yudao.module.person.service.retirement.RetirementService;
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

@Tag(name = "管理后台 - 退休员工审核")
@RestController
@RequestMapping("/person/retirement")
@Validated
public class RetirementController {

    @Resource
    private RetirementService retirementService;

    @PostMapping("/create")
    @Operation(summary = "创建退休员工审核")
    @PreAuthorize("@ss.hasPermission('person:retirement:create')")
    public CommonResult<Long> createRetirement(@Valid @RequestBody RetirementSaveReqVO createReqVO) {
        return success(retirementService.createRetirement(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新退休员工审核")
    @PreAuthorize("@ss.hasPermission('person:retirement:update')")
    public CommonResult<Boolean> updateRetirement(@Valid @RequestBody RetirementSaveReqVO updateReqVO) {
        retirementService.updateRetirement(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除退休员工审核")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:retirement:delete')")
    public CommonResult<Boolean> deleteRetirement(@RequestParam("id") Long id) {
        retirementService.deleteRetirement(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除退休员工审核")
    @PreAuthorize("@ss.hasPermission('person:retirement:delete')")
    public CommonResult<Boolean> deleteRetirementList(@RequestParam("ids") List<Long> ids) {
        retirementService.deleteRetirementListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得退休员工审核")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:retirement:query')")
    public CommonResult<RetirementRespVO> getRetirement(@RequestParam("id") Long id,
                                                        @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(retirementService.getRetirement(id, processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得退休员工审核分页")
    @PreAuthorize("@ss.hasPermission('person:retirement:query')")
    public CommonResult<PageResult<RetirementRespVO>> getRetirementPage(@Valid RetirementPageReqVO pageReqVO) {
        PageResult<RetirementDO> pageResult = retirementService.getRetirementPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RetirementRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出退休员工审核 Excel")
    @PreAuthorize("@ss.hasPermission('person:retirement:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRetirementExcel(@Valid RetirementPageReqVO pageReqVO,
                                      HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RetirementDO> list = retirementService.getRetirementPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "退休员工审核.xls", "数据", RetirementRespVO.class,
                BeanUtils.toBean(list, RetirementRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交退休管理审批")
    @PreAuthorize("@ss.hasPermission('person:retirement:submit')")
    public CommonResult<String> submitRetirement(@Valid @RequestBody RetirementSaveReqVO submitReqVO) {
        return retirementService.submitForApproval(getLoginUser(), submitReqVO);
    }
}
