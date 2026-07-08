package cn.iocoder.yudao.module.contract.dal.mysql.tenderInfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 招标/采购项目信息 Mapper
 *
 * @author xu
 */
@Mapper
public interface TenderInfoMapper extends BaseMapperX<TenderInfoDO> {

    default PageResult<TenderInfoDO> selectPage(TenderInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TenderInfoDO>()
                .likeIfPresent(TenderInfoDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(TenderInfoDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(TenderInfoDO::getTenderNumber, reqVO.getTenderNumber())
                .eqIfPresent(TenderInfoDO::getIsMajor, reqVO.getIsMajor())
                .eqIfPresent(TenderInfoDO::getEngineeringGrade, reqVO.getEngineeringGrade())
                .eqIfPresent(TenderInfoDO::getProjectScale, reqVO.getProjectScale())
                .eqIfPresent(TenderInfoDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(TenderInfoDO::getTenderer, reqVO.getTenderer())
                .eqIfPresent(TenderInfoDO::getBidderLevel, reqVO.getBidderLevel())
                .eqIfPresent(TenderInfoDO::getTenderForm, reqVO.getTenderForm())
                .eqIfPresent(TenderInfoDO::getAgency, reqVO.getAgency())
                .eqIfPresent(TenderInfoDO::getOpeningMethod, reqVO.getOpeningMethod())
                .eqIfPresent(TenderInfoDO::getTradingPlatform, reqVO.getTradingPlatform())
                .eqIfPresent(TenderInfoDO::getBidBondAmountWan, reqVO.getBidBondAmountWan())
                .eqIfPresent(TenderInfoDO::getControlPriceWan, reqVO.getControlPriceWan())
                .eqIfPresent(TenderInfoDO::getBidDeadline, reqVO.getBidDeadline())
                .betweenIfPresent(TenderInfoDO::getBidOpeningTime, reqVO.getBidOpeningTime())
                .eqIfPresent(TenderInfoDO::getProductionUnit, reqVO.getProductionUnit())
                .eqIfPresent(TenderInfoDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(TenderInfoDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(TenderInfoDO::getProjectLeaderMobile, reqVO.getProjectLeaderMobile())
                .eqIfPresent(TenderInfoDO::getIsUnion, reqVO.getIsUnion())
                .eqIfPresent(TenderInfoDO::getConsortiumUnits, reqVO.getConsortiumUnits())
                .eqIfPresent(TenderInfoDO::getProposalFormat, reqVO.getProposalFormat())
                .eqIfPresent(TenderInfoDO::getProposalDeadline, reqVO.getProposalDeadline())
                .eqIfPresent(TenderInfoDO::getProposalSupportStaff, reqVO.getProposalSupportStaff())
                .eqIfPresent(TenderInfoDO::getTenderDocuments, reqVO.getTenderDocuments())
                .eqIfPresent(TenderInfoDO::getProjectOverview, reqVO.getProjectOverview())
                .eqIfPresent(TenderInfoDO::getBidderQualificationRequirements, reqVO.getBidderQualificationRequirements())
                .eqIfPresent(TenderInfoDO::getPlannedResources, reqVO.getPlannedResources())
                .eqIfPresent(TenderInfoDO::getBiddersScheduledPersonnel, reqVO.getBiddersScheduledPersonnel())
                .eqIfPresent(TenderInfoDO::getBiddersNoShowPersonnel, reqVO.getBiddersNoShowPersonnel())
                .eqIfPresent(TenderInfoDO::getRiskAnalysis, reqVO.getRiskAnalysis())
                .eqIfPresent(TenderInfoDO::getDeclaringUnit, reqVO.getDeclaringUnit())
                .eqIfPresent(TenderInfoDO::getHandler, reqVO.getHandler())
                .eqIfPresent(TenderInfoDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(TenderInfoDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(TenderInfoDO::getUserId, reqVO.getUserId())
                .orderByDesc(TenderInfoDO::getId));
    }

}
