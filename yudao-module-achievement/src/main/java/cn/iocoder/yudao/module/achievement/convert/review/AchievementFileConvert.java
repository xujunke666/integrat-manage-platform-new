package cn.iocoder.yudao.module.achievement.convert.review;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 技术成果文件 Convert
 *
 * @author wang
 * @since 2026-04-30
 */
@Mapper
public interface AchievementFileConvert {
    AchievementFileConvert INSTANCE = Mappers.getMapper(AchievementFileConvert.class);

    AchievementFileRespVO convert(AchievementFileDO entity);
    AchievementFileDO convert(AchievementFileRespVO vo);
    List<AchievementFileRespVO> convertList(List<AchievementFileDO> entityList);
    List<AchievementFileDO> covertList(List<AchievementFileSaveReqVO> voList);
}
