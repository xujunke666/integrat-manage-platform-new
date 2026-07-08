package cn.iocoder.yudao.module.supplier.dal.mysql.supervisor;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.supervisor.SupervisorInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SupervisorInfoMapper extends BaseMapperX<SupervisorInfoDO> {

    default List<SupervisorInfoDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<SupervisorInfoDO>()
                .eq(SupervisorInfoDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<SupervisorInfoDO>()
                .eq(SupervisorInfoDO::getSupplierId, supplierId));
    }
}