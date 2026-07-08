package cn.iocoder.yudao.module.bpm.dal.dataobject.nodeconfiguration;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 流程节点UI扩展配置表
 */

@Schema(description="流程节点UI扩展配置表")
@Data
@EqualsAndHashCode(callSuper=true)
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "bpm_node_ext_config")
public class BpmNodeExtConfigDO extends BaseDO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description="主键")
    private Long id;

    /**
     * 流程定义标识(如 RYGL-RYZP)
     */
    @TableField(value = "process_def_key")
    @Schema(description="流程定义标识(如 RYGL-RYZP)")
    private String processDefKey;

    /**
     * 节点标识(如 Activity_123)
     */
    @TableField(value = "task_def_key")
    @Schema(description="节点标识(如 Activity_123)")
    private String taskDefKey;

    /**
     * 原节点名称(用于后台展示)
     */
    @TableField(value = "node_name")
    @Schema(description="原节点名称(用于后台展示)")
    private String nodeName;

    /**
     * 是否允许就地修改业务单据(0否 1是)
     */
    @TableField(value = "is_editable")
    @Schema(description="是否允许就地修改业务单据(0否 1是)")
    private Boolean isEditable;

    /**
     * 是否在签批历史区展示
     */
    @TableField(value = "sign_enabled")
    @Schema(description="是否在签批历史区展示")
    private Boolean signEnabled;

    /**
     * 签批格子展示顺序(按此升序排版)
     */
    @TableField(value = "sign_order")
    @Schema(description="签批格子展示顺序(按此升序排版)")
    private Integer signOrder;

    /**
     * 签批格子显示的别名(如: 综合部意见)
     */
    @TableField(value = "sign_print_name")
    @Schema(description="签批格子显示的别名(如: 综合部意见)")
    private String signPrintName;

    /**
     * 是否绑定悬浮表单
     */
    @TableField(value = "form_enabled")
    @Schema(description="是否绑定悬浮表单")
    private Boolean formEnabled;

    /**
     * 关联的动态表单ID(关联bpm_form表)
     */
    @TableField(value = "form_id")
    @Schema(description="关联的动态表单ID(关联bpm_form表)")
    private Long formId;

    @TableField(value = "form_conf")
    @Schema(description="悬浮表单的配置JSON")
    private String formConf;

    @TableField(value = "form_fields")
    @Schema(description="悬浮表单的字段JSON")
    private String formFields;

    /**
     * 流程结束后要回写的目标业务表名
     */
    @TableField(value = "business_table_name")
    @Schema(description="回写目标业务表名")
    private String businessTableName;


}
