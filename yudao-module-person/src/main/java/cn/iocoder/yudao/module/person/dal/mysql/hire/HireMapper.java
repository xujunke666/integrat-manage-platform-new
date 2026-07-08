package cn.iocoder.yudao.module.person.dal.mysql.hire;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HirePageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 招聘管理 Mapper
 *
 * @author xu
 */
@Mapper
public interface HireMapper extends BaseMapperX<HireDO> {

    default PageResult<HireDO> selectPage(HirePageReqVO reqVO, Collection<Long> deptIds) {
        MPJLambdaWrapperX<HireDO> queryWrapper = new MPJLambdaWrapperX<HireDO>()
                .selectAll(HireDO.class)
                .selectAs(DeptDO::getAllName, HireDO::getApplyUnit)
                .leftJoin(DeptDO.class, DeptDO::getId, HireDO::getApplyUnit)
                .eqIfPresent(HireDO::getBpmId, reqVO.getBpmId())
                // .eqIfPresent(HireDO::getApplyUnit, reqVO.getApplyUnit())
                .inIfPresent(HireDO::getApplyUnit, deptIds)
                .likeIfPresent(HireDO::getHireReason, reqVO.getHireReason())
                .eqIfPresent(HireDO::getHireDetail, reqVO.getHireDetail())
                .eqIfPresent(HireDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(HireDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(HireDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(HireDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(HireDO::getUserId, reqVO.getUserId())
                .eqIfPresent(HireDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(HireDO::getFormDatas, reqVO.getFormDatas())
                .orderByDesc(HireDO::getCreateTime);
        return selectJoinPage(reqVO,HireDO.class,queryWrapper);
    }

}
