package cn.iocoder.yudao.module.system.dal.dataobject.dict;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author shiyi
 */
@TableName("system_tree_dict_data")
@KeySequence("system_tree_dict_data_seq") // 视你底层使用的数据库而定，MySQL可忽略
@Data
@EqualsAndHashCode(callSuper = true)
public class TreeDictDataDO extends BaseDO {

    /**
     * 字典类型编号
     * 需要设置主键自增
     */
    @TableId( type =IdType.AUTO)
    private Long id;

    private Long parentId;

    private String dictType;

    private String label;

    private String value;

    private Integer sort;

    private Integer status;
}
