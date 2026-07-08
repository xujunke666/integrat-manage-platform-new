package cn.iocoder.yudao.module.person.controller.admin.traininginfo;

import cn.idev.excel.FastExcelFactory;
import cn.idev.excel.converters.longconverter.LongStringConverter;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.framework.excel.core.handler.ColumnWidthMatchStyleStrategy;
import cn.iocoder.yudao.framework.excel.core.handler.SelectSheetWriteHandler;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.traininginfo.TrainingInfoDO;
import cn.iocoder.yudao.module.person.service.traininginfo.TrainingInfoService;

@Tag(name = "管理后台 - 培训信息汇总")
@RestController
@RequestMapping("/person/training-info")
@Validated
public class TrainingInfoController {

    @Resource
    private TrainingInfoService trainingInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建培训信息汇总")
    @PreAuthorize("@ss.hasPermission('person:training-info:create')")
    public CommonResult<Long> createTrainingInfo(@Valid @RequestBody TrainingInfoSaveReqVO createReqVO) {
        return success(trainingInfoService.createTrainingInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新培训信息汇总")
    @PreAuthorize("@ss.hasPermission('person:training-info:update')")
    public CommonResult<Boolean> updateTrainingInfo(@Valid @RequestBody TrainingInfoSaveReqVO updateReqVO) {
        trainingInfoService.updateTrainingInfo(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除培训信息汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:training-info:delete')")
    public CommonResult<Boolean> deleteTrainingInfo(@RequestParam("id") Long id) {
        trainingInfoService.deleteTrainingInfo(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除培训信息汇总")
                @PreAuthorize("@ss.hasPermission('person:training-info:delete')")
    public CommonResult<Boolean> deleteTrainingInfoList(@RequestParam("ids") List<Long> ids) {
        trainingInfoService.deleteTrainingInfoListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训信息汇总")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:training-info:query')")
    public CommonResult<TrainingInfoRespVO> getTrainingInfo(@RequestParam("id") Long id) {
        return success(trainingInfoService.getTrainingInfo(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训信息汇总分页")
    @PreAuthorize("@ss.hasPermission('person:training-info:query')")
    public CommonResult<PageResult<TrainingInfoRespVO>> getTrainingInfoPage(@Valid TrainingInfoPageReqVO pageReqVO) {
        PageResult<TrainingInfoDO> pageResult = trainingInfoService.getTrainingInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TrainingInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训信息汇总 Excel")
    @PreAuthorize("@ss.hasPermission('person:training-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTrainingInfoExcel(@Valid TrainingInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TrainingInfoDO> list = trainingInfoService.getTrainingInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "培训信息汇总.xls", "数据", TrainingInfoRespVO.class,
                        BeanUtils.toBean(list, TrainingInfoRespVO.class));
    }

    @GetMapping("/download")
    @Operation(summary = "下载单条培训信息汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:training-info:query')")
    @ApiAccessLog(operateType = EXPORT)
    public void downloadTrainingInfo(@RequestParam("id") Long id,
              HttpServletResponse response) throws IOException {
        TrainingInfoRespVO trainingInfo = trainingInfoService.getTrainingInfo(id);
        if (trainingInfo == null) {
            response.setStatus(404);
            response.getWriter().write("{\"code\":404,\"msg\":\"培训信息汇总不存在\"}");
            return;
        }
        List<TrainingInfoRespVO> list = Collections.singletonList(trainingInfo);
        ExcelUtils.write(response, "培训信息汇总.xls", "数据", TrainingInfoRespVO.class, list);
    }

    @PostMapping("/download-list")
    @Operation(summary = "批量下载培训信息汇总")
    @PreAuthorize("@ss.hasPermission('person:training-info:query')")
    @ApiAccessLog(operateType = EXPORT)
    public void downloadTrainingInfoList(@RequestBody Map<String, List<Long>> body,
              HttpServletResponse response) throws IOException {
        List<Long> ids = body.get("ids");
        if (ids == null || ids.isEmpty()) {
            response.setStatus(400);
            response.getWriter().write("{\"code\":400,\"msg\":\"ids 不能为空\"}");
            return;
        }
        List<TrainingInfoDO> list = trainingInfoService.getTrainingInfoListByIds(ids);
        List<TrainingInfoRespVO> voList = BeanUtils.toBean(list, TrainingInfoRespVO.class);

        // 先写 Excel 到内存
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        FastExcelFactory.write(baos, TrainingInfoRespVO.class)
                .autoCloseStream(false)
                .registerWriteHandler(new ColumnWidthMatchStyleStrategy())
                .registerWriteHandler(new SelectSheetWriteHandler(TrainingInfoRespVO.class))
                .registerConverter(new LongStringConverter())
                .sheet("数据").doWrite(voList);

        // 打包成 ZIP
        response.setContentType("application/zip");
        response.addHeader("Content-Disposition", "attachment;filename="
                + HttpUtils.encodeUtf8("培训信息汇总.zip"));
        try (ZipOutputStream zos = new ZipOutputStream(response.getOutputStream())) {
            zos.putNextEntry(new ZipEntry("培训信息汇总.xls"));
            zos.write(baos.toByteArray());
            zos.closeEntry();
        }
    }

}