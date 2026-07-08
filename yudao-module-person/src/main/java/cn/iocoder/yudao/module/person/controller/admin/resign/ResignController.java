package cn.iocoder.yudao.module.person.controller.admin.resign;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignRespVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.person.service.resign.ResignService;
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

@Tag(name = "管理后台 - 离职审批")
@RestController
@RequestMapping("/person/resign")
@Validated
public class ResignController {

    @Resource
    private ResignService resignService;

    @PostMapping("/create")
    @Operation(summary = "创建离职审批")
    @PreAuthorize("@ss.hasPermission('person:resign:create')")
    public CommonResult<Long> createResign(@Valid @RequestBody ResignSaveReqVO createReqVO) {
        return success(resignService.createResign(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新离职审批")
    @PreAuthorize("@ss.hasPermission('person:resign:update')")
    public CommonResult<Boolean> updateResign(@Valid @RequestBody ResignSaveReqVO updateReqVO) {
        resignService.updateResign(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除离职审批")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:resign:delete')")
    public CommonResult<Boolean> deleteResign(@RequestParam("id") Long id) {
        resignService.deleteResign(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除离职审批")
    @PreAuthorize("@ss.hasPermission('person:resign:delete')")
    public CommonResult<Boolean> deleteResignList(@RequestParam("ids") List<Long> ids) {
        resignService.deleteResignListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得离职审批")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:resign:query')")
    public CommonResult<ResignRespVO> getResign(@RequestParam("id") Long id,
                                                @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        ResignRespVO resign = resignService.getResign(id,processInstanceId);
        return success(resign);
    }

    @GetMapping("/page")
    @Operation(summary = "获得离职审批分页")
    @PreAuthorize("@ss.hasPermission('person:resign:query')")
    public CommonResult<PageResult<ResignRespVO>> getResignPage(@Valid ResignPageReqVO pageReqVO) {
        PageResult<ResignDO> pageResult = resignService.getResignPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ResignRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出离职审批 Excel")
    @PreAuthorize("@ss.hasPermission('person:resign:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportResignExcel(@Valid ResignPageReqVO pageReqVO,
                                  HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ResignDO> list = resignService.getResignPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "离职审批.xls", "数据", ResignRespVO.class,
                BeanUtils.toBean(list, ResignRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交离职审批")
    @PreAuthorize("@ss.hasPermission('person:resign:create')")
    public CommonResult<String> submitResign(@Valid @RequestBody ResignSaveReqVO submitReqVO) {
        return resignService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
