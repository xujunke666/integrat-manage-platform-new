package cn.iocoder.yudao.module.achievement.dal.mysql.review;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFilePageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementRevisedFileDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 成果修订文件 Mapper
 *
 * @author Wang
 */
@Mapper
public interface AchievementRevisedFileMapper extends BaseMapperX<AchievementRevisedFileDO> {

    default List<AchievementRevisedFileRespVO> selectListByAchievementId(Long achievementId, List<Long> reviseIds) {
        return selectJoinList(AchievementRevisedFileRespVO.class,
                new MPJLambdaWrapperX<AchievementRevisedFileDO>()
                        .selectAll(AchievementRevisedFileDO.class)
                        .select(FileDO::getUrl)
                        .leftJoin(FileDO.class, FileDO::getId, AchievementRevisedFileDO::getReviseFileId)
                        .eq(AchievementRevisedFileDO::getAchievementId, achievementId)
                        .in(AchievementRevisedFileDO::getReviseId, reviseIds)
                        .orderByAsc(AchievementRevisedFileDO::getFileId));
    }

    default List<AchievementRevisedFileRespVO> selectListByReviseId(Long reviseId) {
        return selectJoinList(AchievementRevisedFileRespVO.class,
                new MPJLambdaWrapperX<AchievementRevisedFileDO>()
                        .selectAll(AchievementRevisedFileDO.class)
                        .select(FileDO::getUrl)
                        .leftJoin(FileDO.class, FileDO::getId, AchievementRevisedFileDO::getReviseFileId)
                        .eq(AchievementRevisedFileDO::getReviseId, reviseId)
                        .orderByAsc(AchievementRevisedFileDO::getFileId));
    }
}
