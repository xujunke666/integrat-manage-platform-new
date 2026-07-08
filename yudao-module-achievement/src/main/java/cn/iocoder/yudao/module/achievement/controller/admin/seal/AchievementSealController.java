package cn.iocoder.yudao.module.achievement.controller.admin.seal;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealedFileSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.service.seal.AchievementSealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "成果技术审查 - 用印申请")
@RestController
@RequestMapping("/achievement/seal")
@Validated
public class AchievementSealController {

    @Resource
    private AchievementSealService achievementSealService;

    @PostMapping("/create")
    @Operation(summary = "创建用印申请")
    @PreAuthorize("@ss.hasPermission('achievement:seal:create')")
    public CommonResult<Long> createAchievementSeal(@Validated @RequestBody AchievementSealSaveReqVO createReqVO) {
        return success(achievementSealService.createAchievementSeal(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新用印申请")
    @PreAuthorize("@ss.hasPermission('achievement:seal:update')")
    public CommonResult<Boolean> updateAchievementSeal(@Validated @RequestBody AchievementSealSaveReqVO updateReqVO) {
        achievementSealService.updateAchievementSeal(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除用印申请")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('achievement:seal:delete')")
    public CommonResult<Boolean> deleteAchievementSeal(@RequestParam("id") Long id) {
        achievementSealService.deleteAchievementSeal(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得用印申请")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:seal:query')")
    public CommonResult<AchievementSealRespVO> getAchievementSeal(@RequestParam("id") Long id) {
        return success(achievementSealService.getAchievementSealDetail(id));
    }

    @GetMapping("/restart")
    @Operation(summary = "获得重新发起的用印申请信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:seal:create')")
    public CommonResult<AchievementSealRespVO> restartAchievementSeal(@RequestParam("id") Long id) {
        return success(achievementSealService.restartAchievementSeal(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得用印申请分页")
    @PreAuthorize("@ss.hasPermission('achievement:seal:query')")
    public CommonResult<PageResult<AchievementSealRespVO>> getAchievementSealPage(@Valid AchievementSealPageReqVO pageReqVO) {
        PageResult<AchievementReviewDO> pageResult = achievementSealService.getAchievementSealPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AchievementSealRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出用印申请 Excel")
    @PreAuthorize("@ss.hasPermission('achievement:seal:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAchievementSealExcel(@Valid AchievementSealPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AchievementReviewDO> list = achievementSealService.getAchievementSealPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "用印申请.xls", "数据", AchievementSealRespVO.class,
                        BeanUtils.toBean(list, AchievementSealRespVO.class));
    }

    @PostMapping("/submit")
    @Operation(summary = "保存并发起用印申请流程")
    @PreAuthorize("@ss.hasPermission('achievement:seal:submit')")
    public CommonResult<Boolean> submitAchievementSeal(@Validated @RequestBody AchievementSealSaveReqVO createReqVO) {
        achievementSealService.submitAchievementSeal(createReqVO);
        return success(true);
    }

    @PostMapping("/save-sealed-file")
    @Operation(summary = "保存盖章件")
    @PreAuthorize("@ss.hasPermission('achievement:seal:update')")
    public CommonResult<Boolean> saveSealedFile(@Validated @RequestBody AchievementSealedFileSaveReqVO reqVO) {
        achievementSealService.saveSealedFile(reqVO);
        return success(true);
    }
}
