package cn.iocoder.yudao.module.achievement.dal.mysql.review;

import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealPageReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 成果审查 Mapper
 *
 * @author wang
 */
@Mapper
public interface AchievementReviewMapper extends BaseMapperX<AchievementReviewDO> {

    /**
     * 分页查询成果审查
     *
     * @param reqVO 查询条件
     * @return 返回满足条件的成果审查
     */
    default PageResult<AchievementReviewDO> selectPage(AchievementReviewPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AchievementReviewDO>()
                .eq(AchievementReviewDO::getReviewType, ReviewTypeEnum.REVIEW.getType())
                .likeIfPresent(AchievementReviewDO::getProjectName, reqVO.getProjectName())
                .likeIfPresent(AchievementReviewDO::getClientName, reqVO.getClientName())
                .eqIfPresent(AchievementReviewDO::getProjectDeptId, reqVO.getProjectDeptId())
                .eqIfPresent(AchievementReviewDO::getProductionDeptId, reqVO.getProductionDeptId())
                .eqIfPresent(AchievementReviewDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(AchievementReviewDO::getIsMajorProject, reqVO.getIsMajorProject())
                .likeIfPresent(AchievementReviewDO::getContractNumber, reqVO.getContractNumber())
                .likeIfPresent(AchievementReviewDO::getContractName, reqVO.getContractName())
                .eqIfPresent(AchievementReviewDO::getAchievementCategory, reqVO.getAchievementCategory())
                .eqIfPresent(AchievementReviewDO::getAchievementType, reqVO.getAchievementType())
                .eqIfPresent(AchievementReviewDO::getAchievementLevel, reqVO.getAchievementLevel())
                .eqIfPresent(AchievementReviewDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(AchievementReviewDO::getCreateTime));
    }

    /**
     * 分页查询用印申请
     *
     * @param reqVO 查询条件
     * @return 返回满足条件的用印申请
     */
    default PageResult<AchievementReviewDO> selectSealPage(AchievementSealPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AchievementReviewDO>()
                .eq(AchievementReviewDO::getReviewType, ReviewTypeEnum.SEAL.getType())
                .likeIfPresent(AchievementReviewDO::getProjectName, reqVO.getProjectName())
                .likeIfPresent(AchievementReviewDO::getClientName, reqVO.getClientName())
                .eqIfPresent(AchievementReviewDO::getProjectDeptId, reqVO.getProjectDeptId())
                .eqIfPresent(AchievementReviewDO::getProductionDeptId, reqVO.getProductionDeptId())
                .eqIfPresent(AchievementReviewDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(AchievementReviewDO::getIsMajorProject, reqVO.getIsMajorProject())
                .likeIfPresent(AchievementReviewDO::getContractNumber, reqVO.getContractNumber())
                .likeIfPresent(AchievementReviewDO::getContractName, reqVO.getContractName())
                .eqIfPresent(AchievementReviewDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(AchievementReviewDO::getCreateTime));
    }

    /**
     * 分页查询技术咨询
     *
     * @param reqVO 查询条件
     * @return 返回满足条件的技术咨询
     */
    default PageResult<AchievementReviewDO> selectConsultPage(AchievementConsultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AchievementReviewDO>()
                .eq(AchievementReviewDO::getReviewType, ReviewTypeEnum.CONSULT.getType())
                .likeIfPresent(AchievementReviewDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(AchievementReviewDO::getProjectDeptId, reqVO.getProjectDeptId())
                .eqIfPresent(AchievementReviewDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(AchievementReviewDO::getIsMajorProject, reqVO.getIsMajorProject())
                .likeIfPresent(AchievementReviewDO::getContractNumber, reqVO.getContractNumber())
                .likeIfPresent(AchievementReviewDO::getContractName, reqVO.getContractName())
                .eqIfPresent(AchievementReviewDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(AchievementReviewDO::getConsultType, reqVO.getConsultType())
                .eqIfPresent(AchievementReviewDO::getConsultForm, reqVO.getConsultForm())
                .orderByDesc(AchievementReviewDO::getCreateTime));
    }

    /**
     * 根据流程实例id获取技术成果审查
     *
     * @param processInstanceId 流程实例id
     * @return 存在，则返回对应的技术成果审查；否则，返回null
     */
    default AchievementReviewDO getByProcessInstanceId(String processInstanceId) {
        return selectOne(AchievementReviewDO::getProcessInstanceId, processInstanceId);
    }

    /**
     * 根据id查询所有字段
     *
     * @param id 主键
     * @return 返回所有字段信息
     */
    default AchievementReviewDO getById(Long id) {
        return selectOne(new LambdaQueryWrapperX<AchievementReviewDO>()
                .eq(AchievementReviewDO::getId, id).select(AchievementReviewDO.class, f->true));
    }

    /**
     * 更新审查流程实例
     *
     * @param id 审查id
     * @param processInstanceId 流程实例id
     * @return 返回更新记录数
     */
    default int updateProcessInstanceId(Long id, String processInstanceId) {
        LambdaUpdateWrapper<AchievementReviewDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AchievementReviewDO::getId, id)
                .set(AchievementReviewDO::getProcessInstanceId, processInstanceId)
                .set(AchievementReviewDO::getProcessStarter, SecurityFrameworkUtils.getLoginUserNickname())
                .set(AchievementReviewDO::getProcessStartTime, LocalDateTime.now())
                .set(AchievementReviewDO::getProcessStatus, BpmTaskStatusEnum.RUNNING.getStatus());
        return update(null, updateWrapper);
    }

    /**
     * 更新审查流程状态
     *
     * @param processInstanceId 流程实例id
     * @param processStatus 流程状态
     * @return 返回更新记录数
     */
    default int updateProcessStatus(String processInstanceId, Integer processStatus) {
        LambdaUpdateWrapper<AchievementReviewDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AchievementReviewDO::getProcessInstanceId, processInstanceId)
                .set(AchievementReviewDO::getProcessStatus, processStatus);
        return update(null, updateWrapper);
    }

    /**
     * 更新审查流程状态
     *
     * @param id 审查id
     * @param processStatus 流程状态
     * @return 返回更新记录数
     */
    default int updateProcessStatus(Long id, Integer processStatus) {
        LambdaUpdateWrapper<AchievementReviewDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AchievementReviewDO::getId, id)
                .set(AchievementReviewDO::getProcessStatus, processStatus);
        return update(null, updateWrapper);
    }

    /**
     * 更新审查流程状态和流程表单数据
     *
     * @param id 审查id
     * @param processStatus 流程状态
     * @param formDatas 流程表单
     * @return 返回更新记录数
     */
    default int updateProcessStatusAndFormData(Long id, Integer processStatus, List<FormData> formDatas) {
        LambdaUpdateWrapper<AchievementReviewDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AchievementReviewDO::getId, id)
                .set(AchievementReviewDO::getProcessStatus, processStatus)
                .set(AchievementReviewDO::getProcessEndTime, LocalDateTime.now())
                .set(AchievementReviewDO::getFormDatas, JsonUtils.toJsonString(formDatas));
        return update(null, updateWrapper);
    }
}
