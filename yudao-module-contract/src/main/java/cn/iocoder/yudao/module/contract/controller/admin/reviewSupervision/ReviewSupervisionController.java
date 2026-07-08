package cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision.ReviewSupervisionDO;
import cn.iocoder.yudao.module.contract.service.reviewSupervision.ReviewSupervisionService;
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

@Tag(name = "管理后台 - 项目要求确定与评审表（监督评估）")
@RestController
@RequestMapping("/contract/review-supervision")
@Validated
public class ReviewSupervisionController {

    @Resource
    private ReviewSupervisionService reviewSupervisionService;

    @PostMapping("/create")
    @Operation(summary = "创建项目要求确定与评审表（监督评估）")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:create')")
    public CommonResult<Long> createReviewSupervision(@Valid @RequestBody ReviewSupervisionSaveReqVO createReqVO) {
        return success(reviewSupervisionService.createReviewSupervision(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目要求确定与评审表（监督评估）")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:update')")
    public CommonResult<Boolean> updateReviewSupervision(@Valid @RequestBody ReviewSupervisionSaveReqVO updateReqVO) {
        reviewSupervisionService.updateReviewSupervision(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目要求确定与评审表（监督评估）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:delete')")
    public CommonResult<Boolean> deleteReviewSupervision(@RequestParam("id") Long id) {
        reviewSupervisionService.deleteReviewSupervision(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除项目要求确定与评审表（监督评估）")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:delete')")
    public CommonResult<Boolean> deleteReviewSupervisionList(@RequestParam("ids") List<Long> ids) {
        reviewSupervisionService.deleteReviewSupervisionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目要求确定与评审表（监督评估）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:query')")
    public CommonResult<ReviewSupervisionRespVO> getReviewSupervision(@RequestParam("id") Long id) {
        ReviewSupervisionDO reviewSupervision = reviewSupervisionService.getReviewSupervision(id);
        return success(BeanUtils.toBean(reviewSupervision, ReviewSupervisionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目要求确定与评审表（监督评估）分页")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:query')")
    public CommonResult<PageResult<ReviewSupervisionRespVO>> getReviewSupervisionPage(@Valid ReviewSupervisionPageReqVO pageReqVO) {
        PageResult<ReviewSupervisionDO> pageResult = reviewSupervisionService.getReviewSupervisionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewSupervisionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目要求确定与评审表（监督评估） Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewSupervisionExcel(@Valid ReviewSupervisionPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewSupervisionDO> list = reviewSupervisionService.getReviewSupervisionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目要求确定与评审表（监督评估）.xls", "数据", ReviewSupervisionRespVO.class,
                BeanUtils.toBean(list, ReviewSupervisionRespVO.class));
    }

    @PostMapping("/submitReviewSupervisionForApproval")
    @Operation(summary = "提交审批-监督评估")
    @PreAuthorize("@ss.hasPermission('contract:review-supervision:submitReviewSupervisionForApproval')")
    public CommonResult<String> submitReviewSupervisionForApproval(@Valid @RequestBody ReviewSupervisionSaveReqVO reviewSupervisionVo) {
        return reviewSupervisionService.submitReviewSupervisionForApproval(getLoginUser(), reviewSupervisionVo);
    }

}
