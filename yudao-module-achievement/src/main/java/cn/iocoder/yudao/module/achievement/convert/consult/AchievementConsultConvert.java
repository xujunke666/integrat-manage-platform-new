package cn.iocoder.yudao.module.achievement.convert.consult;

import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.ConsultFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 技术咨询 Convert
 *
 * @author wang
 * @since 2026-04-22
 */
@Mapper
public interface AchievementConsultConvert {
    AchievementConsultConvert INSTANCE = Mappers.getMapper(AchievementConsultConvert.class);

    AchievementConsultRespVO convert(AchievementReviewDO entity);
    AchievementReviewDO convert(AchievementConsultSaveReqVO vo);
    List<ConsultFileRespVO> convertFileList(List<AchievementFileRespVO> voList);
}
