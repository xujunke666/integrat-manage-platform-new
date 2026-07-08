package cn.iocoder.yudao.module.achievement.controller.admin.review;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFilePageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.service.review.AchievementFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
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

@Tag(name = "成果技术审查 - 成果审查文件")
@RestController
@RequestMapping("/achievement/file")
@Validated
public class AchievementFileController {

    @Resource
    private AchievementFileService achievementFileService;

    @GetMapping("/get")
    @Operation(summary = "获得成果审查文件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('achievement:info:query')")
    public CommonResult<AchievementFileRespVO> getAchievementFile(@RequestParam("id") Long id) {
        AchievementFileDO achievementFile = achievementFileService.getAchievementFile(id);
        return success(BeanUtils.toBean(achievementFile, AchievementFileRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得成果审查文件分页")
    @PreAuthorize("@ss.hasPermission('achievement:info:query')")
    public CommonResult<PageResult<AchievementFileRespVO>> getAchievementFilePage(@Valid AchievementFilePageReqVO pageReqVO) {
        return success(achievementFileService.getAchievementFilePage(pageReqVO));
    }

}
