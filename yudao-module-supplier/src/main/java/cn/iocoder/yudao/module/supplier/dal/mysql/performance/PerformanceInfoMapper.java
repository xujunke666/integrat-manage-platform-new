package cn.iocoder.yudao.module.supplier.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.performance.PerformanceInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PerformanceInfoMapper extends BaseMapperX<PerformanceInfoDO> {

    default List<PerformanceInfoDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<PerformanceInfoDO>()
                .eq(PerformanceInfoDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<PerformanceInfoDO>()
                .eq(PerformanceInfoDO::getSupplierId, supplierId));
    }
}