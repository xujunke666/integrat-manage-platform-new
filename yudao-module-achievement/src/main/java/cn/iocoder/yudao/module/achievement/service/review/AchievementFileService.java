package cn.iocoder.yudao.module.achievement.service.review;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFilePageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;

import java.util.List;

/**
 * 成果审查文件 Service 接口
 *
 * @author wang
 */
public interface AchievementFileService {
    /**
     * 获得成果审查文件
     *
     * @param id 编号
     * @return 成果审查文件
     */
    AchievementFileDO getAchievementFile(Long id);

    /**
     * 获得成果审查文件分页
     * 带盖章稿url，用于成果技术概况
     *
     * @param pageReqVO 分页查询
     * @return 成果审查文件分页
     */
    PageResult<AchievementFileRespVO> getAchievementFilePage(AchievementFilePageReqVO pageReqVO);

    /**
     * 根据审查id获取成果文件列表
     * 不带盖章稿url，用于成果技术审查页面
     *
     * @param achievementId 审查id
     * @return 返回成果文件列表
     */
    List<AchievementFileRespVO> getListByAchievementId(Long achievementId);
}
