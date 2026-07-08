package cn.iocoder.yudao.module.achievement.convert.seal;

import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.SealFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用印申请 Convert
 *
 * @author wang
 * @since 2026-04-22
 */
@Mapper
public interface AchievementSealConvert {
    AchievementSealConvert INSTANCE = Mappers.getMapper(AchievementSealConvert.class);

    AchievementReviewDO convert(AchievementSealSaveReqVO vo);
    AchievementSealRespVO convert(AchievementReviewDO entity);
    List<SealFileRespVO> convert(List<AchievementFileDO> entityList);
}
