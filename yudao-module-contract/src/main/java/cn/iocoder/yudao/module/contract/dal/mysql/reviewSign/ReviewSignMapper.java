package cn.iocoder.yudao.module.contract.dal.mysql.reviewSign;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 合同审签单 Mapper
 *
 * @author xu
 */
@Mapper
public interface ReviewSignMapper extends BaseMapperX<ReviewSignDO> {

    default PageResult<ReviewSignDO> selectPage(ReviewSignPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReviewSignDO>()
                .likeIfPresent(ReviewSignDO::getProjectName, reqVO.getProjectName())
                .likeIfPresent(ReviewSignDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ReviewSignDO::getContractSignQualification, reqVO.getContractSignQualification())
                .likeIfPresent(ReviewSignDO::getContractSignName, reqVO.getContractSignName())
                .eqIfPresent(ReviewSignDO::getContractLevel, reqVO.getContractLevel())
                .eqIfPresent(ReviewSignDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(ReviewSignDO::getContractAmount, reqVO.getContractAmount())
                .likeIfPresent(ReviewSignDO::getBusinessClassify, reqVO.getBusinessClassify())
                .eqIfPresent(ReviewSignDO::getProjectLevel, reqVO.getProjectLevel())
                .betweenIfPresent(ReviewSignDO::getContractSignTime, reqVO.getContractSignTime())
                .betweenIfPresent(ReviewSignDO::getContractExecStartTime, reqVO.getContractExecStartTime())
                .betweenIfPresent(ReviewSignDO::getContractExecEndTime, reqVO.getContractExecEndTime())
                .eqIfPresent(ReviewSignDO::getContractUndertakeMethod, reqVO.getContractUndertakeMethod())
                .eqIfPresent(ReviewSignDO::getIsOtherContract, reqVO.getIsOtherContract())
                .eqIfPresent(ReviewSignDO::getOrganizer, reqVO.getOrganizer())
                .eqIfPresent(ReviewSignDO::getOrganizeDept, reqVO.getOrganizeDept())
                .eqIfPresent(ReviewSignDO::getOrganizePerson, reqVO.getOrganizePerson())
                .eqIfPresent(ReviewSignDO::getIsCorporationSign, reqVO.getIsCorporationSign())
                .eqIfPresent(ReviewSignDO::getOpinionLegalCounsel, reqVO.getOpinionLegalCounsel())
                .eqIfPresent(ReviewSignDO::getOpinionLegalCounselAttachmentIds, reqVO.getOpinionLegalCounselAttachmentIds())
                .eqIfPresent(ReviewSignDO::getOnlineAttachmentLink, reqVO.getOnlineAttachmentLink())
                .eqIfPresent(ReviewSignDO::getOfflineAttachmentLinkIds, reqVO.getOfflineAttachmentLinkIds())
                .eqIfPresent(ReviewSignDO::getContractReviewApprovalDraftIds, reqVO.getContractReviewApprovalDraftIds())
                .eqIfPresent(ReviewSignDO::getContractPendingReviewAttachmentIds, reqVO.getContractPendingReviewAttachmentIds())
                .eqIfPresent(ReviewSignDO::getStampedOriginalContractIds, reqVO.getStampedOriginalContractIds())
                .eqIfPresent(ReviewSignDO::getMainContent, reqVO.getMainContent())
                .eqIfPresent(ReviewSignDO::getPayMethod, reqVO.getPayMethod())
                .eqIfPresent(ReviewSignDO::getSituationDescription, reqVO.getSituationDescription())
                .eqIfPresent(ReviewSignDO::getUndertaker, reqVO.getUndertaker())
                .betweenIfPresent(ReviewSignDO::getCreateTime, reqVO.getCreateTime())
                .inIfPresent(ReviewSignDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(ReviewSignDO::getMainContractInformation, reqVO.getMainContractInformation())
                .eqIfPresent(ReviewSignDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ReviewSignDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(ReviewSignDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ReviewSignDO::getContractType,reqVO.getContractType())
                .eqIfPresent(ReviewSignDO::getCapitalSource,reqVO.getCapitalSource())
                .eqIfPresent(ReviewSignDO::getIsAttendMeeting,reqVO.getIsAttendMeeting())
                .eqIfPresent(ReviewSignDO::getMeetingType,reqVO.getMeetingType())
                .eqIfPresent(ReviewSignDO::getIsPartyBLegalRepresentative,reqVO.getIsPartyBLegalRepresentative())
                .eqIfPresent(ReviewSignDO::getAuthorizationLetterIds,reqVO.getAuthorizationLetterIds())
                .eqIfPresent(ReviewSignDO::getProgressPlan,reqVO.getProgressPlan())
                .orderByDesc(ReviewSignDO::getId));
    }

}
