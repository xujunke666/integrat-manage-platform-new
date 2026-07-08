package cn.iocoder.yudao.module.achievement.controller.admin.review;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileBatchSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ProjectInfoPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ProjectInfoRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.service.review.AchievementReviewService;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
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

@Tag(name = "成果技术审查 - 成果审查")
@RestController
@RequestMapping("/achievement/review")
@Validated
public class AchievementReviewController {

    @Resource
    private AchievementReviewService achievementReviewService;

    @PostMapping("/create")
    @Operation(summary = "创建成果审查")
    @PreAuthorize("@ss.hasPermission('achievement:review:create')")
    public CommonResult<Long> createAchievementReview(@Validated @RequestBody AchievementReviewSaveReqVO createReqVO) {
        return success(achievementReviewService.createAchievementReview(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新成果审查")
    @PreAuthorize("@ss.hasPermission('achievement:review:update')")
    public CommonResult<Boolean> updateAchievementReview(@Validated @RequestBody AchievementReviewSaveReqVO updateReqVO) {
        achievementReviewService.updateAchievementReview(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除成果审查")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('achievement:review:delete')")
    public CommonResult<Boolean> deleteAchievementReview(@RequestParam("id") Long id) {
        achievementReviewService.deleteAchievementReview(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成果审查")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:review:query')")
    public CommonResult<AchievementReviewRespVO> getAchievementReview(@RequestParam("id") Long id) {
        return success(achievementReviewService.getAchievementReviewDetail(id));
    }

    @GetMapping("/restart")
    @Operation(summary = "获得重新发起的成果审查信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:review:create')")
    public CommonResult<AchievementReviewRespVO> restartAchievementReview(@RequestParam("id") Long id) {
        return success(achievementReviewService.restartAchievementReview(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得成果审查分页")
    @PreAuthorize("@ss.hasPermission('achievement:review:query')")
    public CommonResult<PageResult<AchievementReviewRespVO>> getAchievementReviewPage(@Valid AchievementReviewPageReqVO pageReqVO) {
        PageResult<AchievementReviewDO> pageResult = achievementReviewService.getAchievementReviewPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AchievementReviewRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成果审查 Excel")
    @PreAuthorize("@ss.hasPermission('achievement:review:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAchievementReviewExcel(@Valid AchievementReviewPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AchievementReviewDO> list = achievementReviewService.getAchievementReviewPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "成果审查.xls", "数据", AchievementReviewRespVO.class,
                        BeanUtils.toBean(list, AchievementReviewRespVO.class));
    }

    @PostMapping("/submit")
    @Operation(summary = "保存并发起成果审查流程")
    @PreAuthorize("@ss.hasPermission('achievement:review:submit')")
    public CommonResult<Boolean> submitAchievementReview(@Validated @RequestBody AchievementReviewSaveReqVO createReqVO) {
        achievementReviewService.submitAchievementReview(createReqVO);
        return success(true);
    }

    @PostMapping("/revise")
    @Operation(summary = "上传成果文件修改稿")
    @PreAuthorize("@ss.hasPermission('achievement:review:submit')")
    public CommonResult<Boolean> saveReviseFile(@Validated @RequestBody AchievementRevisedFileBatchSaveReqVO reqVO) {
        achievementReviewService.saveReviseFile(reqVO);
        return success(true);
    }

    @GetMapping("/project-page")
    @Operation(summary = "获得项目分页")
    @PreAuthorize("@ss.hasAnyPermissions('achievement:review:query','achievement:info:query','achievement:consult:query','achievement:delivery:query')")
    public CommonResult<PageResult<ProjectInfoRespVO>> getProjectPage(@Valid ProjectInfoPageReqVO pageReqVO) {
        return success(ProjectUtils.getProjectInfoPage(pageReqVO));
    }

    @GetMapping("/get-project")
    @Operation(summary = "获得项目信息")
    @Parameter(name = "projectId", description = "项目id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:review:query')")
    public CommonResult<AchievementReviewRespVO> getProject(@RequestParam("projectId") Long projectId) {
        return success(ProjectUtils.getProjectInfo(projectId, false));
    }
}
