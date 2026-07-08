package cn.iocoder.yudao.module.contract.dal.mysql.reviewSupervision;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision.ReviewSupervisionDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目要求确定与评审表（监督评估） Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewSupervisionMapper extends BaseMapperX<ReviewSupervisionDO> {

    default PageResult<ReviewSupervisionDO> selectPage(ReviewSupervisionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewSupervisionDO>()
                .likeIfPresent(ReviewSupervisionDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ReviewSupervisionDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewSupervisionDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(ReviewSupervisionDO::getContactPersonPhone, reqVO.getContactPersonPhone())
                .eqIfPresent(ReviewSupervisionDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ReviewSupervisionDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(ReviewSupervisionDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ReviewSupervisionDO::getProjectLeaderDept, reqVO.getProjectLeaderDept())
                .eqIfPresent(ReviewSupervisionDO::getWorkContent, reqVO.getWorkContent())
                .eqIfPresent(ReviewSupervisionDO::getJobRequirements, reqVO.getJobRequirements())
                .eqIfPresent(ReviewSupervisionDO::getProposedInvestmentResources, reqVO.getProposedInvestmentResources())
                .eqIfPresent(ReviewSupervisionDO::getPlanServiceDuration, reqVO.getPlanServiceDuration())
                .eqIfPresent(ReviewSupervisionDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(ReviewSupervisionDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(ReviewSupervisionDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(ReviewSupervisionDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(ReviewSupervisionDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewSupervisionDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(ReviewSupervisionDO::getUserId, reqVO.getUserId())
                .orderByDesc(ReviewSupervisionDO::getId));
    }

}
