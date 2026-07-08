package cn.iocoder.yudao.module.person.controller.admin.change;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;
import cn.iocoder.yudao.module.person.service.change.ChangeService;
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

@Tag(name = "管理后台 - 人员增减")
@RestController
@RequestMapping("/person/change")
@Validated
public class ChangeController {

    @Resource
    private ChangeService changeService;

    @PostMapping("/create")
    @Operation(summary = "创建人员增减")
    @PreAuthorize("@ss.hasPermission('person:change:create')")
    public CommonResult<Integer> createChange(@Valid @RequestBody ChangeSaveReqVO createReqVO) {
        return success(changeService.createChange(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新人员增减")
    @PreAuthorize("@ss.hasPermission('person:change:update')")
    public CommonResult<Boolean> updateChange(@Valid @RequestBody ChangeSaveReqVO updateReqVO) {
        changeService.updateChange(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除人员增减")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:change:delete')")
    public CommonResult<Boolean> deleteChange(@RequestParam("id") Integer id) {
        changeService.deleteChange(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除人员增减")
    @PreAuthorize("@ss.hasPermission('person:change:delete')")
    public CommonResult<Boolean> deleteChangeList(@RequestParam("ids") List<Integer> ids) {
        changeService.deleteChangeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员增减")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:change:query')")
    public CommonResult<ChangeRespVO> getChange(@RequestParam("id") Integer id,
                                                @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(changeService.getChange(id, processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人员增减分页")
    @PreAuthorize("@ss.hasPermission('person:change:query')")
    public CommonResult<PageResult<ChangeRespVO>> getChangePage(@Valid ChangePageReqVO pageReqVO) {
        PageResult<ChangeDO> pageResult = changeService.getChangePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ChangeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员增减 Excel")
    @PreAuthorize("@ss.hasPermission('person:change:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportChangeExcel(@Valid ChangePageReqVO pageReqVO,
                                  HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ChangeDO> list = changeService.getChangePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "人员增减.xls", "数据", ChangeRespVO.class,
                BeanUtils.toBean(list, ChangeRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交人员增减审批")
    @PreAuthorize("@ss.hasPermission('person:change:create')")
    public CommonResult<String> submitChange(@Valid @RequestBody ChangeSaveReqVO submitReqVO) {
        return changeService.submitForApproval(getLoginUser(), submitReqVO);
    }

    @PostMapping("/findDeptChangeList")
    @Operation(summary = "根据部门分辨对应部门的人员增减情况-集成综合部看全部")
    public CommonResult<?> findDeptChangeList(@RequestBody ChangeSaveReqVO changeSaveReqVO) {
        return changeService.findDeptChangeList(changeSaveReqVO);
    }
}
