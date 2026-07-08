package cn.iocoder.yudao.module.person.controller.admin.approval;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalRespVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;
import cn.iocoder.yudao.module.person.service.approval.ApprovalService;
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

@Tag(name = "管理后台 - 聘用报批")
@RestController
@RequestMapping("/person/approval")
@Validated
public class ApprovalController {


    @Resource
    private ApprovalService approvalService;

    @PostMapping("/create")
    @Operation(summary = "创建聘用报批")
    @PreAuthorize("@ss.hasPermission('person:approval:create')")
    public CommonResult<Long> createApproval(@Valid @RequestBody ApprovalSaveReqVO createReqVO) {
        return success(approvalService.createApproval(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新聘用报批")
    @PreAuthorize("@ss.hasPermission('person:approval:update')")
    public CommonResult<Boolean> updateApproval(@Valid @RequestBody ApprovalSaveReqVO updateReqVO) {
        approvalService.updateApproval(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除聘用报批")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:approval:delete')")
    public CommonResult<Boolean> deleteApproval(@RequestParam("id") Long id) {
        approvalService.deleteApproval(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除聘用报批")
    @PreAuthorize("@ss.hasPermission('person:approval:delete')")
    public CommonResult<Boolean> deleteApprovalList(@RequestParam("ids") List<Long> ids) {
        approvalService.deleteApprovalListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得聘用报批")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:approval:query')")
    public CommonResult<ApprovalRespVO> getApproval(@RequestParam("id") Long id,
                                                    @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        ApprovalRespVO approval = approvalService.getApproval(id, processInstanceId);
        return success(BeanUtils.toBean(approval, ApprovalRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得聘用报批分页")
    @PreAuthorize("@ss.hasPermission('person:approval:query')")
    public CommonResult<PageResult<ApprovalRespVO>> getApprovalPage(@Valid ApprovalPageReqVO pageReqVO) {
        PageResult<ApprovalDO> pageResult = approvalService.getApprovalPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ApprovalRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出聘用报批 Excel")
    @PreAuthorize("@ss.hasPermission('person:approval:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportApprovalExcel(@Valid ApprovalPageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ApprovalDO> list = approvalService.getApprovalPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "聘用报批.xls", "数据", ApprovalRespVO.class,
                BeanUtils.toBean(list, ApprovalRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交聘用报批审批")
    @PreAuthorize("@ss.hasPermission('person:approval:create')")
    public CommonResult<String> submitApproval(@Valid @RequestBody ApprovalSaveReqVO submitReqVO) {
        return approvalService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
