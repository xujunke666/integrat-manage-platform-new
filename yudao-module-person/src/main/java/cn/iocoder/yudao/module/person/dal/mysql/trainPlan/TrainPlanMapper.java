package cn.iocoder.yudao.module.person.dal.mysql.trainPlan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.trainPlan.TrainPlanDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 人员培训计划审批 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface TrainPlanMapper extends BaseMapperX<TrainPlanDO> {

    default PageResult<TrainPlanDO> selectPage(TrainPlanPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO, TrainPlanDO.class, new MPJLambdaWrapperX<TrainPlanDO>()
                .selectAll(TrainPlanDO.class)
                .selectAs(DeptDO::getName, TrainPlanDO::getApplicantDept)
                .leftJoin(DeptDO.class, DeptDO::getId, TrainPlanDO::getApplicantDept)
                .eqIfPresent(TrainPlanDO::getBpmId, reqVO.getBpmId())
                .likeIfPresent(TrainPlanDO::getTrainName, reqVO.getTrainName())
                .eqIfPresent(TrainPlanDO::getTrainPersonContent, reqVO.getTrainPersonContent())
                .eqIfPresent(TrainPlanDO::getTrainPersonWriteContent, reqVO.getTrainPersonWriteContent())
                .eqIfPresent(TrainPlanDO::getTrainPersonLinkIds, reqVO.getTrainPersonLinkIds())
                .leIfPresent(TrainPlanDO::getTrainStartDate, reqVO.getTrainEndDate())
                .geIfPresent(TrainPlanDO::getTrainEndDate, reqVO.getTrainStartDate())
                // .betweenIfPresent(TrainPlanDO::getTrainStartDate, reqVO.getTrainStartDate(), reqVO.getTrainEndDate())
                .eqIfPresent(TrainPlanDO::getTrainLocation, reqVO.getTrainLocation())
                .eqIfPresent(TrainPlanDO::getTrainCost, reqVO.getTrainCost())
                .eqIfPresent(TrainPlanDO::getTrainContent, reqVO.getTrainContent())
                .eqIfPresent(TrainPlanDO::getHandler, reqVO.getHandler())
                // .eqIfPresent(TrainPlanDO::getApplicantDept, reqVO.getApplicantDept())
                .inIfPresent(TrainPlanDO::getApplicantDept, deptIds)
                .betweenIfPresent(TrainPlanDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TrainPlanDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(TrainPlanDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(TrainPlanDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TrainPlanDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(TrainPlanDO::getFormDatas, reqVO.getFormDatas())
                .orderByDesc(TrainPlanDO::getId));
    }

}
