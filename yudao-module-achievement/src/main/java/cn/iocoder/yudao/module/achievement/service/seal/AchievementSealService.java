package cn.iocoder.yudao.module.achievement.service.seal;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileBatchSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealedFileSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import org.flowable.task.service.delegate.DelegateTask;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * 成果用印申请 Service 接口
 *
 * @author wang
 */
public interface AchievementSealService {

    /**
     * 创建成果用印申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAchievementSeal(@Validated AchievementSealSaveReqVO createReqVO);

    /**
     * 更新成果用印申请
     *
     * @param updateReqVO 更新信息
     */
    void updateAchievementSeal(@Validated AchievementSealSaveReqVO updateReqVO);

    /**
     * 删除成果用印申请
     *
     * @param id 编号
     */
    void deleteAchievementSeal(Long id);

    /**
     * 获得成果用印申请
     *
     * @param id 编号
     * @return 成果用印申请
     */
    AchievementReviewDO getAchievementSeal(Long id);

    /**
     * 获得成果用印申请详情
     *
     * @param id 编号
     * @return 成果用印申请
     */
    AchievementSealRespVO getAchievementSealDetail(Long id);

    /**
     * 获得重新发起的成果用印申请详情
     *
     * @param id 编号
     * @return 成果用印申请
     */
    AchievementSealRespVO restartAchievementSeal(Long id);

    /**
     * 获得成果用印申请分页
     *
     * @param pageReqVO 分页查询
     * @return 成果用印申请分页
     */
    PageResult<AchievementReviewDO> getAchievementSealPage(AchievementSealPageReqVO pageReqVO);

    /**
     * 保存并发起成果用印申请流程
     *
     * @param reqVO 提交信息
     */
    void submitAchievementSeal(@Validated AchievementSealSaveReqVO reqVO);

    /**
     * 更新流程审批状态和流程数据
     *
     * @param processInstanceId 流程实例id
     * @param status 状态
     */
    void updateProcessStatusAndFormData(String processInstanceId, Integer status, List<FormData> formDatas);

    /**
     * 保存盖章稿
     *
     * @param reqVO 盖章稿请求
     */
    void saveSealedFile(AchievementSealedFileSaveReqVO reqVO);
}
