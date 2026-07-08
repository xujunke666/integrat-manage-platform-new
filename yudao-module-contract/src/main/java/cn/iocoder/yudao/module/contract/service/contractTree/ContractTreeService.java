package cn.iocoder.yudao.module.contract.service.contractTree;

import cn.iocoder.yudao.module.contract.controller.admin.contractTree.vo.ContractTreeVo;
import cn.iocoder.yudao.module.contract.dal.dataobject.contractTree.ContractTreeDo;

import java.util.List;

public interface ContractTreeService {

    Long createMenu(ContractTreeVo createReqVO);

    void updateMenu(ContractTreeVo updateReqVO);

    void deleteMenu(Long id);

    List<ContractTreeDo> getMenuList(ContractTreeVo reqVO);

    ContractTreeDo getMenu(Long id);

    Long createDictType(ContractTreeVo createReqVO);

    List<ContractTreeDo> getDictTypeMenuList(ContractTreeVo reqVO);

}
