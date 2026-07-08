package cn.iocoder.yudao.module.achievement.service.review;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileReviseVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileBatchSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviseTaskDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementRevisedFileDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementFileMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementReviewMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementReviseTaskMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementRevisedFileMapper;
import cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum;
import cn.iocoder.yudao.module.achievement.util.BaseDOUtils;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskCompletedEvent;
import cn.iocoder.yudao.module.bpm.api.event.BpmTaskReturnEvent;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import com.baomidou.lock.annotation.Lock4j;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import lombok.extern.slf4j.Slf4j;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.service.delegate.DelegateTask;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_REVIEW;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.REVISE_INVALID;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.REVISE_SUBMITTED;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.REVISE_WAIT_INVALID;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.REVISE_WAIT_SUBMIT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_CANT_RESTART;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_NO_FILE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_REVIEW_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_DELETE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_EDIT_OR_SUBMIT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_REVISE_FILE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROCESS_RELATED_BUSINESS_NOT_EXISTED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROCESS_RETURN_TASK_ILLEGAL;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_PASSED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.REVISED_FILE_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.FAIL;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.REQUEST_EXTRA;
import static cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum.isReview;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getFormDataList;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getHistoricTaskSimpleListByProcessInstanceId;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getStatusName;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getTask;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.inStatus;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.isProcessRunning;

