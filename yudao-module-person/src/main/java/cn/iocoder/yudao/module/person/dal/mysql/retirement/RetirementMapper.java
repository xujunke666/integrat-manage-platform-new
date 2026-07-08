package cn.iocoder.yudao.module.person.dal.mysql.retirement;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 退休员工审核 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface RetirementMapper extends BaseMapperX<RetirementDO> {

    default PageResult<RetirementDO> selectPage(RetirementPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO,RetirementDO.class ,new MPJLambdaWrapperX<RetirementDO>()
                .selectAll(RetirementDO.class)
                .selectAs(DeptDO::getName, RetirementDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, RetirementDO::getDeptUnitName)
                // .likeIfPresent(RetirementDO::getDeptUnitName, reqVO.getDeptUnitName())
                .inIfPresent(RetirementDO::getDeptUnitName, deptIds)
                .betweenIfPresent(RetirementDO::getDeclareDate, reqVO.getDeclareDate())
                .likeIfPresent(RetirementDO::getApplicantName, reqVO.getApplicantName())
                .betweenIfPresent(RetirementDO::getRetireTime, reqVO.getRetireTime())
                .eqIfPresent(RetirementDO::getOperator, reqVO.getOperator())
                .eqIfPresent(RetirementDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(RetirementDO::getId));
    }

}
