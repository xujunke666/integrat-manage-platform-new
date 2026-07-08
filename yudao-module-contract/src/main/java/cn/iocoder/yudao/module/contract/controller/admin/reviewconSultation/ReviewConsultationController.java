package cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;
import cn.iocoder.yudao.module.contract.service.reviewconSultation.ReviewConsultationService;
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

@Tag(name = "管理后台 - 项目要求确定与评审表（咨询）")
@RestController
@RequestMapping("/contract/review-consultation")
@Validated
public class ReviewConsultationController {

    @Resource
    private ReviewConsultationService reviewConsultationService;

    @PostMapping("/create")
    @Operation(summary = "创建项目要求确定与评审表（咨询）")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:create')")
    public CommonResult<Long> createReviewConsultation(@Valid @RequestBody ReviewConsultationSaveReqVO createReqVO) {
        return success(reviewConsultationService.createReviewConsultation(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目要求确定与评审表（咨询）")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:update')")
    public CommonResult<Boolean> updateReviewConsultation(@Valid @RequestBody ReviewConsultationSaveReqVO updateReqVO) {
        reviewConsultationService.updateReviewConsultation(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目要求确定与评审表（咨询）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:delete')")
    public CommonResult<Boolean> deleteReviewConsultation(@RequestParam("id") Long id) {
        reviewConsultationService.deleteReviewConsultation(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除项目要求确定与评审表（咨询）")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:delete')")
    public CommonResult<Boolean> deleteReviewConsultationList(@RequestParam("ids") List<Long> ids) {
        reviewConsultationService.deleteReviewConsultationListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目要求确定与评审表（咨询）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:query')")
    public CommonResult<ReviewConsultationRespVO> getReviewConsultation(@RequestParam("id") Long id) {
        ReviewConsultationDO reviewConsultation = reviewConsultationService.getReviewConsultation(id);
        return success(BeanUtils.toBean(reviewConsultation, ReviewConsultationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目要求确定与评审表（咨询）分页")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:query')")
    public CommonResult<PageResult<ReviewConsultationRespVO>> getReviewConsultationPage(@Valid ReviewConsultationPageReqVO pageReqVO) {
        PageResult<ReviewConsultationDO> pageResult = reviewConsultationService.getReviewConsultationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewConsultationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目要求确定与评审表（咨询） Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewConsultationExcel(@Valid ReviewConsultationPageReqVO pageReqVO,
                                              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewConsultationDO> list = reviewConsultationService.getReviewConsultationPage(pageReqVO).getList();
        ExcelUtils.write(response, "项目要求确定与评审表（咨询）.xls", "数据", ReviewConsultationRespVO.class,
                BeanUtils.toBean(list, ReviewConsultationRespVO.class));
    }

    @PostMapping("/submitReviewConsultationForApproval")
    @Operation(summary = "提交审批-咨询项目")
    @PreAuthorize("@ss.hasPermission('contract:review-consultation:submitReviewConsultationForApproval')")
    public CommonResult<String> submitReviewConsultationForApproval(@Valid @RequestBody ReviewConsultationSaveReqVO reviewConsultationVo) {
        return reviewConsultationService.submitReviewConsultationForApproval(getLoginUser(), reviewConsultationVo);
    }

}
