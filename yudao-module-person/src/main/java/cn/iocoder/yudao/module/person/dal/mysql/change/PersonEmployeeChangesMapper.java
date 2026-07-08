package cn.iocoder.yudao.module.person.dal.mysql.change;


import cn.iocoder.yudao.module.person.dal.dataobject.change.PersonEmployeeChanges;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PersonEmployeeChangesMapper extends BaseMapper<PersonEmployeeChanges> {
}
