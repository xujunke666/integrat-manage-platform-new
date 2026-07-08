package cn.iocoder.yudao.module.contract.controller.admin.reviewManagement;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;
import cn.iocoder.yudao.module.contract.service.reviewManagement.ReviewManagementService;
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

@Tag(name = "管理后台 - 项目要求确定与评审表（项目管理）")
@RestController
@RequestMapping("/contract/review-management")
@Validated
public class ReviewManagementController {

    @Resource
    private ReviewManagementService reviewManagementService;

    @PostMapping("/create")
    @Operation(summary = "创建项目要求确定与评审表（项目管理）")
    @PreAuthorize("@ss.hasPermission('contract:review-management:create')")
    public CommonResult<Long> createReviewManagement(@Valid @RequestBody ReviewManagementSaveReqVO createReqVO) {
        return success(reviewManagementService.createReviewManagement(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新项目要求确定与评审表（项目管理）")
    @PreAuthorize("@ss.hasPermission('contract:review-management:update')")
    public CommonResult<Boolean> updateReviewManagement(@Valid @RequestBody ReviewManagementSaveReqVO updateReqVO) {
        reviewManagementService.updateReviewManagement(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除项目要求确定与评审表（项目管理）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-management:delete')")
    public CommonResult<Boolean> deleteReviewManagement(@RequestParam("id") Long id) {
        reviewManagementService.deleteReviewManagement(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除项目要求确定与评审表（项目管理）")
    @PreAuthorize("@ss.hasPermission('contract:review-management:delete')")
    public CommonResult<Boolean> deleteReviewManagementList(@RequestParam("ids") List<Long> ids) {
        reviewManagementService.deleteReviewManagementListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目要求确定与评审表（项目管理）")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-management:query')")
    public CommonResult<ReviewManagementRespVO> getReviewManagement(@RequestParam("id") Long id) {
        ReviewManagementDO reviewManagement = reviewManagementService.getReviewManagement(id);
        return success(BeanUtils.toBean(reviewManagement, ReviewManagementRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目要求确定与评审表（项目管理）分页")
    @PreAuthorize("@ss.hasPermission('contract:review-management:query')")
    public CommonResult<PageResult<ReviewManagementRespVO>> getReviewManagementPage(@Valid ReviewManagementPageReqVO pageReqVO) {
        PageResult<ReviewManagementDO> pageResult = reviewManagementService.getReviewManagementPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewManagementRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目要求确定与评审表（项目管理） Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-management:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewManagementExcel(@Valid ReviewManagementPageReqVO pageReqVO,
                                            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewManagementDO> list = reviewManagementService.getReviewManagementPage(pageReqVO).getList();
        ExcelUtils.write(response, "项目要求确定与评审表（项目管理）.xls", "数据", ReviewManagementRespVO.class,
                BeanUtils.toBean(list, ReviewManagementRespVO.class));
    }

    @PostMapping("/submitReviewManagementForApproval")
    @Operation(summary = "提交审批-项目管理")
    @PreAuthorize("@ss.hasPermission('contract:review-management:submitReviewManagementForApproval')")
    public CommonResult<String> submitReviewManagementForApproval(@Valid @RequestBody ReviewManagementSaveReqVO reviewManagementVo) {
        return reviewManagementService.submitReviewManagementForApproval(getLoginUser(), reviewManagementVo);
    }

}
