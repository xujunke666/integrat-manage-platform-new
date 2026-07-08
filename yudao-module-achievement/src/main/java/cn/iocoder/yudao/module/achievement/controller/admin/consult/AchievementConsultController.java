package cn.iocoder.yudao.module.achievement.controller.admin.consult;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.service.consult.AchievementConsultService;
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
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "成果技术审查 - 技术咨询")
@RestController
@RequestMapping("/achievement/consult")
@Validated
public class AchievementConsultController {

    @Resource
    private AchievementConsultService achievementReviewService;

    @PostMapping("/create")
    @Operation(summary = "创建技术咨询")
    @PreAuthorize("@ss.hasPermission('achievement:consult:create')")
    public CommonResult<Long> createAchievementConsult(@Validated @RequestBody AchievementConsultSaveReqVO createReqVO) {
        return success(achievementReviewService.createAchievementConsult(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新技术咨询")
    @PreAuthorize("@ss.hasPermission('achievement:consult:update')")
    public CommonResult<Boolean> updateAchievementConsult(@Validated @RequestBody AchievementConsultSaveReqVO updateReqVO) {
        achievementReviewService.updateAchievementConsult(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除技术咨询")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('achievement:consult:delete')")
    public CommonResult<Boolean> deleteAchievementConsult(@RequestParam("id") Long id) {
        achievementReviewService.deleteAchievementConsult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得技术咨询")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:consult:query')")
    public CommonResult<AchievementConsultRespVO> getAchievementConsult(@RequestParam("id") Long id) {
        return success(achievementReviewService.getAchievementConsultDetail(id));
    }

    @GetMapping("/restart")
    @Operation(summary = "获得重新发起的技术咨询信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:consult:create')")
    public CommonResult<AchievementConsultRespVO> restartAchievementConsult(@RequestParam("id") Long id) {
        return success(achievementReviewService.restartAchievementConsult(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得技术咨询分页")
    @PreAuthorize("@ss.hasPermission('achievement:consult:query')")
    public CommonResult<PageResult<AchievementConsultRespVO>> getAchievementConsultPage(@Valid AchievementConsultPageReqVO pageReqVO) {
        PageResult<AchievementReviewDO> pageResult = achievementReviewService.getAchievementConsultPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AchievementConsultRespVO.class));
    }

    @PostMapping("/submit")
    @Operation(summary = "保存并发起技术咨询流程")
    @PreAuthorize("@ss.hasPermission('achievement:consult:submit')")
    public CommonResult<Boolean> submitAchievementConsult(@Validated @RequestBody AchievementConsultSaveReqVO createReqVO) {
        achievementReviewService.submitAchievementConsult(createReqVO);
        return success(true);
    }
}
