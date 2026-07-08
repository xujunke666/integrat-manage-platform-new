package cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author shiyi
 */
@Schema(description = "管理后台 - 流程节点扩展配置 Save Request VO")
@Data
public class BpmNodeExtConfigSaveReqVO {

    /**
     * 主键
     */
    @Schema(description="主键")
    private Long id;


    @Schema(description = "流程定义标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "RYGL-RYZP")
    @NotBlank(message = "流程定义标识不能为空")
    private String processDefKey;

    @Schema(description = "节点标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "Activity_123")
    @NotBlank(message = "节点标识不能为空")
    private String taskDefKey;

    @Schema(description = "原节点名称", example = "部门审核")
    private String nodeName;

    @Schema(description = "是否允许就地修改业务单据")
    private Boolean isEditable;

    @Schema(description = "是否在签批历史区展示")
    private Boolean signEnabled;

    @Schema(description = "签批格子展示顺序")
    private Integer signOrder;

    @Schema(description = "签批格子显示的别名")
    private String signPrintName;

    @Schema(description = "是否绑定悬浮表单")
    private Boolean formEnabled;

    // ======== 接收前端传过来的设计器 JSON ========

    @Schema(description = "悬浮表单的配置 JSON")
    private String formConf;

    @Schema(description = "悬浮表单的字段 JSON 字符串")
    private String formFields;

    @Schema(description = "流程结束后要回写的目标业务表名")
    private String businessTableName;
}
