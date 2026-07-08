package cn.iocoder.yudao.module.system.controller.admin.dict.vo.data;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author shiyi
 */
@Schema(description = "管理后台 - 树形字典数据创建 Request VO")
@Data
public class TreeDictDataCreateReqVO {

    @Schema(description = "父节点ID，根节点为0", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "父节点ID不能为空")
    private Long parentId;

    @Schema(description = "字典类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "biz_contract_type")
    @NotBlank(message = "字典类型不能为空")
    private String dictType;

    @Schema(description = "字典标签", requiredMode = Schema.RequiredMode.REQUIRED, example = "采购合同")
    @NotBlank(message = "字典标签不能为空")
    private String label;

    @Schema(description = "字典键值", requiredMode = Schema.RequiredMode.REQUIRED, example = "purchase")
    @NotBlank(message = "字典键值不能为空")
    private String value;

    @Schema(description = "显示顺序", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "显示顺序不能为空")
    private Integer sort;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "状态不能为空")
    private Integer status;
}
