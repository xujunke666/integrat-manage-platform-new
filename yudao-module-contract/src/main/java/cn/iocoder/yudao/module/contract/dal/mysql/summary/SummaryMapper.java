package cn.iocoder.yudao.module.contract.dal.mysql.summary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryPageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 合同汇总 Mapper
 *
 * 分页查询说明:
 * - 业务方在 SummaryPageReqVO 增加了 4 个查询条件:businessClassify / contractLevel /
 *   contractUndertakeMethod / isOtherContract,这些字段来自 contract_review_sign 表
 *   (合同审签单),不是 contract_summary 自身的字段。
 * - 这 4 个字段任一非空时,需要 LEFT JOIN contract_review_sign
 *   (ON cs.contract_number = crs.project_number),并把这 4 个条件拼到联表 wrapper 上。
 * - 4 个字段全空时,继续走原单表 selectPage,行为不变(避免无谓联表)。
 *
 * @author xu
 */
@Mapper
public interface SummaryMapper extends BaseMapperX<SummaryDO> {

    default PageResult<SummaryDO> selectPage(SummaryPageReqVO reqVO) {
        if (hasCrossTableFilter(reqVO)) {
            return selectJoinPage(reqVO, SummaryDO.class, buildJoinWrapper(reqVO));
        }
        return selectPage(reqVO, buildSimpleWrapper(reqVO));
    }

    /**
     * 是否启用跨表联查 — 任一来自 contract_review_sign 的条件非空即启用
     */
    static boolean hasCrossTableFilter(SummaryPageReqVO reqVO) {
        return ObjectUtils.isNotEmpty(reqVO.getBusinessClassify())
                || ObjectUtils.isNotEmpty(reqVO.getContractLevel())
                || ObjectUtils.isNotEmpty(reqVO.getContractUndertakeMethod())
                || ObjectUtils.isNotEmpty(reqVO.getIsOtherContract())
                || (reqVO.getContractSignTime() != null && reqVO.getContractSignTime().length == 2)
                || (reqVO.getContractExecEndTime() != null && reqVO.getContractExecEndTime().length == 2);
    }

