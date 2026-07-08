package cn.iocoder.yudao.module.person.controller.admin.check;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckRespVO;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.check.CheckDO;
import cn.iocoder.yudao.module.person.service.check.CheckService;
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

@Tag(name = "管理后台 - 试用期考核")
@RestController
@RequestMapping("/person/check")
@Validated
public class CheckController {

    @Resource
    private CheckService checkService;

    @PostMapping("/create")
    @Operation(summary = "创建试用期考核")
    @PreAuthorize("@ss.hasPermission('person:check:create')")
    public CommonResult<Long> createCheck(@Valid @RequestBody CheckSaveReqVO createReqVO) {
        return success(checkService.createCheck(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新试用期考核")
    @PreAuthorize("@ss.hasPermission('person:check:update')")
    public CommonResult<Boolean> updateCheck(@Valid @RequestBody CheckSaveReqVO updateReqVO) {
        checkService.updateCheck(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除试用期考核")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:check:delete')")
    public CommonResult<Boolean> deleteCheck(@RequestParam("id") Long id) {
        checkService.deleteCheck(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除试用期考核")
    @PreAuthorize("@ss.hasPermission('person:check:delete')")
    public CommonResult<Boolean> deleteCheckList(@RequestParam("ids") List<Long> ids) {
        checkService.deleteCheckListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得试用期考核")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:check:query')")
    public CommonResult<CheckRespVO> getCheck(@RequestParam("id") Long id,
                                              @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        CheckDO check = checkService.getCheck(id, processInstanceId);
        return success(BeanUtils.toBean(check, CheckRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得试用期考核分页")
    @PreAuthorize("@ss.hasPermission('person:check:query')")
    public CommonResult<PageResult<CheckRespVO>> getCheckPage(@Valid CheckPageReqVO pageReqVO) {
        PageResult<CheckDO> pageResult = checkService.getCheckPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出试用期考核 Excel")
    @PreAuthorize("@ss.hasPermission('person:check:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckExcel(@Valid CheckPageReqVO pageReqVO,
                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckDO> list = checkService.getCheckPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "试用期考核.xls", "数据", CheckRespVO.class,
                BeanUtils.toBean(list, CheckRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交试用期考核审批")
    @PreAuthorize("@ss.hasPermission('person:check:create')")
    public CommonResult<String> submitCheck(@Valid @RequestBody CheckSaveReqVO submitReqVO) {
        return checkService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
