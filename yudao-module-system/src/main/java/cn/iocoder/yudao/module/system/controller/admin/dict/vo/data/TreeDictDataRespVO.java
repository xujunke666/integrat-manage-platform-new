package cn.iocoder.yudao.module.system.controller.admin.dict.vo.data;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author shiyi
 */
@Data
public class TreeDictDataRespVO {

    private Long id;

    private Long parentId;

    private String dictType;

    private String label;

    private String value;

    private Integer sort;

    private Integer status;

    /** 子节点(由 Service 填充) */
    private List<TreeDictDataRespVO> children = new ArrayList<>();

}
