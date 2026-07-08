package cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 合同管理-项目/采购评审分页 Request VO")
@Data
public class ProjectPurchasePageReqVO extends PageParam {

    @Schema(description = "项目类型：BID-投标, DIRECT-直接委托, PROCUREMENT-采购", example = "2")
    private String projectType;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "项目名称", example = "")
    private String projectName;

    @Schema(description = "项目负责人id")
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    private String projectLeaderName;

    @Schema(description = "项目金额")
    private String projectAmount;

    @Schema(description = "流程发起时间（前端传递字符串格式 yyyy-MM-dd）")
    private String processStartTime;

    @Schema(description = "流程结束时间（前端传递字符串格式 yyyy-MM-dd）")
    private String processEndTime;

    // 内部使用的时间戳字段
    private Long processStartTimeTs;
    private Long processEndTimeTs;

    @Schema(description = "当前节点名称")
    private String currentNode;

    @Schema(description = "当前节点编码")
    private String currentNodeCode;

    @Schema(description = "流程状态列表：多选过滤,例如 待提交/审批中/审批不通过。空列表=不按状态过滤", example = "[\"审批中\"]")
    private List<String> processStatus;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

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
