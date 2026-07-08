package cn.iocoder.yudao.module.contract.dal.mysql.reviewenginEeringSupervision;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目要求确定与评审表（工程监理） Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewEngineeringSupervisionMapper extends BaseMapperX<ReviewEngineeringSupervisionDO> {

    default PageResult<ReviewEngineeringSupervisionDO> selectPage(ReviewEngineeringSupervisionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewEngineeringSupervisionDO>()
                .likeIfPresent(ReviewEngineeringSupervisionDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getContactPersonPhone, reqVO.getContactPersonPhone())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectLeaderDept, reqVO.getProjectLeaderDept())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getSupervisionScope, reqVO.getSupervisionScope())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getSupervisionWorkContent, reqVO.getSupervisionWorkContent())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getSupervisionBasis, reqVO.getSupervisionBasis())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectScale, reqVO.getProjectScale())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectLevel, reqVO.getProjectLevel())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProjectManagementDept, reqVO.getProjectManagementDept())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getContractFiling, reqVO.getContractFiling())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getJobRequirements, reqVO.getJobRequirements())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProposedInvestmentResources, reqVO.getProposedInvestmentResources())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(ReviewEngineeringSupervisionDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(ReviewEngineeringSupervisionDO::getUserId, reqVO.getUserId())
                .orderByDesc(ReviewEngineeringSupervisionDO::getId));
    }

}
