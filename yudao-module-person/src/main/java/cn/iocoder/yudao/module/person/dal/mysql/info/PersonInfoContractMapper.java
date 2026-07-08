package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoContractDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员合同信息 Mapper
 *
 * @author xu
 */
@Mapper
public interface PersonInfoContractMapper extends BaseMapperX<PersonInfoContractDO> {

    @Delete("delete from person_info_contract where person_id = #{personId}")
    int deleteByPersonId(Long personId);

}
