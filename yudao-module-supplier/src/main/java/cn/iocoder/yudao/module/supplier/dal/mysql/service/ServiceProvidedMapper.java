package cn.iocoder.yudao.module.supplier.dal.mysql.service;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.service.ServiceProvidedDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ServiceProvidedMapper extends BaseMapperX<ServiceProvidedDO> {

    default List<ServiceProvidedDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<ServiceProvidedDO>()
                .eq(ServiceProvidedDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<ServiceProvidedDO>()
                .eq(ServiceProvidedDO::getSupplierId, supplierId));
    }
}