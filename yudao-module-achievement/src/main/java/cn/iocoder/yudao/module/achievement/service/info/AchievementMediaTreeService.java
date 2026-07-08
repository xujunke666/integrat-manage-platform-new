package cn.iocoder.yudao.module.achievement.service.info;

import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeCountRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeListReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 项目文件树 Service 接口
 *
 * @author wang
 */
public interface AchievementMediaTreeService {

    /**
     * 创建项目文件树
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTree(@Valid AchievementMediaTreeSaveReqVO createReqVO);

    /**
     * 更新项目文件树
     *
     * @param updateReqVO 更新信息
     */
    void updateTree(@Valid AchievementMediaTreeSaveReqVO updateReqVO);

    /**
     * 删除项目文件树
     *
     * @param id 编号
     * @param templateNode 是否模板节点
     */
    void deleteTree(Long id, Boolean templateNode);

    /**
     * 获得项目文件树
     *
     * @param id 编号
     * @return 项目文件树
     */
    AchievementMediaTreeDO getTree(Long id);

    /**
     * 获得项目文件树列表
     *
     * @param listReqVO 查询条件
     * @return 项目文件树列表
     */
    List<AchievementMediaTreeDO> getTreeList(AchievementMediaTreeListReqVO listReqVO);

    /**
     * 获得带文件数的项目文件树列表
     *
     * @param listReqVO 查询条件
     * @return 项目文件树列表
     */
    List<AchievementMediaTreeCountRespVO> getTreeCountList(AchievementMediaTreeListReqVO listReqVO);

    /**
     * 初始化成果技术文件目录
     *
     * @param projectId
     * @param projectCategory
     */
    void initProjectTree(Long projectId, String projectCategory);
}
