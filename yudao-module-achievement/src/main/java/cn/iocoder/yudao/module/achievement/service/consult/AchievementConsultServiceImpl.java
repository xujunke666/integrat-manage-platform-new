package cn.iocoder.yudao.module.achievement.service.consult;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.AchievementConsultSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.consult.vo.ConsultFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.module.achievement.convert.consult.AchievementConsultConvert;
import cn.iocoder.yudao.module.achievement.convert.review.AchievementFileConvert;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementFileMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementReviewMapper;
import cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum;
import cn.iocoder.yudao.module.achievement.service.review.AchievementFileService;
import cn.iocoder.yudao.module.achievement.util.BaseDOUtils;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_CONSULT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_CANT_RESTART;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_CONSULT_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_DELETE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_EDIT_OR_SUBMIT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CONSULT_NO_FILE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROCESS_RELATED_BUSINESS_NOT_EXISTED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_PASSED;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.FAIL;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.REQUEST_EXTRA;
import static cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum.isConsult;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getFormDataList;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getStatusName;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.inStatus;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.isProcessRunning;

/**
 * 技术咨询 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
@Slf4j
public class AchievementConsultServiceImpl implements AchievementConsultService {
    private static final String MODULE_NAME = "技术咨询";

    @Resource
    private AchievementReviewMapper achievementConsultMapper;

    @Resource
    private AchievementFileMapper achievementFileMapper;

    @Resource
    private AchievementFileService achievementFileService;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private BpmProcessInstanceApi processInstanceApi;

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "创建技术咨询",
        bizNo = "{{#achievementConsult != null ? #achievementConsult.id : 0}}",
        success = "技术咨询创建成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public Long createAchievementConsult(AchievementConsultSaveReqVO reqVO) {
        // 插入
        AchievementReviewDO achievementConsult = saveAchievementConsult(reqVO);
        LogRecordContext.putVariable("achievementConsult", achievementConsult);
        // 返回
        return achievementConsult.getId();
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "修改技术咨询",
        bizNo = "{{#reqVO.id != null ? #reqVO.id : 0}}",
        success = "技术咨询修改成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void updateAchievementConsult(AchievementConsultSaveReqVO reqVO) {
        saveAchievementConsult(reqVO);
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "删除技术咨询",
        bizNo = "{{#id}}",
        success = "删除技术咨询成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void deleteAchievementConsult(Long id) {
        // 校验存在
        AchievementReviewDO dbObj = validateAchievementConsultExists(id);
        // 校验状态
        if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
            BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
            throw exception(CANT_DELETE, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
        }
        LogRecordContext.putVariable("reqVO", dbObj);

        deleteFiles(id);

        // 删除
        achievementConsultMapper.deleteById(id);
    }

    private AchievementReviewDO validateAchievementConsultExists(Long id) {
        AchievementReviewDO achievementConsult = achievementConsultMapper.selectById(id);
        if (achievementConsult == null || !isConsult(achievementConsult.getReviewType())) {
            throw exception(ACHIEVEMENT_CONSULT_NOT_EXISTS);
        }

        return achievementConsult;
    }

    @Override
    public AchievementConsultRespVO getAchievementConsultDetail(Long id) {
        AchievementReviewDO dbObj = achievementConsultMapper.getById(id);
        if (dbObj == null || !isConsult(dbObj.getReviewType())) {
            return null;
        }

        AchievementConsultRespVO respVO = AchievementConsultConvert.INSTANCE.convert(dbObj);
        respVO.setFiles(AchievementConsultConvert.INSTANCE.convertFileList(achievementFileService.getListByAchievementId(id)));
        if (isProcessRunning(dbObj.getProcessStatus())) {
            respVO.setFormDatas(getFormDataList(dbObj.getProcessInstanceId()));
        }

        return respVO;
    }

    @Override
    public AchievementConsultRespVO restartAchievementConsult(Long id) {
        AchievementReviewDO dbObj = achievementConsultMapper.getById(id);
        if (dbObj == null || !isConsult(dbObj.getReviewType())) {
            return null;
        }

        if (!inStatus(dbObj.getProcessStatus(), BpmTaskStatusEnum.REJECT, BpmTaskStatusEnum.CANCEL)) {
            throw exception(ACHIEVEMENT_CANT_RESTART, getStatusName(dbObj.getProcessStatus()));
        }

        AchievementConsultRespVO respVO = AchievementConsultConvert.INSTANCE.convert(dbObj);
        // 重新发起：将状态重置为未提交，只需保留已上传的文件列表，清空初始url和文件名
        respVO.setId(null);
        respVO.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
        respVO.setProcessInstanceId(null);
        respVO.setProcessStarter(null);
        respVO.setProcessStartTime(null);
        respVO.setProcessEndTime(null);
        respVO.setFormDatas(null);
        respVO.setFiles(AchievementConsultConvert.INSTANCE.convertFileList(achievementFileService.getListByAchievementId(id)));
        for (ConsultFileRespVO vo : respVO.getFiles()) {
            vo.setId(null);
        }

        return respVO;
    }

    @Override
    public PageResult<AchievementReviewDO> getAchievementConsultPage(AchievementConsultPageReqVO pageReqVO) {
        return achievementConsultMapper.selectConsultPage(pageReqVO);
    }

    private void insertFiles(Long achievementConsultId, AchievementConsultSaveReqVO reqVO) {
        if (CollectionUtil.isEmpty(reqVO.getFiles())) {
            return;
        }

        List<AchievementFileDO> achievementFiles = AchievementFileConvert.INSTANCE.covertList(reqVO.getFiles());
        achievementFiles.stream().forEach(file -> {
            file.setId(null);
            file.setAchievementId(achievementConsultId);
            file.setProjectId(reqVO.getProjectId());
            file.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
            BaseDOUtils.resetOperateName(file);
        });
        achievementFileMapper.insertBatch(achievementFiles);
    }

    private void deleteFiles(Long achievementConsultId) {
        achievementFileMapper.delete(AchievementFileDO::getAchievementId, achievementConsultId);
    }

    private AchievementReviewDO saveAchievementConsult(AchievementConsultSaveReqVO reqVO) {
        // 校验项目
        AchievementReviewRespVO projectInfo = ProjectUtils.getProjectInfo(reqVO.getProjectId(), true);
        if (projectInfo == null) {
            throw exception(PROJECT_NOT_EXIST);
        }
        if (!ProjectUtils.PROCESS_PASSED.equals(projectInfo.getProjectStatus())) {
            throw exception(PROJECT_NOT_PASSED);
        }

        if (reqVO.getId() == null) {
            // 插入
            AchievementReviewDO achievementConsult = AchievementConsultConvert.INSTANCE.convert(reqVO);
            achievementConsult.setReviewType(ReviewTypeEnum.CONSULT.getType());

            achievementConsult.setProcessDefinitionKey(PDK_CONSULT);
            achievementConsult.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
            achievementConsult.setUserId(SecurityFrameworkUtils.getLoginUserId());
            achievementConsult.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
            BaseDOUtils.resetOperateName(achievementConsult);
            achievementConsultMapper.insert(achievementConsult);

            insertFiles(achievementConsult.getId(), reqVO);

            return achievementConsult;
        } else {
            // 校验存在
            AchievementReviewDO dbObj = validateAchievementConsultExists(reqVO.getId());
            // 校验状态
            if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
                BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
                throw exception(CANT_EDIT_OR_SUBMIT, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
            }

            // 更新
            AchievementReviewDO updateObj = AchievementConsultConvert.INSTANCE.convert(reqVO);
            updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
            achievementConsultMapper.updateById(updateObj);

            deleteFiles(dbObj.getId());
            insertFiles(dbObj.getId(), reqVO);

            return updateObj;
        }
    }

    @Override
    @LogRecord(type = MODULE_NAME,
            subType = "保存并发起技术咨询流程",
            bizNo = "{{#reqVO.id}}",
            success = "技术咨询流程发起成功: {{#processInstanceId}}",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void submitAchievementConsult(AchievementConsultSaveReqVO reqVO) {
        if (CollectionUtil.isEmpty(reqVO.getFiles())) {
            throw exception(CONSULT_NO_FILE);
        }

        AchievementReviewDO review = saveAchievementConsult(reqVO);

        Map<String, Object> processInstanceVariables = new HashMap<>();
        processInstanceVariables.put("initiator", 1);
        if (reqVO.getTecnicalLeaderId() != null) {
            processInstanceVariables.put("projectCheckerId", reqVO.getTecnicalLeaderId());
        } else {
            processInstanceVariables.put("projectCheckerId", reqVO.getProjectLeaderId());
        }
        processInstanceVariables.put("productionCheckerId", reqVO.getProductionManagerId());
        String processInstanceId = processInstanceApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO()
                        .setVariables(processInstanceVariables)
                        .setProcessDefinitionKey(PDK_CONSULT)
                        .setBusinessKey(String.valueOf(review.getId())));

        achievementConsultMapper.updateProcessInstanceId(review.getId(), processInstanceId);

        LogRecordContext.putVariable("processInstanceId", processInstanceId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProcessStatusAndFormData(String processInstanceId, Integer processStatus, List<FormData> formDatas) {
        AchievementReviewDO review = achievementConsultMapper.getByProcessInstanceId(processInstanceId);
        if (review == null) {
            throw exception(PROCESS_RELATED_BUSINESS_NOT_EXISTED, MODULE_NAME);
        }

        achievementConsultMapper.updateProcessStatusAndFormData(review.getId(), processStatus, formDatas);

        LambdaUpdateWrapper<AchievementFileDO> fileUpdateWrapper = new LambdaUpdateWrapper<>();
        fileUpdateWrapper.eq(AchievementFileDO::getAchievementId, review.getId())
                .set(AchievementFileDO::getProcessStatus, processStatus);
        achievementFileMapper.update(null, fileUpdateWrapper);
    }
}
