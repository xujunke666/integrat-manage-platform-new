package cn.iocoder.yudao.module.person.dal.mysql.traininginfo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.traininginfo.TrainingInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo.*;

/**
 * 培训信息汇总 Mapper
 *
 * @author shiyi
 */
@Mapper
public interface TrainingInfoMapper extends BaseMapperX<TrainingInfoDO> {

    default PageResult<TrainingInfoDO> selectPage(TrainingInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrainingInfoDO>()
                .likeIfPresent(TrainingInfoDO::getTrainingName, reqVO.getTrainingName())
                .eqIfPresent(TrainingInfoDO::getTrainingContent, reqVO.getTrainingContent())
                .eqIfPresent(TrainingInfoDO::getTrainingFormat, reqVO.getTrainingFormat())
                .betweenIfPresent(TrainingInfoDO::getStartTime, toLocalDateTimeArray(reqVO.getStartTime()))
                .betweenIfPresent(TrainingInfoDO::getEndTime, toLocalDateTimeArray(reqVO.getEndTime()))
                .eqIfPresent(TrainingInfoDO::getSponsorUnit, reqVO.getSponsorUnit())
                .eqIfPresent(TrainingInfoDO::getOrganizerUnit, reqVO.getOrganizerUnit())
                .eqIfPresent(TrainingInfoDO::getTrainingHours, reqVO.getTrainingHours())
                .eqIfPresent(TrainingInfoDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(TrainingInfoDO::getCreateTime, toLocalDateTimeArray(reqVO.getCreateTime()))
                .orderByDesc(TrainingInfoDO::getId));
    }

    default LocalDateTime[] toLocalDateTimeArray(String[] dateStrs) {
        if (dateStrs == null || dateStrs.length != 2) return null;
        if (dateStrs[0] == null || dateStrs[1] == null) return null;
        boolean hasTime = dateStrs[0].length() > 10;
        if (hasTime) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return new LocalDateTime[] {
                LocalDateTime.parse(dateStrs[0], dtf),
                LocalDateTime.parse(dateStrs[1], dtf)
            };
        }
        return new LocalDateTime[] {
            LocalDate.parse(dateStrs[0]).atStartOfDay(),
            LocalDate.parse(dateStrs[1]).atTime(LocalTime.MAX)
        };
    }

}