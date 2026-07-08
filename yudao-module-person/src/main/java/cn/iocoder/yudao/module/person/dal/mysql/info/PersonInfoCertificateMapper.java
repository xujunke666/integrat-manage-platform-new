package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoCertificateDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员职业证书 Mapper
 *
 * @author xu
 */
@Mapper
public interface PersonInfoCertificateMapper extends BaseMapperX<PersonInfoCertificateDO> {

    @Delete("delete from person_info_certificate where person_id = #{personId}")
    int deleteByPersonId(Long personId);

}
