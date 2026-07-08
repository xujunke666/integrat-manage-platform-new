package cn.iocoder.yudao.module.contract.dal.mysql.reviewResearch;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目要求确定与评审表（科研） Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewResearchMapper extends BaseMapperX<ReviewResearchDO> {

    default PageResult<ReviewResearchDO> selectPage(ReviewResearchPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewResearchDO>()
                .likeIfPresent(ReviewResearchDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ReviewResearchDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewResearchDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(ReviewResearchDO::getContactPersonPhone, reqVO.getContactPersonPhone())
                .eqIfPresent(ReviewResearchDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ReviewResearchDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(ReviewResearchDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ReviewResearchDO::getProjectLeaderDept, reqVO.getProjectLeaderDept())
                .eqIfPresent(ReviewResearchDO::getWorkContent, reqVO.getWorkContent())
                .eqIfPresent(ReviewResearchDO::getJobRequirements, reqVO.getJobRequirements())
                .eqIfPresent(ReviewResearchDO::getProposedInvestmentResources, reqVO.getProposedInvestmentResources())
                .eqIfPresent(ReviewResearchDO::getPlanServiceDuration, reqVO.getPlanServiceDuration())
                .eqIfPresent(ReviewResearchDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(ReviewResearchDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(ReviewResearchDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(ReviewResearchDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(ReviewResearchDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewResearchDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(ReviewResearchDO::getUserId, reqVO.getUserId())
                .orderByDesc(ReviewResearchDO::getId));
    }

}
