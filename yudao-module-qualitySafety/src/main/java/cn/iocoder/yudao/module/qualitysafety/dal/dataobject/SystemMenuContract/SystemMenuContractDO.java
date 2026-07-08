package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.SystemMenuContract;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.ibatis.type.Alias;

import java.util.Date;

/**
 * 合同树形键值表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Alias("ProjectSystemMenuContractDo")
@TableName(value = "system_menu_contract")
public class SystemMenuContractDO {
    /**
     * ID
     */
    @TableId(value = "id", type = IdType.INPUT)
    private Long id;

    /**
     * 名称key
     */
    @TableField(value = "name")
    private String name;

    /**
     * 值value
     */
    @TableField(value = "value")
    private String value;

    @TableField(value = "dict_type")
    private String dictType;

    /**
     * 显示顺序
     */
    @TableField(value = "sort")
    private Integer sort;

    /**
     * 父菜单ID
     */
    @TableField(value = "parent_id")
    private Long parentId;

    /**
     * 菜单状态
     */
    @TableField(value = "`status`")
    private Byte status;

    /**
     * 创建者
     */
    @TableField(value = "creator")
    private String creator;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 更新者
     */
    @TableField(value = "updater")
    private String updater;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    private Date updateTime;

    /**
     * 是否删除
     */
    @TableField(value = "deleted")
    private Boolean deleted;

}