    /**
     * 单表分页(无联表) — 与改造前行为一致
     */
    static LambdaQueryWrapperX<SummaryDO> buildSimpleWrapper(SummaryPageReqVO reqVO) {
        return new LambdaQueryWrapperX<SummaryDO>()
                .eqIfPresent(SummaryDO::getProjectType, reqVO.getProjectType())
                .likeIfPresent(SummaryDO::getContractNumber, reqVO.getContractNumber())
                .likeIfPresent(SummaryDO::getContractName, reqVO.getContractName())
                .likeIfPresent(SummaryDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(SummaryDO::getProjectNowProgress, reqVO.getProjectNowProgress())
                .eqIfPresent(SummaryDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(SummaryDO::getContractAmount, reqVO.getContractAmount())
                .eqIfPresent(SummaryDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(SummaryDO::getContractMainContent, reqVO.getContractMainContent())
                .eqIfPresent(SummaryDO::getPerformanceDeadline, reqVO.getPerformanceDeadline())
                .eqIfPresent(SummaryDO::getFeesPaymentTerms, reqVO.getFeesPaymentTerms())
                .betweenIfPresent(SummaryDO::getContractSignDate, reqVO.getContractSignDate())
                .eqIfPresent(SummaryDO::getProductionUnit, reqVO.getProductionUnit())
                .likeIfPresent(SummaryDO::getOrganizePerson, reqVO.getOrganizePerson())
                .eqIfPresent(SummaryDO::getTransferor, reqVO.getTransferor())
                .betweenIfPresent(SummaryDO::getTransferDate, reqVO.getTransferDate())
                .eqIfPresent(SummaryDO::getArchiveStatus, reqVO.getArchiveStatus())
                .eqIfPresent(SummaryDO::getRemark, reqVO.getRemark())
                .eqIfPresent(SummaryDO::getPaymentNowSituation, reqVO.getPaymentNowSituation())
                .eqIfPresent(SummaryDO::getDisburseNowSituation, reqVO.getDisburseNowSituation())
                .betweenIfPresent(SummaryDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SummaryDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SummaryDO::getDeptId, reqVO.getDeptId())
                .geIfPresent(SummaryDO::getContractAmount, wan(reqVO.getContractAmountMin()))
                .leIfPresent(SummaryDO::getContractAmount, wan(reqVO.getContractAmountMax()))
                .orderByDesc(SummaryDO::getId);
    }

    /**
     * 联表分页 — LEFT JOIN contract_review_sign
     *
     * 关联键:contract_summary.contract_number = contract_review_sign.project_number
     *
     * 注:businessClassify 在 ReviewSignMapper 中使用 likeIfPresent,这里保持一致;
     *     contractLevel / contractUndertakeMethod / isOtherContract 是枚举型,用 eqIfPresent。
     */
    static MPJLambdaWrapperX<SummaryDO> buildJoinWrapper(SummaryPageReqVO reqVO) {
        MPJLambdaWrapperX<SummaryDO> w = new MPJLambdaWrapperX<>();
        w.selectAll(SummaryDO.class)
                .leftJoin(ReviewSignDO.class, ReviewSignDO::getProjectNumber, SummaryDO::getContractNumber)
                .eqIfPresent(SummaryDO::getProjectType, reqVO.getProjectType())
                .likeIfPresent(SummaryDO::getContractNumber, reqVO.getContractNumber())
                .likeIfPresent(SummaryDO::getContractName, reqVO.getContractName())
                .likeIfPresent(SummaryDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(SummaryDO::getProjectNowProgress, reqVO.getProjectNowProgress())
                .eqIfPresent(SummaryDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(SummaryDO::getContractAmount, reqVO.getContractAmount())
                .eqIfPresent(SummaryDO::getClientOrganization, reqVO.getClientOrganization())
                .eqIfPresent(SummaryDO::getContractMainContent, reqVO.getContractMainContent())
                .eqIfPresent(SummaryDO::getPerformanceDeadline, reqVO.getPerformanceDeadline())
                .eqIfPresent(SummaryDO::getFeesPaymentTerms, reqVO.getFeesPaymentTerms())
                .betweenIfPresent(SummaryDO::getContractSignDate, reqVO.getContractSignDate())
                .eqIfPresent(SummaryDO::getProductionUnit, reqVO.getProductionUnit())
                .likeIfPresent(SummaryDO::getOrganizePerson, reqVO.getOrganizePerson())
                .eqIfPresent(SummaryDO::getTransferor, reqVO.getTransferor())
                .betweenIfPresent(SummaryDO::getTransferDate, reqVO.getTransferDate())
                .eqIfPresent(SummaryDO::getArchiveStatus, reqVO.getArchiveStatus())
                .eqIfPresent(SummaryDO::getRemark, reqVO.getRemark())
                .eqIfPresent(SummaryDO::getPaymentNowSituation, reqVO.getPaymentNowSituation())
                .eqIfPresent(SummaryDO::getDisburseNowSituation, reqVO.getDisburseNowSituation())
                .betweenIfPresent(SummaryDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SummaryDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SummaryDO::getDeptId, reqVO.getDeptId())
                .geIfPresent(SummaryDO::getContractAmount, wan(reqVO.getContractAmountMin()))
                .leIfPresent(SummaryDO::getContractAmount, wan(reqVO.getContractAmountMax()))
                .likeIfPresent(ReviewSignDO::getBusinessClassify, reqVO.getBusinessClassify())
                .eqIfPresent(ReviewSignDO::getContractLevel, reqVO.getContractLevel())
                .eqIfPresent(ReviewSignDO::getContractUndertakeMethod, reqVO.getContractUndertakeMethod())
                .eqIfPresent(ReviewSignDO::getIsOtherContract, reqVO.getIsOtherContract())
                .betweenIfPresent(ReviewSignDO::getContractSignTime, reqVO.getContractSignTime())
                .betweenIfPresent(ReviewSignDO::getContractExecEndTime, reqVO.getContractExecEndTime())
                .orderByDesc(SummaryDO::getId);
        return w;
    }

    /** 元 → 万元(用于把前端入参转成 SummaryDO.contract_amount 的单位再比较) */
    static BigDecimal wan(BigDecimal yuan) {
        if (yuan == null) {
            return null;
        }
        return yuan.divide(BigDecimal.valueOf(10000), 4, RoundingMode.HALF_UP);
    }

}
