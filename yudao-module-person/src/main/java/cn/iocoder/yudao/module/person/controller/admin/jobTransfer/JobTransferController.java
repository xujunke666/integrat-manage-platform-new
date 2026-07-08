package cn.iocoder.yudao.module.person.controller.admin.jobTransfer;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferRespVO;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;
import cn.iocoder.yudao.module.person.service.jobTransfer.JobTransferService;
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

@Tag(name = "管理后台 - 调岗管理")
@RestController
@RequestMapping("/person/job-transfer")
@Validated
public class JobTransferController {

    @Resource
    private JobTransferService jobTransferService;

    @PostMapping("/create")
    @Operation(summary = "创建调岗管理")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:create')")
    public CommonResult<Long> createJobTransfer(@Valid @RequestBody JobTransferSaveReqVO createReqVO) {
        return success(jobTransferService.createJobTransfer(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新调岗管理")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:update')")
    public CommonResult<Boolean> updateJobTransfer(@Valid @RequestBody JobTransferSaveReqVO updateReqVO) {
        jobTransferService.updateJobTransfer(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除调岗管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:job-transfer:delete')")
    public CommonResult<Boolean> deleteJobTransfer(@RequestParam("id") Long id) {
        jobTransferService.deleteJobTransfer(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除调岗管理")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:delete')")
    public CommonResult<Boolean> deleteJobTransferList(@RequestParam("ids") List<Long> ids) {
        jobTransferService.deleteJobTransferListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得调岗管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:query')")
    public CommonResult<JobTransferRespVO> getJobTransfer(@RequestParam("id") Long id,
                                                          @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        JobTransferDO jobTransfer = jobTransferService.getJobTransfer(id, processInstanceId);
        return success(BeanUtils.toBean(jobTransfer, JobTransferRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得调岗管理分页")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:query')")
    public CommonResult<PageResult<JobTransferRespVO>> getJobTransferPage(@Valid JobTransferPageReqVO pageReqVO) {
        PageResult<JobTransferDO> pageResult = jobTransferService.getJobTransferPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, JobTransferRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出调岗管理 Excel")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportJobTransferExcel(@Valid JobTransferPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<JobTransferDO> list = jobTransferService.getJobTransferPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "调岗管理.xls", "数据", JobTransferRespVO.class,
                BeanUtils.toBean(list, JobTransferRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交调岗管理审批")
    @PreAuthorize("@ss.hasPermission('person:job-transfer:create')")
    public CommonResult<String> submitJobTransfer(@Valid @RequestBody JobTransferSaveReqVO submitReqVO) {
        return jobTransferService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
