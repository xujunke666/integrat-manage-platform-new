package cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 管理后台 - 合同管理-项目/采购评审提交审批 Request VO
 *
 * @author beichenshidai
 */
@Schema(description = "管理后台 - 合同管理-项目/采购评审提交审批 Request VO")
@Data
public class ProjectPurchaseSubmitReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29037")
    private Long id;

    @Schema(description = "项目类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "HTGL-TBXM")
    @NotBlank(message = "项目类型不能为空")
    private String projectType;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "TB-2024001")
    @NotBlank(message = "项目编号不能为空")
    private String projectNumber;

    @Schema(description = "项目名称", example = "项目")
    private String projectName;

    @Schema(description = "项目负责人", example = "张三")
    private String projectLeader;

    @Schema(description = "项目金额", example = "100000.00")
    private String projectAmount;

    @Schema(description = "部门ID", example = "6537")
    private Long deptId;

    @Schema(description = "流程定义Key", requiredMode = Schema.RequiredMode.REQUIRED, example = "HTGL-TBXM")
    @NotBlank(message = "流程定义Key不能为空")
    private String processDefinitionKey;

    @Schema(description = "针对采购评审表设置的项目编号")
    private String autoGenNumber;

}