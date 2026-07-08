package cn.iocoder.yudao.module.person.dal.mysql.check;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.check.CheckDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 试用期考核 Mapper
 */
@Mapper
public interface CheckMapper extends BaseMapperX<CheckDO> {

    default PageResult<CheckDO> selectPage(CheckPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO, CheckDO.class, new MPJLambdaWrapperX<CheckDO>()
                .selectAll(CheckDO.class)
                .selectAs(DeptDO::getName, CheckDO::getEmployOrgan)
                .leftJoin(DeptDO.class, DeptDO::getId, CheckDO::getEmployOrgan)
                .likeIfPresent(CheckDO::getName, reqVO.getName())
                .eqIfPresent(CheckDO::getProcessStatus, reqVO.getProcessStatus())
                // .eqIfPresent(CheckDO::getEmployOrgan, reqVO.getEmployOrgan())
                .inIfPresent(CheckDO::getEmployOrgan, deptIds)
                .leIfPresent(CheckDO::getTrialPeriodStartTime, reqVO.getTrialPeriodEndTime())
                .geIfPresent(CheckDO::getTrialPeriodEndTime, reqVO.getTrialPeriodStartTime())
                .orderByDesc(CheckDO::getId));
    }

}
