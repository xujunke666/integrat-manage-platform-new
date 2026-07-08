package cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * @author shiyi
 */
@Data
public class BpmNodeExtConfigRespVO {

    /**
     * 主键
     */
    @Schema(description="主键")
    private Long id;

    /**
     * 流程定义标识(如 RYGL-RYZP)
     */
    @Schema(description="流程定义标识(如 RYGL-RYZP)")
    private String processDefKey;

    /**
     * 节点标识(如 Activity_123)
     */
    @Schema(description="节点标识(如 Activity_123)")
    private String taskDefKey;

    /**
     * 原节点名称(用于后台展示)
     */
    @Schema(description="原节点名称(用于后台展示)")
    private String nodeName;

    /**
     * 是否允许就地修改业务单据(0否 1是)
     */
    @Schema(description="是否允许就地修改业务单据(0否 1是)")
    private Boolean isEditable;

    /**
     * 是否在签批历史区展示
     */
    @Schema(description="是否在签批历史区展示")
    private Boolean signEnabled;

    /**
     * 签批格子展示顺序(按此升序排版)
     */
    @Schema(description="签批格子展示顺序(按此升序排版)")
    private Integer signOrder;

    /**
     * 签批格子显示的别名(如: 综合部意见)
     */
    @Schema(description="签批格子显示的别名(如: 综合部意见)")
    private String signPrintName;

    /**
     * 是否绑定悬浮表单
     */
    @Schema(description="是否绑定悬浮表单")
    private Boolean formEnabled;

    /**
     * 关联的动态表单ID(关联bpm_form表)
     */
    @Schema(description="关联的动态表单ID(关联bpm_form表)")
    private Long formId;

// ======== 下面这两个字段是为了回显给拖拉拽设计器 (从 bpm_form 连表查询出来) ========

    @Schema(description = "悬浮表单的配置 JSON (fc-designer 的 option)")
    private String formConf;

    @Schema(description = "悬浮表单的字段 JSON 字符串")
    private String formFields;
    // 注意：芋道原生的 BpmFormDO 里 fields 是 List<String> 存储的 JSON 数组，保持一致。

    @Schema(description = "流程结束后要回写的目标业务表名")
    private String businessTableName;


    @Schema(description = "备注")
    private String remark;
}
