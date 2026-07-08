package cn.iocoder.yudao.module.achievement.dal.mysql.info;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeListReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.module.achievement.util.ProjectUtils.TEMPLATE_PROJECT_ID;

/**
 * 技术成果影像目录
 * 树 Mapper
 *
 * @author wang
 */
@Mapper
public interface AchievementMediaTreeMapper extends BaseMapperX<AchievementMediaTreeDO> {

    default List<AchievementMediaTreeDO> selectList(AchievementMediaTreeListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AchievementMediaTreeDO>()
                .eq(AchievementMediaTreeDO::getProjectId, reqVO.getProjectId())
                .eq(AchievementMediaTreeDO::getTreeType, reqVO.getTreeType())
                .eqIfPresent(AchievementMediaTreeDO::getParentId, reqVO.getParentId())
                .eqIfPresent(AchievementMediaTreeDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(AchievementMediaTreeDO::getSource, reqVO.getSource())
                .likeIfPresent(AchievementMediaTreeDO::getName, reqVO.getName())
                .orderByAsc(AchievementMediaTreeDO::getParentId, AchievementMediaTreeDO::getSort));
    }

    default List<AchievementMediaTreeDO> selectListByProjectIdAndTreeType(Long projectId, Integer treeType) {
        return selectList(new LambdaQueryWrapperX<AchievementMediaTreeDO>()
                .eq(AchievementMediaTreeDO::getProjectId, projectId)
                .eq(AchievementMediaTreeDO::getTreeType, treeType)
                .orderByAsc(AchievementMediaTreeDO::getParentId, AchievementMediaTreeDO::getSort));
    }

    default AchievementMediaTreeDO selectBySaveReq(AchievementMediaTreeSaveReqVO reqVO) {
        return selectOne(new LambdaQueryWrapperX<AchievementMediaTreeDO>()
                .eq(AchievementMediaTreeDO::getProjectId, reqVO.getProjectId())
                .eq(reqVO.getProjectId() == null || TEMPLATE_PROJECT_ID.equals(reqVO.getProjectId()),
                        AchievementMediaTreeDO::getProjectCategory, reqVO.getProjectCategory())
                .eq(AchievementMediaTreeDO::getTreeType, reqVO.getTreeType())
                .eq(AchievementMediaTreeDO::getParentId, reqVO.getParentId())
                .eq(AchievementMediaTreeDO::getName, reqVO.getName()));
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(AchievementMediaTreeDO::getParentId, parentId);
    }

    default AchievementMediaTreeDO selectByProjectAndId(Long projectId, Integer treeType, Long id) {
        return selectOne(AchievementMediaTreeDO::getId, id, AchievementMediaTreeDO::getTreeType, treeType, AchievementMediaTreeDO::getProjectId, projectId);
    }

    default Map<Long, AchievementMediaTreeDO> getNodeMapByProjectIdAndTreeType(Long projectId, Integer treeType) {
        List<AchievementMediaTreeDO> list = selectListByProjectIdAndTreeType(projectId, treeType);
        if (CollUtil.isEmpty(list)) {
            return Collections.EMPTY_MAP;
        }

        return CollectionUtils.convertMap(list, AchievementMediaTreeDO::getId);
    }

    default void deleteByProjectId(Long projectId) {
        delete(AchievementMediaTreeDO::getProjectId, projectId);
    }
}
