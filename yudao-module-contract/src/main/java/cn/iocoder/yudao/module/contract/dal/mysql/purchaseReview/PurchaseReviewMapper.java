package cn.iocoder.yudao.module.contract.dal.mysql.purchaseReview;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 采购评审 Mapper
 *
 * @author xu
 */
@Mapper
public interface PurchaseReviewMapper extends BaseMapperX<PurchaseReviewDO> {

    default PageResult<PurchaseReviewDO> selectPage(PurchaseReviewPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PurchaseReviewDO>()
                .eqIfPresent(PurchaseReviewDO::getPurchaseDocNum, reqVO.getPurchaseDocNum())
                .eqIfPresent(PurchaseReviewDO::getProjectType, reqVO.getProjectType())
                .eqIfPresent(PurchaseReviewDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(PurchaseReviewDO::getEngineer, reqVO.getEngineer())
                .eqIfPresent(PurchaseReviewDO::getProjectLeaderId, reqVO.getProjectLeaderId())
                .eqIfPresent(PurchaseReviewDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(PurchaseReviewDO::getProjectLeaderMobile, reqVO.getProjectLeaderMobile())
                .likeIfPresent(PurchaseReviewDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(PurchaseReviewDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(PurchaseReviewDO::getContractAmount, reqVO.getContractAmount())
                .likeIfPresent(PurchaseReviewDO::getSupplierName, reqVO.getSupplierName())
                .eqIfPresent(PurchaseReviewDO::getTotalBudget, reqVO.getTotalBudget())
                .betweenIfPresent(PurchaseReviewDO::getContractSignDate, reqVO.getContractSignDate())
                .eqIfPresent(PurchaseReviewDO::getProjectOwner, reqVO.getProjectOwner())
                .eqIfPresent(PurchaseReviewDO::getServicePeriodProject, reqVO.getServicePeriodProject())
                .eqIfPresent(PurchaseReviewDO::getWorkContent, reqVO.getWorkContent())
                .eqIfPresent(PurchaseReviewDO::getPurchaseReason, reqVO.getPurchaseReason())
                .eqIfPresent(PurchaseReviewDO::getSuppliersInformation, reqVO.getSuppliersInformation())
                .eqIfPresent(PurchaseReviewDO::getPurchaseProject, reqVO.getPurchaseProject())
                .eqIfPresent(PurchaseReviewDO::getCargo, reqVO.getCargo())
                .eqIfPresent(PurchaseReviewDO::getPurchaseServiceItem, reqVO.getPurchaseServiceItem())
                .eqIfPresent(PurchaseReviewDO::getPurchaseServicePeriod, reqVO.getPurchaseServicePeriod())
                .eqIfPresent(PurchaseReviewDO::getOtherRelatedRequirements, reqVO.getOtherRelatedRequirements())
                .eqIfPresent(PurchaseReviewDO::getPurchaseWay, reqVO.getPurchaseWay())
                .eqIfPresent(PurchaseReviewDO::getRelevantAttachmentsIds, reqVO.getRelevantAttachmentsIds())
                .eqIfPresent(PurchaseReviewDO::getSupplementaryAttachmentsIds, reqVO.getSupplementaryAttachmentsIds())
                .eqIfPresent(PurchaseReviewDO::getApplyUnit, reqVO.getApplyUnit())
                .eqIfPresent(PurchaseReviewDO::getResponsiblePerson, reqVO.getResponsiblePerson())
                .eqIfPresent(PurchaseReviewDO::getHandler, reqVO.getHandler())
                .betweenIfPresent(PurchaseReviewDO::getDeclarationDate, reqVO.getDeclarationDate())
                .eqIfPresent(PurchaseReviewDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(PurchaseReviewDO::getProcessStatus, reqVO.getStatus())
                .eqIfPresent(PurchaseReviewDO::getUserId, reqVO.getUserId())
                .eqIfPresent(PurchaseReviewDO::getAutoGenNumber, reqVO.getAutoGenNumber())
                .orderByDesc(PurchaseReviewDO::getId));
    }

}
