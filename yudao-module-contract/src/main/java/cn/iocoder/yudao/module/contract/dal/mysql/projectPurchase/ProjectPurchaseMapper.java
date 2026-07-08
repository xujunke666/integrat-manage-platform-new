package cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchasePageReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 合同管理-项目/采购评审 Mapper
 *
 * @author xu
 */
@Mapper
public interface ProjectPurchaseMapper extends BaseMapperX<ProjectPurchaseDO> {

    default PageResult<ProjectPurchaseDO> selectPage(ProjectPurchasePageReqVO reqVO) {
        LambdaQueryWrapperX<ProjectPurchaseDO> queryWrapper = new LambdaQueryWrapperX<ProjectPurchaseDO>()
                .eqIfPresent(ProjectPurchaseDO::getProjectType, reqVO.getProjectType())
                .likeIfPresent(ProjectPurchaseDO::getProjectName, reqVO.getProjectName())
                .likeIfPresent(ProjectPurchaseDO::getProjectLeaderName, reqVO.getProjectLeaderName())
                .eqIfPresent(ProjectPurchaseDO::getProjectAmount, reqVO.getProjectAmount())
                .eqIfPresent(ProjectPurchaseDO::getCurrentNode, reqVO.getCurrentNode())
                .eqIfPresent(ProjectPurchaseDO::getCurrentNodeCode, reqVO.getCurrentNodeCode())
                .inIfPresent(ProjectPurchaseDO::getProcessStatus, reqVO.getProcessStatus())
                .betweenIfPresent(ProjectPurchaseDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProjectPurchaseDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ProjectPurchaseDO::getTenderNumber, reqVO.getTenderNumber())
                .eqIfPresent(ProjectPurchaseDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(ProjectPurchaseDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ProjectPurchaseDO::getAutoGenNumber, reqVO.getAutoGenNumber())
                .orderByDesc(ProjectPurchaseDO::getId);

        // 同时查询 projectNumber（投标/直接委托）或 autoGenNumber（采购评审）
        if (reqVO.getProjectNumber() != null) {
            queryWrapper.and(wrapper -> wrapper
                    .like(ProjectPurchaseDO::getProjectNumber, reqVO.getProjectNumber())
                    .or()
                    .like(ProjectPurchaseDO::getAutoGenNumber, reqVO.getProjectNumber()));
        }

        // 处理流程发起时间和结束时间的范围查询
        // - 只输入开始时间：查询该时间之后的数据
        // - 只输入结束时间：查询该时间之前的数据
        // - 同时输入两者：查询中间的数据
        if (reqVO.getProcessStartTimeTs() != null && reqVO.getProcessEndTimeTs() != null) {
            queryWrapper.between(ProjectPurchaseDO::getProcessStartTime, reqVO.getProcessStartTimeTs(), reqVO.getProcessEndTimeTs());
        } else if (reqVO.getProcessStartTimeTs() != null) {
            queryWrapper.ge(ProjectPurchaseDO::getProcessStartTime, reqVO.getProcessStartTimeTs());
        } else if (reqVO.getProcessEndTimeTs() != null) {
            queryWrapper.le(ProjectPurchaseDO::getProcessStartTime, reqVO.getProcessEndTimeTs());
        }

        return selectPage(reqVO, queryWrapper);
    }

    Integer updateStatusByTypeNumber(@Param("processInstanceId") String processInstanceId, @Param("status") String status, @Param("processEndTime") Long processEndTime);

}
