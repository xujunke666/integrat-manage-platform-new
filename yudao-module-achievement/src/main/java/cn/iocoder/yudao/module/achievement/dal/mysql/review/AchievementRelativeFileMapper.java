package cn.iocoder.yudao.module.achievement.dal.mysql.review;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementRelativeFileDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 成果交付和用印申请文件关联 Mapper
 *
 * @author wang
 */
@Mapper
public interface AchievementRelativeFileMapper extends BaseMapperX<AchievementRelativeFileDO> {

    /**
     * 删除指定申请的文件关联
     *
     * @param reviewType 申请类型
     * @param achievementId 申请id
     * @return 返回删除的记录数
     */
    default int deleteByAchievementId(Integer reviewType, Long achievementId) {
        return delete(new LambdaQueryWrapperX<AchievementRelativeFileDO>()
                .eq(AchievementRelativeFileDO::getAchievementId, achievementId)
                .eq(AchievementRelativeFileDO::getReviewType, reviewType));
    }

    /**
     * 批量插入指定申请关联的文件
     *
     * @param reviewType 申请类型
     * @param achievementId 申请id
     * @param relativeFileIds 关联文件id列表
     */
    default void insertBatch(Integer reviewType, Long achievementId, List<Long> relativeFileIds) {
        List<AchievementRelativeFileDO> relatives = new ArrayList<>();
        relativeFileIds.forEach(fileId -> {
            relatives.add(AchievementRelativeFileDO.builder()
                    .reviewType(reviewType).achievementId(achievementId).fileId(fileId)
                    .build());
        });
        insertBatch(relatives);
    }

    /**
     * 获取指定申请文件关联列表
     *
     * @param reviewType 申请类型
     * @param achievementId 申请id
     * @return 返回文件关联列表
     */
    default List<AchievementRelativeFileDO> selectListByAchievementId(Integer reviewType, Long achievementId) {
        return selectList(new LambdaQueryWrapperX<AchievementRelativeFileDO>()
                .eq(AchievementRelativeFileDO::getAchievementId, achievementId)
                .eq(AchievementRelativeFileDO::getReviewType, reviewType)
                .orderByAsc(AchievementRelativeFileDO::getId));
    }
}
