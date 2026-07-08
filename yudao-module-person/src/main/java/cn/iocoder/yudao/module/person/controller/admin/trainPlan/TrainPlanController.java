package cn.iocoder.yudao.module.person.controller.admin.trainPlan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanRespVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.trainPlan.TrainPlanDO;
import cn.iocoder.yudao.module.person.service.trainPlan.TrainPlanService;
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

@Tag(name = "管理后台 - 人员培训计划审批")
@RestController
@RequestMapping("/person/train-plan")
@Validated
public class TrainPlanController {

    @Resource
    private TrainPlanService trainPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建人员培训计划审批")
    @PreAuthorize("@ss.hasPermission('person:training:create')")
    public CommonResult<Long> createTrainPlan(@Valid @RequestBody TrainPlanSaveReqVO createReqVO) {
        return success(trainPlanService.createTrainPlan(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新人员培训计划审批")
    @PreAuthorize("@ss.hasPermission('person:training:update')")
    public CommonResult<Boolean> updateTrainPlan(@Valid @RequestBody TrainPlanSaveReqVO updateReqVO) {
        trainPlanService.updateTrainPlan(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除人员培训计划审批")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:training:delete')")
    public CommonResult<Boolean> deleteTrainPlan(@RequestParam("id") Long id) {
        trainPlanService.deleteTrainPlan(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除人员培训计划审批")
    @PreAuthorize("@ss.hasPermission('person:training:delete')")
    public CommonResult<Boolean> deleteTrainPlanList(@RequestParam("ids") List<Long> ids) {
        trainPlanService.deleteTrainPlanListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员培训计划审批")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:training:query')")
    public CommonResult<TrainPlanRespVO> getTrainPlan(@RequestParam("id") Long id,
                                                      @RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(trainPlanService.getTrainPlan(id, processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人员培训计划审批分页")
    @PreAuthorize("@ss.hasPermission('person:training:query')")
    public CommonResult<PageResult<TrainPlanRespVO>> getTrainPlanPage(@Valid TrainPlanPageReqVO pageReqVO) {
        PageResult<TrainPlanDO> pageResult = trainPlanService.getTrainPlanPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TrainPlanRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员培训计划审批 Excel")
    @PreAuthorize("@ss.hasPermission('person:training:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTrainPlanExcel(@Valid TrainPlanPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TrainPlanDO> list = trainPlanService.getTrainPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "人员培训计划审批.xls", "数据", TrainPlanRespVO.class,
                BeanUtils.toBean(list, TrainPlanRespVO.class));
    }

    @PostMapping("/submit-for-approval")
    @Operation(summary = "提交人员培训计划审批")
    @PreAuthorize("@ss.hasPermission('person:training:create')")
    public CommonResult<String> submitTrainPlan(@Valid @RequestBody TrainPlanSaveReqVO submitReqVO) {
        return trainPlanService.submitForApproval(getLoginUser(), submitReqVO);
    }

}
