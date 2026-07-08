package cn.iocoder.yudao.module.contract.controller.admin.contractTree.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 合同树形键值表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractTreeVo {
    /**
     * ID
     */
    private Long id;

    /**
     * 名称key
     */
    private String name;

    private String dictType;

    /**
     * 值value
     */
    private String value;

    /**
     * 显示顺序
     */
    private Integer sort;

    /**
     * 父菜单ID
     */
    private Long parentId;

    /**
     * 菜单状态
     */
    private Byte status;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 更新者
     */
    private String updater;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除
     */
    private Boolean deleted;

}
