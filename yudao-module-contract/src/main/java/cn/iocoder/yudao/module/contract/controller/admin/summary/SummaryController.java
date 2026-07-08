package cn.iocoder.yudao.module.contract.controller.admin.summary;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryExportReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummarySaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;
import cn.iocoder.yudao.module.contract.service.summary.SummaryService;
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

@Tag(name = "管理后台 - 合同汇总")
@RestController
@RequestMapping("/contract/summary")
@Validated
public class SummaryController {

    @Resource
    private SummaryService summaryService;

    @PostMapping("/create")
    @Operation(summary = "创建合同汇总")
    @PreAuthorize("@ss.hasPermission('contract:summary:create')")
    public CommonResult<Long> createSummary(@Valid @RequestBody SummarySaveReqVO createReqVO) {
        return success(summaryService.createSummary(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新合同汇总")
    @PreAuthorize("@ss.hasPermission('contract:summary:update')")
    public CommonResult<Boolean> updateSummary(@Valid @RequestBody SummarySaveReqVO updateReqVO) {
        summaryService.updateSummary(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除合同汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:summary:delete')")
    public CommonResult<Boolean> deleteSummary(@RequestParam("id") Long id) {
        summaryService.deleteSummary(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除合同汇总")
    @PreAuthorize("@ss.hasPermission('contract:summary:delete')")
    public CommonResult<Boolean> deleteSummaryList(@RequestParam("ids") List<Long> ids) {
        summaryService.deleteSummaryListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得合同汇总")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:summary:query')")
    public CommonResult<?> getSummary(@RequestParam("id") Long id) {
        return summaryService.getSummary(id);
    }

    @GetMapping("/page")
    @Operation(summary = "获得合同汇总分页")
    @PreAuthorize("@ss.hasPermission('contract:summary:query')")
    public CommonResult<PageResult<SummaryRespVO>> getSummaryPage(@Valid SummaryPageReqVO pageReqVO) {
        PageResult<SummaryDO> pageResult = summaryService.getSummaryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SummaryRespVO.class));
    }


    @GetMapping("/export-template-excel")
    @Operation(summary = "按模板导出合同汇总 Excel")
    @PreAuthorize("@ss.hasPermission('contract:summary:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSummaryByTemplate(@Valid SummaryExportReqVO reqVO,
                                        HttpServletResponse response) throws IOException {
        summaryService.exportSummaryByTemplate(reqVO, response);
    }

}
