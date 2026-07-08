package cn.iocoder.yudao.module.contract.dal.mysql.reviewconSultation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目要求确定与评审表（咨询） Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewConsultationMapper extends BaseMapperX<ReviewConsultationDO> {

    default PageResult<ReviewConsultationDO> selectPage(ReviewConsultationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewConsultationDO>()
                .likeIfPresent(ReviewConsultationDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ReviewConsultationDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewConsultationDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(ReviewConsultationDO::getContactPersonPhone, reqVO.getContactPersonPhone())
                .eqIfPresent(ReviewConsultationDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ReviewConsultationDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(ReviewConsultationDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ReviewConsultationDO::getProjectLeaderDept, reqVO.getProjectLeaderDept())
                .eqIfPresent(ReviewConsultationDO::getWorkContent, reqVO.getWorkContent())
                .eqIfPresent(ReviewConsultationDO::getJobRequirements, reqVO.getJobRequirements())
                .eqIfPresent(ReviewConsultationDO::getProposedInvestmentResources, reqVO.getProposedInvestmentResources())
                .eqIfPresent(ReviewConsultationDO::getPlanServiceDuration, reqVO.getPlanServiceDuration())
                .eqIfPresent(ReviewConsultationDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(ReviewConsultationDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(ReviewConsultationDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(ReviewConsultationDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(ReviewConsultationDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewConsultationDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(ReviewConsultationDO::getUserId, reqVO.getUserId())
                .orderByDesc(ReviewConsultationDO::getId));
    }

}
