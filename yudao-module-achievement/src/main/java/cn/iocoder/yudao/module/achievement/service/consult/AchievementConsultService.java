package cn.iocoder.yudao.module.achievement.service.consult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * 技术咨询 Service 接口
 *
 * @author wang
 */
public interface AchievementConsultService {

    /**
     * 创建技术咨询
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAchievementConsult(@Validated AchievementConsultSaveReqVO createReqVO);

    /**
     * 更新技术咨询
     *
     * @param updateReqVO 更新信息
     */
    void updateAchievementConsult(@Validated AchievementConsultSaveReqVO updateReqVO);

    /**
     * 删除技术咨询
     *
     * @param id 编号
     */
    void deleteAchievementConsult(Long id);

    /**
     * 获得技术咨询详情
     *
     * @param id 编号
     * @return 技术咨询
     */
    AchievementConsultRespVO getAchievementConsultDetail(Long id);

    /**
     * 获得重新发起的技术咨询详情
     *
     * @param id 编号
     * @return 技术咨询
     */
    AchievementConsultRespVO restartAchievementConsult(Long id);

    /**
     * 获得技术咨询分页
     *
     * @param pageReqVO 分页查询
     * @return 技术咨询分页
     */
    PageResult<AchievementReviewDO> getAchievementConsultPage(AchievementConsultPageReqVO pageReqVO);

    /**
     * 保存并发起技术咨询流程
     *
     * @param reqVO 提交信息
     */
    void submitAchievementConsult(@Validated AchievementConsultSaveReqVO reqVO);

    /**
     * 更新流程审批状态和流程数据
     *
     * @param processInstanceId 流程实例id
     * @param status 状态
     */
    void updateProcessStatusAndFormData(String processInstanceId, Integer status, List<FormData> formDatas);
}
