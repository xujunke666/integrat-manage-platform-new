package cn.iocoder.yudao.module.supplier.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoPageReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface SupplierInfoService {

    Long createInfo(@Valid SupplierInfoSaveReqVO createReqVO);

    void updateInfo(@Valid SupplierInfoSaveReqVO updateReqVO);

    void deleteInfo(Long id);

    void deleteInfoListByIds(List<Long> ids);

    SupplierInfoRespVO getInfo(Long id);

    PageResult<SupplierInfoRespVO> getInfoPage(SupplierInfoPageReqVO pageReqVO);

}