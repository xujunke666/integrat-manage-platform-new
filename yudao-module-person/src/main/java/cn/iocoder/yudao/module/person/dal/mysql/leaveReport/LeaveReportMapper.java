package cn.iocoder.yudao.module.person.dal.mysql.leaveReport;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 请假报告 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface LeaveReportMapper extends BaseMapperX<LeaveReportDO> {

    default PageResult<LeaveReportDO> selectPage(LeaveReportPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO, LeaveReportDO.class, new MPJLambdaWrapperX<LeaveReportDO>()
                .selectAll(LeaveReportDO.class)
                .selectAs(DeptDO::getName, LeaveReportDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, LeaveReportDO::getDeptUnitName)
                .eqIfPresent(LeaveReportDO::getLeaveReportType, reqVO.getLeaveReportType())
                // .likeIfPresent(LeaveReportDO::getDeptUnitName, reqVO.getDeptUnitName())
                .inIfPresent(LeaveReportDO::getDeptUnitName, deptIds)
                .likeIfPresent(LeaveReportDO::getApplicantName, reqVO.getApplicantName())
                .eqIfPresent(LeaveReportDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(LeaveReportDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LeaveReportDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(LeaveReportDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(LeaveReportDO::getUserId, reqVO.getUserId())
                .eqIfPresent(LeaveReportDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(LeaveReportDO::getFormDatas, reqVO.getFormDatas())
                .orderByDesc(LeaveReportDO::getId));
    }

}