/**
 * 成果审查 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
@Slf4j
public class AchievementReviewServiceImpl implements AchievementReviewService {
    private static final String MODULE_NAME = "技术成果审查";

    @Resource
    private AchievementReviewMapper achievementReviewMapper;

    @Resource
    private AchievementFileMapper achievementFileMapper;

    @Resource
    private AchievementReviseTaskMapper achievementReviseTaskMapper;

    @Resource
    private AchievementRevisedFileMapper achievementRevisedFileMapper;

    @Resource
    private AchievementFileService achievementFileService;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private BpmProcessInstanceApi processInstanceApi;

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "创建成果审查",
        bizNo = "{{#achievementReview != null ? #achievementReview.id : 0}}",
        success = "成果审查创建成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public Long createAchievementReview(AchievementReviewSaveReqVO reqVO) {
        // 插入
        AchievementReviewDO achievementReview = saveAchievementReview(reqVO);
        LogRecordContext.putVariable("achievementReview", achievementReview);
        // 返回
        return achievementReview.getId();
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "修改成果审查",
        bizNo = "{{#reqVO.id != null ? #reqVO.id : 0}}",
        success = "成果审查修改成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void updateAchievementReview(AchievementReviewSaveReqVO reqVO) {
        saveAchievementReview(reqVO);
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "删除成果审查",
        bizNo = "{{#id}}",
        success = "删除成果审查成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void deleteAchievementReview(Long id) {
        // 校验存在
        AchievementReviewDO dbObj = validateAchievementReviewExists(id);
        // 校验状态
        if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
            BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
            throw exception(CANT_DELETE, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
        }
        LogRecordContext.putVariable("reqVO", dbObj);

        deleteFiles(id);

        // 删除
        achievementReviewMapper.deleteById(id);
    }

    private AchievementReviewDO validateAchievementReviewExists(Long id) {
        AchievementReviewDO achievementReview = achievementReviewMapper.selectById(id);
        if (achievementReview == null || !isReview(achievementReview.getReviewType())) {
            throw exception(ACHIEVEMENT_REVIEW_NOT_EXISTS);
        }

        return achievementReview;
    }

    @Override
    public AchievementReviewDO getAchievementReview(Long id) {
        return achievementReviewMapper.selectById(id);
    }

    @Override
    public AchievementReviewRespVO getAchievementReviewDetail(Long id) {
        AchievementReviewDO dbObj = achievementReviewMapper.getById(id);
        if (dbObj == null || !isReview(dbObj.getReviewType())) {
            return null;
        }

        AchievementReviewRespVO respVO = BeanUtils.toBean(dbObj, AchievementReviewRespVO.class);
        respVO.setFiles(achievementFileService.getListByAchievementId(id));
        if (isProcessRunning(dbObj.getProcessStatus())) {
            respVO.setFormDatas(getFormDataList(dbObj.getProcessInstanceId()));
        }

        // 退回状态，获取当前上传的修改稿文件列表，如果尚未上传，则获取上次相同节点提交的修改稿
        if (BpmTaskStatusEnum.RETURN.getStatus().equals(dbObj.getProcessStatus())) {
            AchievementReviseTaskDO current = getReviseTask(id, null, REVISE_WAIT_SUBMIT);
            if (current == null) {
                throw exception(ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST);
            }
            AchievementFileReviseVO reviseVO = BeanUtils.toBean(current, AchievementFileReviseVO.class);
            reviseVO.setUpdater("");
            reviseVO.setUpdateTime(null);
            respVO.setCurrentRevise(reviseVO);
            List<AchievementRevisedFileRespVO> reviseFiles = achievementRevisedFileMapper.selectListByReviseId(current.getId());
            if (CollectionUtil.isNotEmpty(reviseFiles)) {
                reviseVO.setReviseFiles(BeanUtils.toBean(reviseFiles, AchievementRevisedFileRespVO.class));
            } else {
                AchievementReviseTaskDO preRevise = getReviseTask(id, current.getReturnNodeName(), REVISE_WAIT_INVALID);
                if (preRevise != null) {
                    AchievementFileReviseVO preReviseVO = BeanUtils.toBean(preRevise, AchievementFileReviseVO.class);
                    preReviseVO.setReviseFiles(achievementRevisedFileMapper.selectListByReviseId(preRevise.getId()));
                    respVO.setPreRevise(preReviseVO);
                }
            }
        }

        // 获取已提交的文件修改稿列表
        List<AchievementReviseTaskDO> reviseList = getReviseList(id);
        if (CollectionUtil.isNotEmpty(reviseList)) {
            List<AchievementFileReviseVO> reviseRespVOList = BeanUtils.toBean(reviseList, AchievementFileReviseVO.class);
            List<Long> revisedIds = CollectionUtils.convertList(reviseRespVOList, AchievementFileReviseVO::getId);
            List<AchievementRevisedFileRespVO> reviseFileList = achievementRevisedFileMapper.selectListByAchievementId(id, revisedIds);
            Map<Long, List<AchievementRevisedFileRespVO>> mapReviseFile = CollectionUtils.convertMultiMap(reviseFileList, AchievementRevisedFileRespVO::getReviseId);
            reviseRespVOList.forEach(x -> x.setReviseFiles(mapReviseFile.get(x.getId())));
            respVO.setReviseList(reviseRespVOList);
        }

        return respVO;
    }

    @Override
    public AchievementReviewRespVO restartAchievementReview(Long id) {
        AchievementReviewDO dbObj = achievementReviewMapper.getById(id);
        if (dbObj == null || !isReview(dbObj.getReviewType())) {
            return null;
        }

        if (!inStatus(dbObj.getProcessStatus(), BpmTaskStatusEnum.REJECT, BpmTaskStatusEnum.CANCEL)) {
            throw exception(ACHIEVEMENT_CANT_RESTART, getStatusName(dbObj.getProcessStatus()));
        }

        AchievementReviewRespVO respVO = BeanUtils.toBean(dbObj, AchievementReviewRespVO.class);
        // 重新发起：将状态重置为未提交，只需保留已上传的文件列表，清空初始url和文件名
        respVO.setId(null);
        respVO.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
        respVO.setProcessInstanceId(null);
        respVO.setProcessStarter(null);
        respVO.setProcessStartTime(null);
        respVO.setProcessEndTime(null);
        respVO.setFormDatas(null);
        respVO.setFiles(achievementFileService.getListByAchievementId(id));
        for (AchievementFileRespVO vo : respVO.getFiles()) {
            vo.setId(null);
            vo.setAchievementId(null);
            vo.setCreator(null);
            vo.setCreateTime(null);
            vo.setInitFileId(0L);
            vo.setInitUrl(null);
            vo.setInitFilename(null);
        }

        return respVO;
    }

    @Override
    public PageResult<AchievementReviewDO> getAchievementReviewPage(AchievementReviewPageReqVO pageReqVO) {
        return achievementReviewMapper.selectPage(pageReqVO);
    }

    private void insertFiles(Long achievementReviewId, AchievementReviewSaveReqVO reqVO) {
        if (CollectionUtil.isEmpty(reqVO.getFiles())) {
            return;
        }

        List<AchievementFileDO> achievementFiles = BeanUtils.toBean(reqVO.getFiles(), AchievementFileDO.class);
        achievementFiles.stream().forEach(file -> {
            file.setId(null);
            file.setAchievementId(achievementReviewId);
            file.setProjectId(reqVO.getProjectId());
            file.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
            BaseDOUtils.resetOperateName(file);
        });
        achievementFileMapper.insertBatch(achievementFiles);
    }

    private void deleteFiles(Long achievementReviewId) {
        achievementFileMapper.delete(AchievementFileDO::getAchievementId, achievementReviewId);
    }

    private AchievementReviewDO saveAchievementReview(AchievementReviewSaveReqVO reqVO) {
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
            AchievementReviewDO achievementReview = BeanUtils.toBean(reqVO, AchievementReviewDO.class);
            achievementReview.setReviewType(ReviewTypeEnum.REVIEW.getType());

            achievementReview.setProcessDefinitionKey(PDK_REVIEW);
            achievementReview.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
            achievementReview.setUserId(SecurityFrameworkUtils.getLoginUserId());
            achievementReview.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
            BaseDOUtils.resetOperateName(achievementReview);
            achievementReviewMapper.insert(achievementReview);

            insertFiles(achievementReview.getId(), reqVO);

            return achievementReview;
        } else {
            // 校验存在
            AchievementReviewDO dbObj = validateAchievementReviewExists(reqVO.getId());
            // 校验状态
            if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
                BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
                throw exception(CANT_EDIT_OR_SUBMIT, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
            }

            // 更新
            AchievementReviewDO updateObj = BeanUtils.toBean(reqVO, AchievementReviewDO.class);
            updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
            achievementReviewMapper.updateById(updateObj);

            deleteFiles(dbObj.getId());
            insertFiles(dbObj.getId(), reqVO);

            return updateObj;
        }
    }

    @Override
    @LogRecord(type = MODULE_NAME,
            subType = "保存并发起成果审查流程",
            bizNo = "{{#reqVO.id}}",
            success = "成果审查流程发起成功: {{#processInstanceId}}",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void submitAchievementReview(AchievementReviewSaveReqVO reqVO) {
        if (CollectionUtil.isEmpty(reqVO.getFiles())) {
            throw exception(ACHIEVEMENT_NO_FILE);
        }

        AchievementReviewDO review = saveAchievementReview(reqVO);

        Map<String, Object> processInstanceVariables = new HashMap<>();
        processInstanceVariables.put("initiator", 1);
        if (reqVO.getTecnicalLeaderId() != null) {
            processInstanceVariables.put("projectCheckerId", reqVO.getTecnicalLeaderId());
        } else {
            processInstanceVariables.put("projectCheckerId", reqVO.getProjectLeaderId());
        }
        processInstanceVariables.put("productionCheckerId", reqVO.getProductionManagerId());
        processInstanceVariables.put("achievementCategory", reqVO.getAchievementCategory());
        processInstanceVariables.put("achievementLevel", reqVO.getAchievementLevel());
        String processInstanceId = processInstanceApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO()
                        .setVariables(processInstanceVariables)
                        .setProcessDefinitionKey(PDK_REVIEW)
                        .setBusinessKey(String.valueOf(review.getId())));

        achievementReviewMapper.updateProcessInstanceId(review.getId(), processInstanceId);

        LogRecordContext.putVariable("processInstanceId", processInstanceId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProcessStatusAndFormData(String processInstanceId, Integer processStatus, List<FormData> formDatas) {
        AchievementReviewDO review = achievementReviewMapper.getByProcessInstanceId(processInstanceId);
        if (review == null) {
            throw exception(PROCESS_RELATED_BUSINESS_NOT_EXISTED, MODULE_NAME);
        }

        achievementReviewMapper.updateProcessStatusAndFormData(review.getId(), processStatus, formDatas);

        LambdaUpdateWrapper<AchievementFileDO> fileUpdateWrapper = new LambdaUpdateWrapper<>();
        fileUpdateWrapper.eq(AchievementFileDO::getAchievementId, review.getId())
                .set(AchievementFileDO::getProcessStatus, processStatus);
        achievementFileMapper.update(null, fileUpdateWrapper);
    }

    @Override
    @LogRecord(type = MODULE_NAME,
            subType = "保存成果文件修改稿",
            bizNo = "{{#reqVO.achievementId}}",
            success = "保存成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void saveReviseFile(AchievementRevisedFileBatchSaveReqVO reqVO) {
        // 校验存在
        AchievementReviewDO dbObj = validateAchievementReviewExists(reqVO.getAchievementId());
        // 校验状态
        if (!BpmTaskStatusEnum.RETURN.getStatus().equals(dbObj.getProcessStatus())) {
            BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
            throw exception(CANT_REVISE_FILE, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
        }
        List<AchievementRevisedFileDO> revisedFiles = BeanUtils.toBean(reqVO.getRevisedFiles(), AchievementRevisedFileDO.class);

        AchievementReviseTaskDO reviseTask = getReviseTask(dbObj.getId(), null, REVISE_WAIT_SUBMIT);
        if (reviseTask == null) {
            throw exception(ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST);
        }

        achievementRevisedFileMapper.delete(AchievementRevisedFileDO::getReviseId, reviseTask.getId());
        if (CollectionUtil.isNotEmpty(revisedFiles)) {
            List<AchievementFileDO> files = achievementFileMapper.selectList(AchievementFileDO::getAchievementId, dbObj.getId());
            Map<Long, AchievementFileDO> mapFiles = CollectionUtils.convertMap(files, AchievementFileDO::getId);
            for (AchievementRevisedFileDO reviseFile : revisedFiles) {
                AchievementFileDO file = mapFiles.get(reviseFile.getFileId());
                if (file == null) {
                    throw exception(REVISED_FILE_NOT_EXISTS, reviseFile.getFilename());
                }

                reviseFile.setReturnNodeName(reviseTask.getReturnNodeName());
                reviseFile.setReviseId(reviseTask.getId());
                reviseFile.setAchievementId(dbObj.getId());
                reviseFile.setProjectId(dbObj.getProjectId());
                BaseDOUtils.resetOperateName(reviseFile);
            }
            achievementRevisedFileMapper.insertBatch(revisedFiles);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"#processInstanceId"})
    public void createReviseTask(DelegateTask delegateTask) {
        AchievementReviewDO review = achievementReviewMapper.getByProcessInstanceId(delegateTask.getProcessInstanceId());
        if (review == null) {
            log.error("流程异常：流程实例()对应的成果审查不存在", delegateTask.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST, delegateTask.getProcessInstanceId());
        }

        List<HistoricTaskInstance> tasks = getHistoricTaskSimpleListByProcessInstanceId(delegateTask.getProcessInstanceId());
        if (CollectionUtil.isEmpty(tasks)) {
            log.error("流程异常：退回状态下，历史任务应该不为空(流程实例id={})", delegateTask.getProcessInstanceId());
            throw exception(PROCESS_RETURN_TASK_ILLEGAL);
        }

        HistoricTaskInstance prevTask = getLatestTask(tasks);
        if (prevTask == null) {
            throw exception(RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND, delegateTask.getId());
        }

        AchievementReviseTaskDO reviseTaskDO = new AchievementReviseTaskDO();
        reviseTaskDO.setAchievementId(review.getId());
        reviseTaskDO.setTaskInstanceId(delegateTask.getId());
        reviseTaskDO.setReturnNodeName(prevTask.getName());
        AchievementReviseTaskDO preRevise = getReviseTask(review.getId(), prevTask.getName(), REVISE_SUBMITTED);
        if (preRevise != null) {
            reviseTaskDO.setReturnNodeSort(preRevise.getReturnNodeSort());
            updateReviseTaskStatus(preRevise.getId(), REVISE_WAIT_INVALID, false);
        } else {
            reviseTaskDO.setReturnNodeSort(getNodeSort(tasks, prevTask.getName()));
        }
        BaseDOUtils.resetOperateName(reviseTaskDO);
        reviseTaskDO.setStatus(REVISE_WAIT_SUBMIT);
        achievementReviseTaskMapper.insert(reviseTaskDO);

        achievementReviewMapper.updateProcessStatus(review.getId(), BpmTaskStatusEnum.RETURN.getStatus());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"#processInstanceId"})
    public void submitReviseTask(DelegateTask delegateTask) {
        AchievementReviewDO review = achievementReviewMapper.getByProcessInstanceId(delegateTask.getProcessInstanceId());
        if (review == null) {
            log.error("流程异常：流程实例()对应的成果审查不存在", delegateTask.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST, delegateTask.getProcessInstanceId());
        }

        AchievementReviseTaskDO reviseTaskDO = getReviseTask(review.getId(), null, REVISE_WAIT_SUBMIT);
        if (reviseTaskDO == null) {
            log.error("流程异常：成果审查(id={}, processInstanceId={})退回后没有生成修订记录。", review.getId(), delegateTask.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST);
        }
        AchievementReviseTaskDO preReviseTaskDO = getReviseTask(review.getId(), reviseTaskDO.getReturnNodeName(), REVISE_WAIT_INVALID);

        List<AchievementRevisedFileDO> revisedFileDOList = selectRevisedFileByReviseId(reviseTaskDO.getId());
        if (CollectionUtil.isEmpty(revisedFileDOList)) {
            achievementReviseTaskMapper.deleteById(reviseTaskDO.getId());
            if (preReviseTaskDO != null) {
                updateReviseTaskStatus(preReviseTaskDO.getId(), REVISE_SUBMITTED, false);
            }
        } else {
            updateAchievementFile(review.getId(), revisedFileDOList);

            updateReviseTaskStatus(reviseTaskDO.getId(), REVISE_SUBMITTED, true);
            if (preReviseTaskDO != null) {
                updateReviseTaskStatus(preReviseTaskDO.getId(), REVISE_INVALID, false);
            }
        }

        achievementReviewMapper.updateProcessStatus(review.getId(), BpmTaskStatusEnum.RUNNING.getStatus());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Lock4j(keys = {"#processInstanceId"})
    public void createReviseTask(BpmTaskReturnEvent event) {
        AchievementReviewDO review = achievementReviewMapper.getByProcessInstanceId(event.getProcessInstanceId());
        if (review == null) {
            log.error("流程异常：流程实例()对应的成果审查不存在", event.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST, event.getProcessInstanceId());
        }

        List<HistoricTaskInstance> tasks = getHistoricTaskSimpleListByProcessInstanceId(event.getProcessInstanceId());
        if (CollectionUtil.isEmpty(tasks)) {
            log.error("流程异常：退回状态下，历史任务应该不为空(流程实例id={})", event.getProcessInstanceId());
            throw exception(PROCESS_RETURN_TASK_ILLEGAL);
        }

        // 回退任务已结束
        String returnTaskName = null;
        for (HistoricTaskInstance t : tasks) {
            if (t.getId().equals(event.getTaskId())) {
                returnTaskName = t.getName();
                break;
            }
        }
        if (returnTaskName == null){
            Task returnTask = getTask(event.getTaskId());
            if (returnTask != null) {
                returnTaskName = returnTask.getName();
            }
        }
        if (returnTaskName == null) {
            throw exception(RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND, event.getTaskId());
        }

        AchievementReviseTaskDO reviseTaskDO = new AchievementReviseTaskDO();
        reviseTaskDO.setAchievementId(review.getId());
        reviseTaskDO.setReturnNodeName(returnTaskName);
        AchievementReviseTaskDO preRevise = getReviseTask(review.getId(), returnTaskName, REVISE_SUBMITTED);
        if (preRevise != null) {
            reviseTaskDO.setReturnNodeSort(preRevise.getReturnNodeSort());
            updateReviseTaskStatus(preRevise.getId(), REVISE_WAIT_INVALID, false);
        } else {
            reviseTaskDO.setReturnNodeSort(getNodeSort(tasks, returnTaskName));
        }
        BaseDOUtils.resetOperateName(reviseTaskDO);
        reviseTaskDO.setStatus(REVISE_WAIT_SUBMIT);
        achievementReviseTaskMapper.insert(reviseTaskDO);

        achievementReviewMapper.updateProcessStatus(review.getId(), BpmTaskStatusEnum.RETURN.getStatus());
    }

    @Override
    public void submitReviseTask(BpmTaskCompletedEvent event) {
        AchievementReviewDO review = achievementReviewMapper.getByProcessInstanceId(event.getProcessInstanceId());
        if (review == null) {
            log.error("流程异常：流程实例()对应的成果审查不存在", event.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST, event.getProcessInstanceId());
        }

        AchievementReviseTaskDO reviseTaskDO = getReviseTask(review.getId(), null, REVISE_WAIT_SUBMIT);
        if (reviseTaskDO == null) {
            log.error("流程异常：成果审查(id={}, processInstanceId={})退回后没有生成修订记录。", review.getId(), event.getProcessInstanceId());
            throw exception(ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST);
        }
        AchievementReviseTaskDO preReviseTaskDO = getReviseTask(review.getId(), reviseTaskDO.getReturnNodeName(), REVISE_WAIT_INVALID);

        List<AchievementRevisedFileDO> revisedFileDOList = selectRevisedFileByReviseId(reviseTaskDO.getId());
        if (CollectionUtil.isEmpty(revisedFileDOList)) {
            achievementReviseTaskMapper.deleteById(reviseTaskDO.getId());
            if (preReviseTaskDO != null) {
                updateReviseTaskStatus(preReviseTaskDO.getId(), REVISE_SUBMITTED, false);
            }
        } else {
            updateAchievementFile(review.getId(), revisedFileDOList);

            updateReviseTaskInstanceIdAndStatus(reviseTaskDO.getId(), event.getTaskId(), REVISE_SUBMITTED);
            if (preReviseTaskDO != null) {
                updateReviseTaskStatus(preReviseTaskDO.getId(), REVISE_INVALID, false);
            }
        }

        achievementReviewMapper.updateProcessStatus(review.getId(), BpmTaskStatusEnum.RUNNING.getStatus());
    }

    private HistoricTaskInstance getLatestTask(List<HistoricTaskInstance> tasks) {
        for (int i = tasks.size() - 1; i >= 0; i++) {
            HistoricTaskInstance task = tasks.get(i);
            if (task.getEndTime() == null) {
                continue;
            }

            return task;
        }

        return null;
    }

    private AchievementReviseTaskDO getReviseTask(Long achievementId, String returnTaskName, Integer status) {
        List<AchievementReviseTaskDO> list = achievementReviseTaskMapper.selectList(new LambdaQueryWrapperX<AchievementReviseTaskDO>()
                        .eq(AchievementReviseTaskDO::getAchievementId, achievementId)
                        .eqIfPresent(AchievementReviseTaskDO::getReturnNodeName, returnTaskName)
                        .eq(AchievementReviseTaskDO::getStatus, status)
                        .orderByDesc(AchievementReviseTaskDO::getId));
        if (CollectionUtil.isEmpty(list)) {
            return null;
        }

        return list.get(0);
    }

    private int updateReviseTaskStatus(Long reviseTaskId, Integer status, boolean updateTime) {
        return achievementReviseTaskMapper.update(null, new LambdaUpdateWrapper<AchievementReviseTaskDO>()
                .set(AchievementReviseTaskDO::getStatus, status)
                .set(updateTime, AchievementReviseTaskDO::getUpdater, SecurityFrameworkUtils.getLoginUserNickname())
                .set(updateTime, AchievementReviseTaskDO::getUpdateTime, LocalDateTime.now())
                .eq(AchievementReviseTaskDO::getId, reviseTaskId));
    }

    private int updateReviseTaskInstanceIdAndStatus(Long reviseTaskId, String taskInstanceId, Integer status) {
        return achievementReviseTaskMapper.update(null, new LambdaUpdateWrapper<AchievementReviseTaskDO>()
                .set(AchievementReviseTaskDO::getStatus, status)
                .set(AchievementReviseTaskDO::getTaskInstanceId, taskInstanceId)
                .set(AchievementReviseTaskDO::getUpdater, SecurityFrameworkUtils.getLoginUserNickname())
                .set(AchievementReviseTaskDO::getUpdateTime, LocalDateTime.now())
                .eq(AchievementReviseTaskDO::getId, reviseTaskId));
    }

    private Integer getNodeSort(List<HistoricTaskInstance> tasks, String taskName) {
        int sort = 0;
        for (HistoricTaskInstance task : tasks) {
            if (taskName.equals(task.getName())) {
                break;
            }
            sort++;
        }

        return sort;
    }

    private List<AchievementRevisedFileDO> selectRevisedFileByReviseId(Long reviseId) {
        return achievementRevisedFileMapper.selectList(AchievementRevisedFileDO::getReviseId, reviseId);
    }

    /**
     * 根据提交的修改稿更新成果文件
     *
     * @param achievementId 成果审查id
     * @param revisedFileDOList 修改稿列表
     */
    private void updateAchievementFile(Long achievementId, List<AchievementRevisedFileDO> revisedFileDOList) {
        List<AchievementFileDO> files = achievementFileMapper.selectList(AchievementFileDO::getAchievementId, achievementId);
        if (CollectionUtil.isEmpty(files)) {
            throw exception(ACHIEVEMENT_NO_FILE);
        }
        Map<Long, AchievementFileDO> mapFile = CollectionUtils.convertMap(files, AchievementFileDO::getId);
        List<AchievementFileDO> reviseFiles = new ArrayList<>();
        for (AchievementRevisedFileDO revisedFileDO : revisedFileDOList) {
            AchievementFileDO reviseFile = mapFile.get(revisedFileDO.getFileId());
            if (reviseFile == null) {
                throw exception(REVISED_FILE_NOT_EXISTS, revisedFileDO.getFilename());
            }

            if (reviseFile.getInitFileId() == null || reviseFile.getInitFileId().equals(0L)) {
                reviseFile.setInitFilename(reviseFile.getFilename());
                reviseFile.setInitFileId(reviseFile.getFileId());
            }

            reviseFile.setFileId(revisedFileDO.getReviseFileId());
            reviseFile.setFilename(revisedFileDO.getFilename());
            reviseFile.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
            reviseFile.setUpdateTime(LocalDateTime.now());
            reviseFiles.add(reviseFile);
        }

        achievementFileMapper.updateBatch(reviseFiles);
    }

    private List<AchievementReviseTaskDO> getReviseList(Long achievementId) {
        return achievementReviseTaskMapper.selectList(new LambdaQueryWrapperX<AchievementReviseTaskDO>()
                .eq(AchievementReviseTaskDO::getAchievementId, achievementId)
                .eq(AchievementReviseTaskDO::getStatus, REVISE_SUBMITTED)
                .orderByAsc(AchievementReviseTaskDO::getReturnNodeSort));
    }
}
