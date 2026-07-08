package cn.iocoder.yudao.module.supplier.dal.mysql.contact;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.contact.ContactPersonDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ContactPersonMapper extends BaseMapperX<ContactPersonDO> {

    default List<ContactPersonDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<ContactPersonDO>()
                .eq(ContactPersonDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<ContactPersonDO>()
                .eq(ContactPersonDO::getSupplierId, supplierId));
    }
}