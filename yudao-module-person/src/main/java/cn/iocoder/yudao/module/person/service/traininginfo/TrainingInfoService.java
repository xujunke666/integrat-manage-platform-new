package cn.iocoder.yudao.module.person.service.traininginfo;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.traininginfo.TrainingInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 培训信息汇总 Service 接口
 *
 * @author shiyi
 */
public interface TrainingInfoService {

    /**
     * 创建培训信息汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainingInfo(@Valid TrainingInfoSaveReqVO createReqVO);

    /**
     * 更新培训信息汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainingInfo(@Valid TrainingInfoSaveReqVO updateReqVO);

    /**
     * 删除培训信息汇总
     *
     * @param id 编号
     */
    void deleteTrainingInfo(Long id);

    /**
    * 批量删除培训信息汇总
    *
    * @param ids 编号
    */
    void deleteTrainingInfoListByIds(List<Long> ids);

    /**
     * 获得培训信息汇总(含学习附件列表)
     *
     * @param id 编号
     * @return 培训信息汇总
     */
    TrainingInfoRespVO getTrainingInfo(Long id);

    /**
     * 获得培训信息汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 培训信息汇总分页
     */
    PageResult<TrainingInfoDO> getTrainingInfoPage(TrainingInfoPageReqVO pageReqVO);

    /**
     * 根据 ID 列表查询培训信息汇总
     *
     * @param ids 编号列表
     * @return 培训信息汇总列表
     */
    List<TrainingInfoDO> getTrainingInfoListByIds(List<Long> ids);

}