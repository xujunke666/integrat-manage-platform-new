package cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 合同管理-项目/采购评审 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectPurchaseRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29037")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "项目类型：BID-投标, DIRECT-直接委托, PROCUREMENT-采购", example = "2")
    @ExcelProperty("项目类型：BID-投标, DIRECT-直接委托, PROCUREMENT-采购")
    private String projectType;

    @Schema(description = "项目编号")
    @ExcelProperty("项目编号")
    private String projectNumber;

    @Schema(description = "项目名称", example = "")
    @ExcelProperty("项目名称")
    private String projectName;

    @Schema(description = "项目负责人id")
//    @ExcelProperty("项目负责人")   //导出不需要导出用户id
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    @ExcelProperty("项目负责人")
    private String projectLeaderName;

    @Schema(description = "项目金额")
    @ExcelProperty("项目金额")
    private String projectAmount;

    @Schema(description = "流程发起时间")
    @ExcelProperty("流程发起时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Long processStartTime;

    @Schema(description = "流程结束时间")
    @ExcelProperty("流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Long processEndTime;

    @Schema(description = "当前节点名称")
    @ExcelProperty("当前节点名称")
    private String currentNode;

    @Schema(description = "当前节点编码")
    @ExcelProperty("当前节点编码")
    private String currentNodeCode;

    @Schema(description = "流程状态：NOT_STARTED-未发起, APPROVING-审批中, ARCHIVED-已归档, TERMINATED-流程终止", example = "1")
    @ExcelProperty("流程状态：NOT_STARTED-未发起, APPROVING-审批中, ARCHIVED-已归档, TERMINATED-流程终止")
    private String processStatus;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime createTime;

    @Schema(description = "用户id", example = "31241")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "招标编号")
    @ExcelProperty("招标编号")
    private String tenderNumber;

    @Schema(description = "部门ID", example = "6537")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "19665")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "针对采购评审表设置的项目编号")
    @ExcelProperty("针对采购评审表设置的项目编号")
    private String autoGenNumber;

}
