package cn.iocoder.yudao.module.achievement.dal.mysql.review;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFilePageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.SealFileRespVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementRelativeFileDO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * 成果审查文件 Mapper
 *
 * @author wang
 */
@Mapper
public interface AchievementFileMapper extends BaseMapperX<AchievementFileDO> {

    Page<AchievementFileRespVO> selectFilePage(Page<AchievementFileRespVO> page, @Param("vo") AchievementFilePageReqVO reqVO);

    /**
     * 根据用印申请id查询关联文件列表
     * 按照添加顺序升序排列
     *
     * @param sealId 用印申请id
     * @return 返回关联文件列表
     */
    List<SealFileRespVO> selectSealFileList(@Param("sealId") Long sealId);

    /**
     * 获取指定id的成果文件
     *
     * @param ids 成果文件id列表
     * @return 返回对应的成果文件列表
     */
    default List<AchievementFileDO> getAchievementFileByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }

        return selectList(new LambdaQueryWrapperX<AchievementFileDO>().in(AchievementFileDO::getId, ids));
    }
}
