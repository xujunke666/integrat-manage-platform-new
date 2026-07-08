package cn.iocoder.yudao.module.person.service.traininginfo;


import cn.iocoder.yudao.module.infra.service.file.FileService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;


import java.util.*;
import cn.iocoder.yudao.module.person.controller.admin.traininginfo.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.traininginfo.TrainingInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.person.dal.mysql.traininginfo.TrainingInfoMapper;
import com.alibaba.fastjson.JSON;
import org.apache.commons.lang3.StringUtils;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.*;

/**
 * 培训信息汇总 Service 实现类
 *
 * @author shiyi
 */
@Service
@Validated
public class TrainingInfoServiceImpl implements TrainingInfoService {

    @Resource
    private TrainingInfoMapper trainingInfoMapper;

    @Resource
    private FileService fileService;

    @Override
    public Long createTrainingInfo(TrainingInfoSaveReqVO createReqVO) {
        // 插入
        TrainingInfoDO trainingInfo = BeanUtils.toBean(createReqVO, TrainingInfoDO.class);
        trainingInfoMapper.insert(trainingInfo);

        // 返回
        return trainingInfo.getId();
    }

    @Override
    public void updateTrainingInfo(TrainingInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateTrainingInfoExists(updateReqVO.getId());
        // 更新
        TrainingInfoDO updateObj = BeanUtils.toBean(updateReqVO, TrainingInfoDO.class);
        trainingInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrainingInfo(Long id) {
        // 校验存在
        validateTrainingInfoExists(id);
        // 删除
        trainingInfoMapper.deleteById(id);
    }

    @Override
        public void deleteTrainingInfoListByIds(List<Long> ids) {
        // 删除
        trainingInfoMapper.deleteByIds(ids);
        }


    private void validateTrainingInfoExists(Long id) {
        if (trainingInfoMapper.selectById(id) == null) {
            throw exception(TRAINING_INFO_NOT_EXISTS);
        }
    }

    @Override
    public TrainingInfoRespVO getTrainingInfo(Long id) {
        return getTrainingInfoRespVO(id);
    }

    public TrainingInfoRespVO getTrainingInfoRespVO(Long id) {
        TrainingInfoDO trainingInfo = trainingInfoMapper.selectById(id);
        if (trainingInfo == null) {
            return null;
        }
        TrainingInfoRespVO bean = BeanUtils.toBean(trainingInfo, TrainingInfoRespVO.class);
        if (StringUtils.isNotEmpty(trainingInfo.getStudyAttachment())) {
            bean.setStudyAttachmentList(fileService.getFiles(JSON.parseArray(trainingInfo.getStudyAttachment())));
        }
        return bean;
    }

    @Override
    public PageResult<TrainingInfoDO> getTrainingInfoPage(TrainingInfoPageReqVO pageReqVO) {
        return trainingInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TrainingInfoDO> getTrainingInfoListByIds(List<Long> ids) {
        return trainingInfoMapper.selectBatchIds(ids);
    }

}
