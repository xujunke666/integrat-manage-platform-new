package cn.iocoder.yudao.module.achievement.controller.admin.info;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaDeleteReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaSaveReqVO;
import cn.iocoder.yudao.module.achievement.enums.AchievementMediaTreeTypeEnum;
import cn.iocoder.yudao.module.achievement.enums.TreeTypeEnum;
import cn.iocoder.yudao.module.achievement.service.info.AchievementMediaService;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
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
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.FAIL;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.REQUEST_EXTRA;

@Tag(name = "成果技术审查 - 成果技术概况")
@RestController
@RequestMapping("/achievement/info")
@Validated
public class AchievementMediaController {
    private static final String MODULE_NAME = "成果技术概况";

    @Resource
    private AchievementMediaService fileService;

    @LogRecord(type = MODULE_NAME,
            subType = "创建成果技术文件",
            bizNo = "0",
            success = "成果技术文件创建成功: {{#ids}}",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @PostMapping("/create")
    @Operation(summary = "创建成果技术文件")
    @PreAuthorize("@ss.hasPermission('achievement:info:create')")
    public CommonResult<List<Long>> createFile(@Valid @RequestBody AchievementMediaSaveReqVO reqVO) {
        reqVO.setTreeType(TreeTypeEnum.ACHIEVEMENT_FILE.getType());
        reqVO.setMediaTreeType(TreeTypeEnum.ACHIEVEMENT_MEDIA.getType());
        reqVO.setFileType(AchievementMediaTreeTypeEnum.PROCESS_FILE.getType());
        List<Long> ids = fileService.createFile(reqVO);
        LogRecordContext.putVariable("ids", ids);
        return success(ids);
    }

    @LogRecord(type = MODULE_NAME,
            subType = "创建成果技术影像资料",
            bizNo = "0",
            success = "成果技术影像资料创建成功: {{#ids}}",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @PostMapping("/create-image")
    @Operation(summary = "创建成果技术影像资料")
    @PreAuthorize("@ss.hasPermission('achievement:info:create')")
    public CommonResult<List<Long>> createImage(@Valid @RequestBody AchievementMediaSaveReqVO reqVO) {
        reqVO.setTreeType(TreeTypeEnum.ACHIEVEMENT_MEDIA.getType());
        List<Long> ids = fileService.createFile(reqVO);
        LogRecordContext.putVariable("ids", ids);
        return success(ids);
    }

    @LogRecord(type = MODULE_NAME,
            subType = "修改成果技术文件/影像资料",
            bizNo = "{{#reqVO.id}}",
            success = "修改成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @PostMapping("/update")
    @Operation(summary = "更新成果技术文件")
    @PreAuthorize("@ss.hasPermission('achievement:info:update')")
    public CommonResult<Boolean> updateFile(@Valid @RequestBody AchievementMediaSaveReqVO reqVO) {
        fileService.updateFile(reqVO);
        return success(true);
    }

    @LogRecord(type = MODULE_NAME,
            subType = "删除成果技术文件/影像资料",
            bizNo = "{{#id}}",
            success = "删除成功",
            fail = FAIL)
    @PostMapping("/delete")
    @Operation(summary = "删除成果技术文件/影像资料")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('achievement:info:delete')")
    public CommonResult<Boolean> deleteFile(@RequestParam("id") Long id) {
        fileService.deleteFile(id);
        return success(true);
    }

    @LogRecord(type = MODULE_NAME,
            subType = "批量删除成果技术文件/影像资料",
            bizNo = "{{#reqVO.projectId}}",
            success = "批量删除成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @PostMapping("/batch-delete")
    @Operation(summary = "批量删除成果技术文件/影像资料")
    @PreAuthorize("@ss.hasPermission('achievement:info:batch-delete')")
    public CommonResult<Boolean> deleteFiles(@Valid @RequestBody AchievementMediaDeleteReqVO reqVO) {
        fileService.deleteFiles(reqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成果技术文件/影像资料")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasAnyPermissions('achievement:info:query', 'doc:achievement:query')")
    public CommonResult<AchievementMediaRespVO> getFile(@RequestParam("id") Long id) {
        AchievementMediaRespVO respVO = fileService.getFileDetail(id);
        ProjectUtils.setNodeName(respVO);
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得成果技术文件/影像资料分页")
    @PreAuthorize("@ss.hasAnyPermissions('achievement:info:query', 'doc:achievement:query')")
    public CommonResult<PageResult<AchievementMediaRespVO>> getFilePage(@Valid AchievementMediaPageReqVO pageReqVO) {
        return success(fileService.getFilePage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成果技术文件 Excel")
    @PreAuthorize("@ss.hasPermission('achievement:info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFileExcel(@Valid AchievementMediaPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AchievementMediaRespVO> list = fileService.getFilePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "成果技术文件.xlsx", "数据", AchievementMediaRespVO.class, list);
    }

}
