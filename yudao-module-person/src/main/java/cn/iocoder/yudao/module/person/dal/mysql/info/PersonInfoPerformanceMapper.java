package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoPerformanceDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 人员-个人业绩 Mapper
 *
 * @author 张喆
 */
@Mapper
public interface PersonInfoPerformanceMapper extends BaseMapperX<PersonInfoPerformanceDO> {


    void deleteByPersonId(@Param("personId") Long personId);
}
