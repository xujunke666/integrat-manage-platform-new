package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoPaperDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 人员-论文信息 Mapper
 *
 * @author 张喆
 */
@Mapper
public interface PersonInfoPaperMapper extends BaseMapperX<PersonInfoPaperDO> {

    void deleteByPersonId(@Param("personId") Long personId);
}
