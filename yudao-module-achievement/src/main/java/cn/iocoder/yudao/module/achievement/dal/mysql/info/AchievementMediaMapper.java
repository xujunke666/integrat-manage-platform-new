package cn.iocoder.yudao.module.achievement.dal.mysql.info;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.FileCountVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.ImageCountVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaDO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 技术成果影像 Mapper
 *
 * @author wang
 */
@Mapper
public interface AchievementMediaMapper extends BaseMapperX<AchievementMediaDO> {

    Page<AchievementMediaRespVO> selectMediaPage(Page<AchievementMediaRespVO> page, @Param("vo") AchievementMediaPageReqVO reqVO);

    default Long countByProjectId(Long projectId) {
        return selectCount(AchievementMediaDO::getProjectId, projectId);
    }

    default Long countByNodeId(Long nodeId) {
        return selectCount(AchievementMediaDO::getTreeId, nodeId);
    }

    /**
     * 按节点统计指定项目过程文件数
     *
     * @param projectId 项目id
     * @param treeType 目录分类
     * @return 返回文件数列表
     */
    List<FileCountVO> countProcessFile(@Param("projectId") Long projectId, @Param("treeType") Integer treeType);

    /**
     * 按节点统计指定项目影像资料数
     *
     * @param projectId 项目id
     * @param treeType 目录分类
     * @return 返回文件数列表
     */
    List<ImageCountVO> countImage(@Param("projectId") Long projectId, @Param("treeType") Integer treeType);
}
