package cn.iocoder.yudao.module.qualitysafety.dal.mysql.sealApplication;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.sealApplication.SealApplicationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用印申请 Mapper
 *
 * @author xu
 */
@Mapper
public interface SealApplicationMapper extends BaseMapperX<SealApplicationDO> {


    default PageResult<SealApplicationDO> selectPage(SealApplicationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SealApplicationDO>()
                .eqIfPresent(SealApplicationDO::getProjectManageId, reqVO.getProjectManageId())
                .eqIfPresent(SealApplicationDO::getQualitySafetyFileId, reqVO.getQualitySafetyFileId())
                .eqIfPresent(SealApplicationDO::getCategory, reqVO.getCategory())
                .likeIfPresent(SealApplicationDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(SealApplicationDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(SealApplicationDO::getSubmittingUnit, reqVO.getSubmittingUnit())
                .likeIfPresent(SealApplicationDO::getContractName, reqVO.getContractName())
                .eqIfPresent(SealApplicationDO::getReviewMaterialCategory, reqVO.getReviewMaterialCategory())
                .eqIfPresent(SealApplicationDO::getProjectOverview, reqVO.getProjectOverview())
                .eqIfPresent(SealApplicationDO::getReviewContentBrief, reqVO.getReviewContentBrief())
                .eqIfPresent(SealApplicationDO::getAttachment, reqVO.getAttachment())
                .eqIfPresent(SealApplicationDO::getFiller, reqVO.getFiller())
                .betweenIfPresent(SealApplicationDO::getFillDate, reqVO.getFillDate())
                .betweenIfPresent(SealApplicationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SealApplicationDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(SealApplicationDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(SealApplicationDO::getFormDatas, reqVO.getFormDatas())
                .orderByDesc(SealApplicationDO::getId));
    }
}
