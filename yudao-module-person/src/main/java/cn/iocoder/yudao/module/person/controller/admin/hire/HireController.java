package cn.iocoder.yudao.module.person.controller.admin.hire;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HirePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireRespVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;
import cn.iocoder.yudao.module.person.service.hire.HireService;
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

@Tag(name = "管理后台 - 招聘管理")
@RestController
@RequestMapping("/person/hire")
@Validated
public class HireController {

    @Resource
    private HireService hireService;

    @PostMapping("/create")
    @Operation(summary = "创建招聘管理")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:create')")
    public CommonResult<Long> createHire(@Valid @RequestBody HireSaveReqVO createReqVO) {
        return success(hireService.createHire(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新招聘管理")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:update')")
    public CommonResult<Boolean> updateHire(@Valid @RequestBody HireSaveReqVO updateReqVO) {
        hireService.updateHire(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除招聘管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:hire-manage:delete')")
    public CommonResult<Boolean> deleteHire(@RequestParam("id") Long id) {
        hireService.deleteHire(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除招聘管理")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:delete')")
    public CommonResult<Boolean> deleteHireList(@RequestParam("ids") List<Long> ids) {
        hireService.deleteHireListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得招聘管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:query')")
    public CommonResult<HireRespVO> getHire(@RequestParam("id") Long id ,
                                            @RequestParam(value = "processInstanceId", required = false) String processInstanceId,
                                            @RequestParam(value = "taskId", required = false) String taskId) {
        HireRespVO hire = hireService.getHire(id, processInstanceId, taskId);
        return success(hire);
    }

    @GetMapping("/page")
    @Operation(summary = "获得招聘管理分页")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:query')")
    public CommonResult<PageResult<HireRespVO>> getHirePage(@Valid HirePageReqVO pageReqVO) {
        PageResult<HireDO> pageResult = hireService.getHirePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HireRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出招聘管理 Excel")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportHireExcel(@Valid HirePageReqVO pageReqVO,
                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HireDO> list = hireService.getHirePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "招聘管理.xls", "数据", HireRespVO.class,
                BeanUtils.toBean(list, HireRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交招聘管理信息审批")
    @PreAuthorize("@ss.hasPermission('person:hire-manage:create')")
    public CommonResult<String> submitProjectForApproval(@Valid @RequestBody HireSaveReqVO submitReqVO) {
        // TODO: 调用 BPM 流程引擎发起审批 (提交审批解耦，业务代码回归业务模块)
        return hireService.submitProjectForApproval(getLoginUser(), submitReqVO);
    }


    @PostMapping("/findPassHirePlanList")
    @Operation(summary = "针对聘用报批-查询已通过的招聘计划")
    public CommonResult<PageResult<HireRespVO>> findPassHirePlanList(HirePageReqVO pageReqVO) {
        PageResult<HireDO> passHirePlanList = hireService.findPassHirePlanList(pageReqVO);
        return success(BeanUtils.toBean(passHirePlanList, HireRespVO.class));
    }
}
