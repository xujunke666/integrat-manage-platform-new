package cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo;


import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 用印申请 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SealApplicationRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31309")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "项目管理ID", example = "24563")
    @ExcelProperty("项目管理ID")
    private Long projectManageId;

    @Schema(description = "质量安全文件id", example = "5974")
    @ExcelProperty("质量安全文件id")
    private Long qualitySafetyFileId;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String category;

    @Schema(description = "项目名称", example = "王五")
    @ExcelProperty("项目名称")
    private String projectName;

    @Schema(description = "项目类别")
    @ExcelProperty("项目类别")
    private String projectCategory;

    @Schema(description = "报送单位")
    @ExcelProperty("报送单位")
    private String submittingUnit;

    @Schema(description = "合同名称", example = "赵六")
    @ExcelProperty("合同名称")
    private String contractName;

    @Schema(description = "报审资料类别")
    @ExcelProperty("报审资料类别")
    private String reviewMaterialCategory;

    @Schema(description = "工程概况")
    @ExcelProperty("工程概况")
    private String projectOverview;

    @Schema(description = "报审内容简介")
    @ExcelProperty("报审内容简介")
    private String reviewContentBrief;

    @Schema(description = "附件")
    @ExcelProperty("附件")
    private String attachment;

    @Schema(description = "填报人")
    @ExcelProperty("填报人")
    private String filler;

    @Schema(description = "填表日期")
    @ExcelProperty("填表日期")
    private LocalDate fillDate;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程实例的编号", example = "3962")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "存储审批节点动态数据")
    @ExcelProperty("存储审批节点动态数据")
    private String formDatas;

}
