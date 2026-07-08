package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoProfessionalTitleDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员职称 Mapper
 *
 * @author xu
 */
@Mapper
public interface PersonInfoProfessionalTitleMapper extends BaseMapperX<PersonInfoProfessionalTitleDO> {

    @Delete("delete from person_info_professional_title where person_id = #{personId}")
    int deleteByPersonId(Long personId);

}
