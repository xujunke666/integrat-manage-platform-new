package cn.iocoder.yudao.module.achievement.service.review;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileBatchSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskReturnEvent;
import org.flowable.task.service.delegate.DelegateTask;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * 成果审查 Service 接口
 *
 * @author wang
 */
public interface AchievementReviewService {

    /**
     * 创建成果审查
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAchievementReview(@Validated AchievementReviewSaveReqVO createReqVO);

    /**
     * 更新成果审查
     *
     * @param updateReqVO 更新信息
     */
    void updateAchievementReview(@Validated AchievementReviewSaveReqVO updateReqVO);

    /**
     * 删除成果审查
     *
     * @param id 编号
     */
    void deleteAchievementReview(Long id);

    /**
     * 获得成果审查
     *
     * @param id 编号
     * @return 成果审查
     */
    AchievementReviewDO getAchievementReview(Long id);

    /**
     * 获得成果审查详情
     *
     * @param id 编号
     * @return 成果审查
     */
    AchievementReviewRespVO getAchievementReviewDetail(Long id);

    /**
     * 获得重新发起的成果审查详情
     *
     * @param id 编号
     * @return 成果审查
     */
    AchievementReviewRespVO restartAchievementReview(Long id);

    /**
     * 获得成果审查分页
     *
     * @param pageReqVO 分页查询
     * @return 成果审查分页
     */
    PageResult<AchievementReviewDO> getAchievementReviewPage(AchievementReviewPageReqVO pageReqVO);

    /**
     * 保存并发起成果审查流程
     *
     * @param reqVO 提交信息
     */
    void submitAchievementReview(@Validated AchievementReviewSaveReqVO reqVO);

    /**
     * 更新流程审批状态和流程数据
     *
     * @param processInstanceId 流程实例id
     * @param status 状态
     */
    void updateProcessStatusAndFormData(String processInstanceId, Integer status, List<FormData> formDatas);

    /**
     * 保存成果修订文件
     *
     * @param reqVO 修订文件信息
     */
    void saveReviseFile(@Validated AchievementRevisedFileBatchSaveReqVO reqVO);

    /**
     * 创建修订稿上传任务，并更新审查状态
     *
     * @param delegateTask 流程事件监听任务
     */
    void createReviseTask(DelegateTask delegateTask);

    /**
     * 提交修订稿上传任务，并更新审查状态
     *
     * @param delegateTask 流程事件监听任务
     */
    void submitReviseTask(DelegateTask delegateTask);

    /**
     * 创建修订稿上传任务，并更新审查状态
     *
     * @param event 任务回退事件
     */
    void createReviseTask(BpmTaskReturnEvent event);

    /**
     * 提交修订稿上传任务，并更新审查状态
     *
     * @param event 任务完成事件
     */
    void submitReviseTask(BpmTaskCompletedEvent event);
}
