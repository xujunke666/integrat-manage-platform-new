package cn.iocoder.yudao.module.contract.controller.admin.reviewSign;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.service.reviewSign.ReviewSignService;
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

@Tag(name = "管理后台 - 合同审签单")
@RestController
@RequestMapping("/contract/review-sign")
@Validated
public class ReviewSignController {

    @Resource
    private ReviewSignService reviewSignService;

    @PostMapping("/create")
    @Operation(summary = "创建合同审签单")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:create')")
    public CommonResult<Long> createReviewSign(@Valid @RequestBody ReviewSignSaveReqVO createReqVO) {
        return success(reviewSignService.createReviewSign(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新合同审签单")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:update')")
    public CommonResult<Boolean> updateReviewSign(@Valid @RequestBody ReviewSignSaveReqVO updateReqVO) {
        reviewSignService.updateReviewSign(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除合同审签单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('contract:review-sign:delete')")
    public CommonResult<Boolean> deleteReviewSign(@RequestParam("id") Long id) {
        reviewSignService.deleteReviewSign(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除合同审签单")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:delete')")
    public CommonResult<Boolean> deleteReviewSignList(@RequestParam("ids") List<Long> ids) {
        reviewSignService.deleteReviewSignListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得合同审签单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:query')")
    public CommonResult<ReviewSignRespVO> getReviewSign(@RequestParam("id") Long id,@RequestParam(value = "processInstanceId", required = false) String processInstanceId) {
        return success(reviewSignService.getReviewSign(id,processInstanceId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得合同审签单分页")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:query')")
    public CommonResult<PageResult<ReviewSignRespVO>> getReviewSignPage(@Valid ReviewSignPageReqVO pageReqVO) {
        PageResult<ReviewSignDO> pageResult = reviewSignService.getReviewSignPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReviewSignRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出合同审签单 Excel")
    @PreAuthorize("@ss.hasPermission('contract:review-sign:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReviewSignExcel(@Valid ReviewSignPageReqVO pageReqVO,
                                      HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReviewSignDO> list = reviewSignService.getReviewSignPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "合同审签单.xls", "数据", ReviewSignRespVO.class,
                BeanUtils.toBean(list, ReviewSignRespVO.class));
    }

    @PostMapping("/createContractReviewSign")
    @Operation(summary = "提交审批-合同审签单")
     @PreAuthorize("@ss.hasPermission('contract:review-sign:submitReviewSignForApproval')")
    public CommonResult<String> createContractReviewSign(@Valid @RequestBody ReviewSignSaveReqVO createReqVO) {
        return reviewSignService.createContractReviewSign(getLoginUser(),createReqVO);
    }

    @PostMapping("/selectAccumulateOutsourceAmountByProjectNumber")
    @Operation(summary = "查询对应主合同累积外协合同金额-合同审签单")
    public CommonResult<?> selectAccumulateOutsourceAmountByProjectNumber(@Valid @RequestBody ReviewSignPageReqVO createReqVO) {
        return reviewSignService.selectAccumulateOutsourceAmountByProjectNumber(createReqVO);
    }

}
