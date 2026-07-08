package cn.iocoder.yudao.module.achievement.service.info;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaDeleteReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaDO;

import java.util.List;

/**
 * 项目文件 Service 接口
 *
 * @author wang
 */
public interface AchievementMediaService {

    /**
     * 创建项目文件
     *
     * @param createReqVO 创建信息
     * @return 编号列表
     */
    List<Long> createFile(AchievementMediaSaveReqVO createReqVO);

    /**
     * 更新项目文件
     *
     * @param updateReqVO 更新信息
     */
    void updateFile(AchievementMediaSaveReqVO updateReqVO);

    /**
     * 删除项目文件
     *
     * @param id 编号
     */
    void deleteFile(Long id);

    /**
     * 获得项目文件
     *
     * @param id 编号
     * @return 项目文件
     */
    AchievementMediaDO getFile(Long id);

    /**
     * 获得项目文件详情
     *
     * @param id 编号
     * @return 项目文件
     */
    AchievementMediaRespVO getFileDetail(Long id);

    /**
     * 获得项目文件分页
     *
     * @param pageReqVO 分页查询
     * @return 项目文件分页
     */
    PageResult<AchievementMediaRespVO> getFilePage(AchievementMediaPageReqVO pageReqVO);

    /**
     * 批量删除指定项目的指定文件
     *
     * @param reqVO 删除请求
     */
    void deleteFiles(AchievementMediaDeleteReqVO reqVO);
}
