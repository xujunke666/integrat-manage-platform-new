package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoEducationDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员学历 Mapper
 *
 * @author xu
 */
@Mapper
public interface PersonInfoEducationMapper extends BaseMapperX<PersonInfoEducationDO> {

    @Delete("delete from person_info_education where person_id = #{personId}")
    int deleteByPersonId(Long personId);

}
