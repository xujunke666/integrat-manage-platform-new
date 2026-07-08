package cn.iocoder.yudao.module.contract.controller.admin.reviewResearch;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;
import cn.iocoder.yudao.module.contract.service.reviewResearch.ReviewResearchService;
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

@Tag(name = "管理后台 - 项目要求确定与评审表（科研）")
@RestController
@RequestMapping("/contract/review-research")
@Validated
public class ReviewResearchController {

    @Resource
    private ReviewResearchService reviewResearchService;

    @PostMapping("/create")
    @Operation(summary = "创建项目要求确定与评审表（科研）")
    @PreAuthorize("@ss.hasPermission('contract:review-research:create')")
    public CommonResult<Long> createReviewResearch(@Valid @RequestBody ReviewResearchSaveReqVO createReqVO) {
        return success(reviewResearchService.createReviewResearch(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目要求确定与评审表（科研）")
    @PreAuthorize("@ss.hasPermission('contract:review-research:update')")
    public CommonResult<Boolean> updateReviewResearch(@Valid @RequestBody ReviewResearchSaveReqVO updateReqVO) {
        reviewResearchService.updateReviewResearch(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目要求确定与评审表（科研）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-research:delete')")
    public CommonResult<Boolean> deleteReviewResearch(@RequestParam("id") Long id) {
        reviewResearchService.deleteReviewResearch(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除项目要求确定与评审表（科研）")
    @PreAuthorize("@ss.hasPermission('contract:review-research:delete')")
    public CommonResult<Boolean> deleteReviewResearchList(@RequestParam("ids") List<Long> ids) {
        reviewResearchService.deleteReviewResearchListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目要求确定与评审表（科研）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-research:query')")
    public CommonResult<ReviewResearchRespVO> getReviewResearch(@RequestParam("id") Long id) {
        ReviewResearchDO reviewResearch = reviewResearchService.getReviewResearch(id);
        return success(BeanUtils.toBean(reviewResearch, ReviewResearchRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目要求确定与评审表（科研）分页")
    @PreAuthorize("@ss.hasPermission('contract:review-research:query')")
    public CommonResult<PageResult<ReviewResearchRespVO>> getReviewResearchPage(@Valid ReviewResearchPageReqVO pageReqVO) {
        PageResult<ReviewResearchDO> pageResult = reviewResearchService.getReviewResearchPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewResearchRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目要求确定与评审表（科研） Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-research:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewResearchExcel(@Valid ReviewResearchPageReqVO pageReqVO,
                                         HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewResearchDO> list = reviewResearchService.getReviewResearchPage(pageReqVO).getList();
        ExcelUtils.write(response, "项目要求确定与评审表（科研）.xls", "数据", ReviewResearchRespVO.class,
                BeanUtils.toBean(list, ReviewResearchRespVO.class));
    }

    @PostMapping("/submitReviewResearchForApproval")
    @Operation(summary = "提交审批-科研")
    @PreAuthorize("@ss.hasPermission('contract:review-research:submitReviewResearchForApproval')")
    public CommonResult<String> submitReviewResearchForApproval(@Valid @RequestBody ReviewResearchSaveReqVO reviewResearchVo) {
        return reviewResearchService.submitReviewResearchForApproval(getLoginUser(), reviewResearchVo);
    }

}
