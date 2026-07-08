package cn.iocoder.yudao.module.person.controller.admin.leaveReport;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportRespVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDO;
import cn.iocoder.yudao.module.person.service.leaveReport.LeaveReportService;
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

@Tag(name = "管理后台 - 请假报告")
@RestController
@RequestMapping("/person/leave-report")
@Validated
public class LeaveReportController {

    @Resource
    private LeaveReportService leaveReportService;

    @PostMapping("/create")
    @Operation(summary = "创建请假报告")
    @PreAuthorize("@ss.hasPermission('person:leave-report:create')")
    public CommonResult<Long> createLeaveReport(@Valid @RequestBody LeaveReportSaveReqVO createReqVO) {
        return success(leaveReportService.createLeaveReport(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新请假报告")
    @PreAuthorize("@ss.hasPermission('person:leave-report:update')")
    public CommonResult<Boolean> updateLeaveReport(@Valid @RequestBody LeaveReportSaveReqVO updateReqVO) {
        leaveReportService.updateLeaveReport(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除请假报告")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:leave-report:delete')")
    public CommonResult<Boolean> deleteLeaveReport(@RequestParam("id") Integer id) {
        leaveReportService.deleteLeaveReport(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除请假报告")
    @PreAuthorize("@ss.hasPermission('person:leave-report:delete')")
    public CommonResult<Boolean> deleteLeaveReportList(@RequestParam("ids") List<Integer> ids) {
        leaveReportService.deleteLeaveReportListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得请假报告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:leave-report:query')")
    public CommonResult<LeaveReportRespVO> getLeaveReport(@RequestParam("id") Integer id,
                                                          @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(leaveReportService.getLeaveReport(id,processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得请假报告分页")
    @PreAuthorize("@ss.hasPermission('person:leave-report:query')")
    public CommonResult<PageResult<LeaveReportRespVO>> getLeaveReportPage(@Valid LeaveReportPageReqVO pageReqVO) {
        PageResult<LeaveReportDO> pageResult = leaveReportService.getLeaveReportPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LeaveReportRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出请假报告 Excel")
    @PreAuthorize("@ss.hasPermission('person:leave-report:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLeaveReportExcel(@Valid LeaveReportPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LeaveReportDO> list = leaveReportService.getLeaveReportPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "请假报告.xls", "数据", LeaveReportRespVO.class,
                BeanUtils.toBean(list, LeaveReportRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交请假管理审批")
    @PreAuthorize("@ss.hasPermission('person:leave-report:submit')")
    public CommonResult<String> submitLeaveReport(@Valid @RequestBody LeaveReportSaveReqVO submitReqVO) {
        return leaveReportService.submitForApproval(getLoginUser(), submitReqVO);
    }
}
