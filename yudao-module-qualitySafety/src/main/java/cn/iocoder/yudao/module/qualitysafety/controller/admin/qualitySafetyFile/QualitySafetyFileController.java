package cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.datapermission.core.annotation.DataPermission;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile.FileCountVO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile.QualitySafetyFileMapper;
import cn.iocoder.yudao.module.qualitysafety.service.qualitySafetyFile.QualitySafetyFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 质量安全文件")
@RestController
@RequestMapping("/qualitySafety/quality-safety-file")
@Validated
public class QualitySafetyFileController {

    @Resource
    private QualitySafetyFileService qualitySafetyFileService;

    @Resource
    private QualitySafetyFileMapper qualitySafetyFileMapper;

    @PostMapping("/page")
    @Operation(summary = "分页查询质量安全文件")
    @DataPermission()
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:get')")
    public CommonResult<PageResult<QualitySafetyFileRespVO>> page(@Valid @RequestBody QualitySafetyFilePageReqVO pageReqVO) {
        return success(qualitySafetyFileService.selectQualitySafetyFilePage(pageReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "新增质量安全文件")
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:create')")
    public CommonResult<Long> create(@Valid @RequestBody QualitySafetyFileSaveReqVO createReqVO) {
        return success(qualitySafetyFileService.createQualitySafetyFile(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "修改质量安全文件")
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:update')")
    public CommonResult<?> update(@Valid @RequestBody QualitySafetyFileSaveReqVO updateReqVO) {
        return success(qualitySafetyFileService.updateQualitySafetyFile(updateReqVO));
    }

    @PostMapping("/delete")
    @Operation(summary = "删除质量安全文件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        qualitySafetyFileService.deleteQualitySafetyFile(id);
        return success(true);
    }

    @PostMapping("/get")
    @Operation(summary = "查询质量安全文件详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:get')")
    public CommonResult<QualitySafetyFileRespVO> get(@RequestParam("id") Long id) {
        return success(qualitySafetyFileService.getQualitySafetyFile(id));
    }

    @PostMapping("/submit")
    @Operation(summary = "提交审批质量安全文件")
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:submit')")
    public CommonResult<Long> submit(@Valid @RequestBody QualitySafetyFileSaveReqVO submitReqVO) {
        return success(qualitySafetyFileService.submitQualitySafetyFile(submitReqVO));
    }

    @GetMapping("/counts")
    @Operation(summary = "按 directoryId 批量查文件数(全局共享,跨所有项目)")
    @Parameter(name = "directoryIds", description = "目录ID列表,逗号分隔", required = true)
    @PreAuthorize("@ss.hasPermission('qualitySafety:qualitySafetyFile:get')")
    public CommonResult<List<FileCountVO>> counts(@RequestParam(value = "directoryIds", required = false) List<Long> directoryIds) {
        // SQL 一次 GROUP BY 返回所有节点计数(@Select 注解不支持 <foreach>),这里按入参过滤
        if (directoryIds == null || directoryIds.isEmpty()) {
            return success(Collections.emptyList());
        }
        java.util.Set<Long> idSet = new java.util.HashSet<>(directoryIds);
        List<FileCountVO> all = qualitySafetyFileMapper.countAllByDirectoryId();
        List<FileCountVO> filtered = all.stream()
                .filter(c -> idSet.contains(c.getDirectoryId()))
                .collect(java.util.stream.Collectors.toList());
        return success(filtered);
    }

}
