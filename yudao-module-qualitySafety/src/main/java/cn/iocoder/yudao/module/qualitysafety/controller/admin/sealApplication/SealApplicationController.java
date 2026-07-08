package cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.datapermission.core.annotation.DataPermission;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationVo;
import cn.iocoder.yudao.module.qualitysafety.service.sealApplication.SealApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 申请用印")
@RestController
@RequestMapping("/qualitySafety/seal-application")
@Validated
public class SealApplicationController {

    @Resource
    private SealApplicationService sealApplicationService;

    @GetMapping("/page")
    @Operation(summary = "分页查询申请用印")
    @DataPermission()
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:get')")
    public CommonResult<PageResult<SealApplicationRespVO>> page(@Valid SealApplicationPageReqVO pageReqVO) {
        return success(sealApplicationService.selectSealApplicationPage(pageReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "新增申请用印")
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:create')")
    public CommonResult<Long> create(@Valid @RequestBody SealApplicationSaveReqVO createReqVO) {
        return success(sealApplicationService.createSealApplication(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改申请用印")
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:update')")
    public CommonResult<?> update(@Valid @RequestBody SealApplicationSaveReqVO updateReqVO) {
        return success(sealApplicationService.updateSealApplication(updateReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除申请用印")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        sealApplicationService.deleteSealApplication(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "查询申请用印详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:get')")
    public CommonResult<SealApplicationRespVO> get(@RequestParam("id") Long id) {
        return success(sealApplicationService.getSealApplication(id));
    }

    @PostMapping("/submit")
    @Operation(summary = "提交审批-申请用印")
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:submit')")
    public CommonResult<String> submitSealApplication(@Valid @RequestBody SealApplicationVo createReqVO) {
        return sealApplicationService.submitSealApplication(createReqVO);
    }

    @GetMapping("/findByProcessInstanceId")
    @Operation(summary = "查询申请用印详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:sealApplication:get')")
    public CommonResult<SealApplicationRespVO> findByProcessInstanceId(@RequestParam("processInstanceId") String processInstanceId) {
        return success(sealApplicationService.findByProcessInstanceId(processInstanceId));
    }

}
