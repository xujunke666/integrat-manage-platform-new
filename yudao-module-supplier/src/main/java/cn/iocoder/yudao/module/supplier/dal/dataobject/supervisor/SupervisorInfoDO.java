package cn.iocoder.yudao.module.supplier.dal.dataobject.supervisor;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "监事信息表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "supplier_supervisor_info")
public class SupervisorInfoDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    @TableField(value = "supplier_id")
    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @TableField(value = "supervisor_name")
    @Schema(description = "监事名称")
    private String supervisorName;

    @TableField(value = "`position`")
    @Schema(description = "任职职务")
    private String position;

    @TableField(value = "remarks")
    @Schema(description = "备注")
    private String remarks;
}