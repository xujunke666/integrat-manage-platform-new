package cn.iocoder.yudao.module.person.dal.mysql.salaryChange;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangePageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 在职职工工资变更 Mapper
 *
 * @author xu
 */
@Mapper
public interface SalaryChangeMapper extends BaseMapperX<SalaryChangeDO> {

    default PageResult<SalaryChangeDO> selectPage(SalaryChangePageReqVO reqVO, Collection<Long> deptIds) {
        MPJLambdaWrapperX<SalaryChangeDO> queryWrapper = new MPJLambdaWrapperX<SalaryChangeDO>()
                .selectAll(SalaryChangeDO.class)
                .selectAs(DeptDO::getName, SalaryChangeDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, SalaryChangeDO::getDeptUnitName)
                // .likeIfPresent(SalaryChangeDO::getDeptUnitName, reqVO.getDeptUnitName())
                .inIfPresent(SalaryChangeDO::getDeptUnitName, deptIds)
                .eqIfPresent(SalaryChangeDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(SalaryChangeDO::getId);
        if (ObjectUtils.isNotEmpty(reqVO.getYearMonth())) {
            String[] split = reqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            queryWrapper.eqIfPresent(SalaryChangeDO::getYearMonth, searchParam);
        }
        return selectJoinPage(reqVO, SalaryChangeDO.class, queryWrapper);
    }

}
