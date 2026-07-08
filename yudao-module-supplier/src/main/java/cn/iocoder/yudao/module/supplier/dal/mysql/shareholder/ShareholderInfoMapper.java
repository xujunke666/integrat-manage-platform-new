package cn.iocoder.yudao.module.supplier.dal.mysql.shareholder;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.shareholder.ShareholderInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ShareholderInfoMapper extends BaseMapperX<ShareholderInfoDO> {

    default List<ShareholderInfoDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<ShareholderInfoDO>()
                .eq(ShareholderInfoDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<ShareholderInfoDO>()
                .eq(ShareholderInfoDO::getSupplierId, supplierId));
    }
}