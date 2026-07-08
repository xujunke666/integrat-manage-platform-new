package cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;
import cn.iocoder.yudao.module.contract.service.reviewEngineeringSupervision.ReviewEngineeringSupervisionService;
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
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 项目要求确定与评审表（工程监理）")
@RestController
@RequestMapping("/contract/review-engineering-supervision")
@Validated
public class ReviewEngineeringSupervisionController {

    @Resource
    private ReviewEngineeringSupervisionService reviewEngineeringSupervisionService;

    @PostMapping("/create")
    @Operation(summary = "创建项目要求确定与评审表（工程监理）")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:create')")
    public CommonResult<Long> createReviewEngineeringSupervision(@Valid @RequestBody ReviewEngineeringSupervisionSaveReqVO createReqVO) {
        return success(reviewEngineeringSupervisionService.createReviewEngineeringSupervision(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目要求确定与评审表（工程监理）")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:update')")
    public CommonResult<Boolean> updateReviewEngineeringSupervision(@Valid @RequestBody ReviewEngineeringSupervisionSaveReqVO updateReqVO) {
        reviewEngineeringSupervisionService.updateReviewEngineeringSupervision(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目要求确定与评审表（工程监理）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:delete')")
    public CommonResult<Boolean> deleteReviewEngineeringSupervision(@RequestParam("id") Long id) {
        reviewEngineeringSupervisionService.deleteReviewEngineeringSupervision(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除项目要求确定与评审表（工程监理）")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:delete')")
    public CommonResult<Boolean> deleteReviewEngineeringSupervisionList(@RequestParam("ids") List<Long> ids) {
        reviewEngineeringSupervisionService.deleteReviewEngineeringSupervisionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目要求确定与评审表（工程监理）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:query')")
    public CommonResult<ReviewEngineeringSupervisionRespVO> getReviewEngineeringSupervision(@RequestParam("id") Long id) {
        ReviewEngineeringSupervisionDO reviewEngineeringSupervision = reviewEngineeringSupervisionService.getReviewEngineeringSupervision(id);
        return success(BeanUtils.toBean(reviewEngineeringSupervision, ReviewEngineeringSupervisionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目要求确定与评审表（工程监理）分页")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:query')")
    public CommonResult<PageResult<ReviewEngineeringSupervisionRespVO>> getReviewEngineeringSupervisionPage(@Valid ReviewEngineeringSupervisionPageReqVO pageReqVO) {
        PageResult<ReviewEngineeringSupervisionDO> pageResult = reviewEngineeringSupervisionService.getReviewEngineeringSupervisionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewEngineeringSupervisionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目要求确定与评审表（工程监理） Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewEngineeringSupervisionExcel(@Valid ReviewEngineeringSupervisionPageReqVO pageReqVO,
                                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewEngineeringSupervisionDO> list = reviewEngineeringSupervisionService.getReviewEngineeringSupervisionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目要求确定与评审表（工程监理）.xls", "数据", ReviewEngineeringSupervisionRespVO.class,
                BeanUtils.toBean(list, ReviewEngineeringSupervisionRespVO.class));
    }

    @PostMapping("/createEngineeringSupervision")
    @Operation(summary = "提交审批-项目要求确定与评审表（工程监理）")
     @PreAuthorize("@ss.hasPermission('contract:review-engineering-supervision:createEngineeringSupervision')")
    public CommonResult<String> createEngineeringSupervision(@Valid @RequestBody ReviewEngineeringSupervisionSaveReqVO projectReviewEngineeringSupervisionVo) {
        return reviewEngineeringSupervisionService.createEngineeringSupervision(getLoginUserId(), projectReviewEngineeringSupervisionVo);
    }

}
