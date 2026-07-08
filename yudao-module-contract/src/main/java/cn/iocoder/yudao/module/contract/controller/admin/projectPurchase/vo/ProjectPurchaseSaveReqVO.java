package cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 合同管理-项目/采购评审新增/修改 Request VO")
@Data
public class ProjectPurchaseSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29037")
    private Long id;

    @Schema(description = "项目类型：BID-投标, DIRECT-直接委托, PROCUREMENT-采购", example = "2")
    private String projectType;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "项目名称", example = "")
    private String projectName;

    @Schema(description = "项目负责人")
    private String projectLeader;

    @Schema(description = "项目金额")
    private String projectAmount;

    @Schema(description = "流程发起时间")
    private Long processStartTime;

    @Schema(description = "流程结束时间")
    private Long processEndTime;

    @Schema(description = "当前节点名称")
    private String currentNode;

    @Schema(description = "当前节点编码")
    private String currentNodeCode;

    @Schema(description = "流程状态：NOT_STARTED-未发起, APPROVING-审批中, ARCHIVED-已归档, TERMINATED-流程终止", example = "1")
    private String processStatus;

    @Schema(description = "用户id", example = "31241")
    private Long userId;

    @Schema(description = "招标编号")
    private String tenderNumber;

    @Schema(description = "部门ID", example = "6537")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "19665")
    private String processInstanceId;

    @Schema(description = "针对采购评审表设置的项目编号")
    private String autoGenNumber;

}
