package cn.iocoder.yudao.module.supplier.dal.mysql.material;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.material.MaterialInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MaterialInfoMapper extends BaseMapperX<MaterialInfoDO> {

    default List<MaterialInfoDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<MaterialInfoDO>()
                .eq(MaterialInfoDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<MaterialInfoDO>()
                .eq(MaterialInfoDO::getSupplierId, supplierId));
    }
}