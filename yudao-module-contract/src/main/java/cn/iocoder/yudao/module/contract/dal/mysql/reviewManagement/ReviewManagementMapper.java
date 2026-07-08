package cn.iocoder.yudao.module.contract.dal.mysql.reviewManagement;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目要求确定与评审表（项目管理） Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewManagementMapper extends BaseMapperX<ReviewManagementDO> {

    default PageResult<ReviewManagementDO> selectPage(ReviewManagementPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewManagementDO>()
                .likeIfPresent(ReviewManagementDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ReviewManagementDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewManagementDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(ReviewManagementDO::getContactPersonPhone, reqVO.getContactPersonPhone())
                .eqIfPresent(ReviewManagementDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ReviewManagementDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(ReviewManagementDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ReviewManagementDO::getProjectLeaderDept, reqVO.getProjectLeaderDept())
                .eqIfPresent(ReviewManagementDO::getSupervisionScope, reqVO.getSupervisionScope())
                .eqIfPresent(ReviewManagementDO::getSupervisionWorkContent, reqVO.getSupervisionWorkContent())
                .eqIfPresent(ReviewManagementDO::getSupervisionBasis, reqVO.getSupervisionBasis())
                .eqIfPresent(ReviewManagementDO::getProjectScale, reqVO.getProjectScale())
                .eqIfPresent(ReviewManagementDO::getProjectLevel, reqVO.getProjectLevel())
                .eqIfPresent(ReviewManagementDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(ReviewManagementDO::getProjectManagementDept, reqVO.getProjectManagementDept())
                .eqIfPresent(ReviewManagementDO::getContractFiling, reqVO.getContractFiling())
                .eqIfPresent(ReviewManagementDO::getJobRequirements, reqVO.getJobRequirements())
                .eqIfPresent(ReviewManagementDO::getProposedInvestmentResources, reqVO.getProposedInvestmentResources())
                .eqIfPresent(ReviewManagementDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(ReviewManagementDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(ReviewManagementDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(ReviewManagementDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(ReviewManagementDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewManagementDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(ReviewManagementDO::getUserId, reqVO.getUserId())
                .orderByDesc(ReviewManagementDO::getId));
    }

}
