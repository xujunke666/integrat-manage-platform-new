package cn.iocoder.yudao.module.system.service.dict;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataCreateReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataRespVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

/**
 * @author shiyi
 */
public interface TreeDictDataService {
    /**
     * 获取字典树结构(返回嵌套的 TreeDictDataRespVO 列表)
     *
     * @param dictType
     * @return
     */
    List<TreeDictDataRespVO> getTreeDictData(String dictType);

    PageResult<TreeDictDataRespVO> getTreeDictDataPage(@Valid DictDataPageReqVO pageVO);

    Long createTreeDictData(@Valid TreeDictDataCreateReqVO createReqVO);

    void updateTreeDictData(@Valid TreeDictDataUpdateReqVO updateReqVO);

    void deleteTreeDictData(Long id);

    void deleteTreeDictDataList(List<Long> ids);
}
