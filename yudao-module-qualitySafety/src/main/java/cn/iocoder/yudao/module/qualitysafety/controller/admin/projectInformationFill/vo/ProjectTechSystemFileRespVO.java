package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 项目技术体系文件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectTechSystemFileRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23100")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "关联项目信息填报ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19471")
    @ExcelProperty("关联项目信息填报ID")
    private Long projectInformationFillId;

    @Schema(description = "年度（如果适用）")
    @ExcelProperty("年度（如果适用）")
    private String year;

    @Schema(description = "季度（如果适用）")
    @ExcelProperty("季度（如果适用）")
    private String quarter;

    @Schema(description = "文件名称", example = "张三")
    @ExcelProperty("文件名称")
    private List<FileRespVO> fileList;
    private JSONArray fileIds;

    @Schema(description = "编制、审查情况", example = "2")
    @ExcelProperty("编制、审查情况")
    private String preparationReviewStatus;

    @Schema(description = "审查类型", example = "2")
    @ExcelProperty("审查类型")
    private String reviewType;

    @Schema(description = "内部审查单位")
    @ExcelProperty("内部审查单位")
    private String internalReviewUnit;

    @Schema(description = "外部审查单位")
    @ExcelProperty("外部审查单位")
    private String externalReviewUnit;

    @Schema(description = "审查负责人")
    @ExcelProperty("审查负责人")
    private String reviewLeader;

}
