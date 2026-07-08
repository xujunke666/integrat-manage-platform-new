package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoAwardDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员奖项 Mapper
 *
 * @author xu
 */
@Mapper
public interface PersonInfoAwardMapper extends BaseMapperX<PersonInfoAwardDO> {

    @Delete("delete from person_info_award where person_id = #{personId}")
    int deleteByPersonId(Long personId);

}
