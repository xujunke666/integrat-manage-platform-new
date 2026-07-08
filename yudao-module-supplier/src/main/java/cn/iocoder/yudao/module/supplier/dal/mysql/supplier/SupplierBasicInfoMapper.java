package cn.iocoder.yudao.module.supplier.dal.mysql.supplier;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoPageReqVO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.supplier.SupplierBasicInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SupplierBasicInfoMapper extends BaseMapperX<SupplierBasicInfoDO> {

    default List<SupplierBasicInfoDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<SupplierBasicInfoDO>()
                .eq(SupplierBasicInfoDO::getId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<SupplierBasicInfoDO>()
                .eq(SupplierBasicInfoDO::getId, supplierId));
    }

    default PageResult<SupplierBasicInfoDO> selectPage(SupplierInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SupplierBasicInfoDO>()
                .likeIfPresent(SupplierBasicInfoDO::getCompanyName, reqVO.getCompanyName())
                .likeIfPresent(SupplierBasicInfoDO::getUnifiedSocialCreditCode, reqVO.getUnifiedSocialCreditCode())
                .likeIfPresent(SupplierBasicInfoDO::getLegalRepresentative, reqVO.getLegalRepresentative())
                .likeIfPresent(SupplierBasicInfoDO::getCompanyNature, reqVO.getCompanyNature())
                .likeIfPresent(SupplierBasicInfoDO::getProvince, reqVO.getProvince())
                .eqIfPresent(SupplierBasicInfoDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SupplierBasicInfoDO::getDeptId, reqVO.getDeptId())
                .orderByDesc(SupplierBasicInfoDO::getId));
    }
}