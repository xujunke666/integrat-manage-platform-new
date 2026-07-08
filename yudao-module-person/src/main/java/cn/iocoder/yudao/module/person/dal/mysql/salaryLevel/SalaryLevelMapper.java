package cn.iocoder.yudao.module.person.dal.mysql.salaryLevel;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.SalaryLevelDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 新增人员工资定级 Mapper
 *
 * @author xu
 */
@Mapper
public interface SalaryLevelMapper extends BaseMapperX<SalaryLevelDO> {

    default PageResult<SalaryLevelDO> selectPage(SalaryLevelPageReqVO reqVO, Collection<Long> deptIds) {
        MPJLambdaWrapperX<SalaryLevelDO> queryWrapper = new MPJLambdaWrapperX<SalaryLevelDO>()
                .selectAll(SalaryChangeDO.class)
                .selectAs(DeptDO::getName, SalaryChangeDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, SalaryChangeDO::getDeptUnitName)
                // .likeIfPresent(SalaryLevelDO::getDeptUnitName, reqVO.getDeptUnitName())
                .inIfPresent(SalaryLevelDO::getDeptUnitName, deptIds)
                .eqIfPresent(SalaryLevelDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(SalaryLevelDO::getId);
        if (ObjectUtils.isNotEmpty(reqVO.getYearMonth())) {
            String[] split = reqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            queryWrapper.eqIfPresent(SalaryLevelDO::getYearMonth, searchParam);
        }
        return selectJoinPage(reqVO, SalaryLevelDO.class, queryWrapper);
    }

}
