package cn.iocoder.yudao.module.supplier.dal.mysql.qualification;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.supplier.dal.dataobject.qualification.QualificationCertificateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface QualificationCertificateMapper extends BaseMapperX<QualificationCertificateDO> {

    default List<QualificationCertificateDO> selectListBySupplierId(Long supplierId) {
        return selectList(new LambdaQueryWrapperX<QualificationCertificateDO>()
                .eq(QualificationCertificateDO::getSupplierId, supplierId));
    }

    default void deleteBySupplierId(Long supplierId) {
        delete(new LambdaQueryWrapperX<QualificationCertificateDO>()
                .eq(QualificationCertificateDO::getSupplierId, supplierId));
    }
}