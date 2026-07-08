package cn.iocoder.yudao.module.person.dal.mysql.hire;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireConditionDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 招聘条件 Mapper
 *
 * @author xu
 */
@Mapper
public interface HireConditionMapper extends BaseMapperX<HireConditionDO> {

    @Delete("delete from person_hire_condition where hire_id = #{hireId}")
    int deleteByHireId(Long hireId);

}
