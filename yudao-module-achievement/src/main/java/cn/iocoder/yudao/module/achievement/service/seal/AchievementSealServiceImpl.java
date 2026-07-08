package cn.iocoder.yudao.module.achievement.service.seal;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementReviewRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.AchievementSealedFileSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.seal.vo.SealedFileVO;
import cn.iocoder.yudao.module.achievement.convert.seal.AchievementSealConvert;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementRelativeFileDO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementFileMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementRelativeFileMapper;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementReviewMapper;
import cn.iocoder.yudao.module.achievement.enums.SealStatusEnum;
import cn.iocoder.yudao.module.achievement.util.BaseDOUtils;
import cn.iocoder.yudao.module.achievement.util.ProcessUtil;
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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.AchievementConstants.PDK_SEAL;
import static cn.iocoder.yudao.module.achievement.enums.CommonConstants.DIFF_CREATE;
import static cn.iocoder.yudao.module.achievement.enums.CommonConstants.DIFF_DELETE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_CANT_RESTART;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.ACHIEVEMENT_SEAL_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_DELETE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_EDIT_OR_SUBMIT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.CANT_UPLOAD_SEALED_FILE;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROCESS_RELATED_BUSINESS_NOT_EXISTED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_EXIST;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_NOT_PASSED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.SEAL_FILE_APPLIED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.SEAL_FILE_NOT_APPROVED;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.SEAL_FILE_NOT_BELONG_PROJECT;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.SEAL_FILE_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.FAIL;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.REQUEST_EXTRA;
import static cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum.SEAL;
import static cn.iocoder.yudao.module.achievement.enums.ReviewTypeEnum.isSeal;
import static cn.iocoder.yudao.module.achievement.enums.SealStatusEnum.canApply;
import static cn.iocoder.yudao.module.achievement.enums.SealStatusEnum.getStatusName;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.getFormDataList;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.inStatus;
import static cn.iocoder.yudao.module.achievement.util.ProcessUtil.isProcessRunning;

/**
 * 成果用印申请 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
@Slf4j
public class AchievementSealServiceImpl implements AchievementSealService {
    private static final String MODULE_NAME = "技术成果用印申请";

    @Resource
    private AchievementReviewMapper achievementReviewMapper;

    @Resource
    private AchievementFileMapper achievementFileMapper;

    @Resource
    private AchievementRelativeFileMapper achievementRelativeFileMapper;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private BpmProcessInstanceApi processInstanceApi;

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "创建成果用印申请",
        bizNo = "{{#achievementSeal != null ? #achievementSeal.id : 0}}",
        success = "成果用印申请创建成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public Long createAchievementSeal(AchievementSealSaveReqVO reqVO) {
        // 插入
        AchievementReviewDO achievementSeal = saveAchievementSeal(reqVO);
        LogRecordContext.putVariable("achievementSeal", achievementSeal);
        // 返回
        return achievementSeal.getId();
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "修改成果用印申请",
        bizNo = "{{#reqVO.id != null ? #reqVO.id : 0}}",
        success = "成果用印申请修改成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void updateAchievementSeal(AchievementSealSaveReqVO reqVO) {
        saveAchievementSeal(reqVO);
    }

    @Override
    @LogRecord(type = MODULE_NAME,
        subType = "删除成果用印申请",
        bizNo = "{{#id}}",
        success = "删除成果用印申请成功",
        fail = FAIL,
        extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void deleteAchievementSeal(Long id) {
        // 校验存在
        AchievementReviewDO dbObj = validateAchievementSealExists(id);
        if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
            BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
            throw exception(CANT_DELETE, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
        }
        LogRecordContext.putVariable("reqVO", dbObj);

        resetSealInfoBySealId(id);
        deleteRelativeFile(id);

        // 删除
        achievementReviewMapper.deleteById(id);
    }

    private AchievementReviewDO validateAchievementSealExists(Long id) {
        AchievementReviewDO achievementSeal = achievementReviewMapper.selectById(id);
        if (achievementSeal == null || !Objects.equals(achievementSeal.getReviewType(), SEAL.getType())) {
            throw exception(ACHIEVEMENT_SEAL_NOT_EXISTS);
        }

        return achievementSeal;
    }

    @Override
    public AchievementReviewDO getAchievementSeal(Long id) {
        return achievementReviewMapper.selectById(id);
    }

    @Override
    public AchievementSealRespVO getAchievementSealDetail(Long id) {
        AchievementReviewDO dbObj = achievementReviewMapper.getById(id);
        if (dbObj == null || !isSeal(dbObj.getReviewType())) {
            return null;
        }

        AchievementSealRespVO respVO = AchievementSealConvert.INSTANCE.convert(dbObj);
        respVO.setFiles(achievementFileMapper.selectSealFileList(id));
        if (isProcessRunning(dbObj.getProcessStatus())) {
            respVO.setFormDatas(getFormDataList(dbObj.getProcessInstanceId()));
        }

        return respVO;
    }

    @Override
    public AchievementSealRespVO restartAchievementSeal(Long id) {
        AchievementReviewDO dbObj = achievementReviewMapper.getById(id);
        if (dbObj == null || !isSeal(dbObj.getReviewType())) {
            return null;
        }

        if (!inStatus(dbObj.getProcessStatus(), BpmTaskStatusEnum.REJECT, BpmTaskStatusEnum.CANCEL)) {
            throw exception(ACHIEVEMENT_CANT_RESTART, getStatusName(dbObj.getProcessStatus()));
        }

        AchievementSealRespVO respVO = AchievementSealConvert.INSTANCE.convert(dbObj);
        // 重新发起：将状态重置为未提交，只需保留已上传的文件列表，清空初始url和文件名
        respVO.setId(null);
        respVO.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
        respVO.setProcessInstanceId(null);
        respVO.setProcessStarter(null);
        respVO.setProcessStartTime(null);
        respVO.setProcessEndTime(null);
        respVO.setFormDatas(null);
        respVO.setFiles(achievementFileMapper.selectSealFileList(id));

        return respVO;
    }

    @Override
    public PageResult<AchievementReviewDO> getAchievementSealPage(AchievementSealPageReqVO pageReqVO) {
        return achievementReviewMapper.selectSealPage(pageReqVO);
    }

    private AchievementReviewDO saveAchievementSeal(AchievementSealSaveReqVO reqVO) {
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
            AchievementReviewDO achievementSeal = AchievementSealConvert.INSTANCE.convert(reqVO);

            // 校验用印文件有效性
            validateSealFiles(achievementSeal, reqVO.getRelativeFileIds());

            achievementSeal.setReviewType(SEAL.getType());
            achievementSeal.setProcessDefinitionKey(PDK_SEAL);
            achievementSeal.setProcessStatus(BpmTaskStatusEnum.NOT_START.getStatus());
            achievementSeal.setUserId(SecurityFrameworkUtils.getLoginUserId());
            achievementSeal.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
            BaseDOUtils.resetOperateName(achievementSeal);
            achievementReviewMapper.insert(achievementSeal);

            // 设置用印申请信息
            if (CollectionUtil.isNotEmpty(reqVO.getRelativeFileIds())) {
                saveSealInfos(achievementSeal.getId(), reqVO.getRelativeFileIds());
            }

            insertRelativeFile(achievementSeal.getId(), reqVO.getRelativeFileIds());

            return achievementSeal;
        } else {
            // 校验存在
            AchievementReviewDO dbObj = validateAchievementSealExists(reqVO.getId());
            // 校验用印文件有效性
            validateSealFiles(dbObj, reqVO.getRelativeFileIds());
            // 校验状态
            if (!BpmTaskStatusEnum.NOT_START.getStatus().equals(dbObj.getProcessStatus())) {
                BpmTaskStatusEnum statusEnum = BpmTaskStatusEnum.valueOf(dbObj.getProcessStatus());
                throw exception(CANT_EDIT_OR_SUBMIT, statusEnum == null ? dbObj.getProcessStatus() : statusEnum.getName());
            }

            // 更新
            AchievementReviewDO updateObj = AchievementSealConvert.INSTANCE.convert(reqVO);
            updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
            achievementReviewMapper.updateById(updateObj);

            List<AchievementRelativeFileDO> oldRelatives = achievementRelativeFileMapper.selectListByAchievementId(SEAL.getType(), reqVO.getId());
            List<Long> oldRelativeFileIds = CollectionUtils.convertList(oldRelatives, AchievementRelativeFileDO::getFileId);
            // 设置用印文件申请信息
            List<List<Long>> diffList = CollectionUtils.diffList(oldRelativeFileIds, reqVO.getRelativeFileIds(), (x,y)-> Objects.equals(x, y));
            if (CollectionUtil.isNotEmpty(diffList.get(DIFF_CREATE))) {
                saveSealInfos(reqVO.getId(), diffList.get(DIFF_CREATE));
            }
            if (CollectionUtil.isNotEmpty(diffList.get(DIFF_DELETE))) {
                resetSealInfosByFileId(diffList.get(DIFF_DELETE));
            }
            deleteRelativeFile(reqVO.getId());
            insertRelativeFile(reqVO.getId(), reqVO.getRelativeFileIds());

            return updateObj;
        }
    }

    @Override
    @LogRecord(type = MODULE_NAME,
            subType = "保存并发起成果用印申请流程",
            bizNo = "{{#reqVO.id}}",
            success = "成果用印申请流程发起成功: {{#processInstanceId}}",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    @Transactional(rollbackFor = Exception.class)
    public void submitAchievementSeal(AchievementSealSaveReqVO reqVO) {
        AchievementReviewDO review = saveAchievementSeal(reqVO);

        Map<String, Object> processInstanceVariables = new HashMap<>();

        if (reqVO.getTecnicalLeaderId() != null) {
            processInstanceVariables.put("projectCheckerId", reqVO.getTecnicalLeaderId());
        } else {
            processInstanceVariables.put("projectCheckerId", reqVO.getProjectLeaderId());
        }
        processInstanceVariables.put("productionCheckerId", reqVO.getProductionManagerId());
        String processInstanceId = processInstanceApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO()
                        .setVariables(processInstanceVariables)
                        .setProcessDefinitionKey(PDK_SEAL)
                        .setBusinessKey(String.valueOf(review.getId())));

        achievementReviewMapper.updateProcessInstanceId(review.getId(), processInstanceId);
        updateSealStatus(review.getId(), SealStatusEnum.WAIT_APPROVE.getStatus());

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

        updateSealStatus(review.getId(), processStatus);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = MODULE_NAME,
            subType = "上传盖章件",
            bizNo = "{{#reqVO.id}}",
            success = "盖章件上传成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    public void saveSealedFile(AchievementSealedFileSaveReqVO reqVO) {
        // 校验存在
        AchievementReviewDO dbObj = validateAchievementSealExists(reqVO.getId());
        if (!SealStatusEnum.WAIT_UPLOAD.getStatus().equals(dbObj.getProcessStatus())) {
            throw exception(CANT_UPLOAD_SEALED_FILE, getStatusName(dbObj.getProcessStatus()));
        }
        // 校验用印文件有效性
        List<Long> achievementIds = CollectionUtils.convertList(reqVO.getSealedFiles(), SealedFileVO::getId);
        validateSealFiles(dbObj, achievementIds);
        saveSealedFileIds(reqVO.getSealedFiles());
    }

    private void validateSealFiles(AchievementReviewDO achievementSeal, List<Long> relativeFileIds) {
        if (CollUtil.isEmpty(relativeFileIds)) {
            return;
        }

        List<AchievementFileDO> files = achievementFileMapper.getAchievementFileByIds(relativeFileIds);
        if (relativeFileIds.size() != files.size()) {
            List<Long> fileIds = CollectionUtils.convertList(files, AchievementFileDO::getId);
            List<List<Long>> diffs = CollectionUtils.diffList(relativeFileIds, fileIds, (x, y)->x.equals(y));
            throw exception(SEAL_FILE_NOT_EXISTS, diffs.get(DIFF_DELETE));
        }

        for (AchievementFileDO file : files) {
            if (!Objects.equals(achievementSeal.getProjectId(), file.getProjectId())) {
                throw exception(SEAL_FILE_NOT_BELONG_PROJECT, file.getFilename());
            }
            if (!ProcessUtil.isApprove(file.getProcessStatus())) {
                throw exception(SEAL_FILE_NOT_APPROVED, file.getFilename());
            }
            if (file.getSealId() > 0L && !canApply(file.getSealedStatus()) && !Objects.equals(file.getSealId(), achievementSeal.getId())) {
                throw exception(SEAL_FILE_APPLIED, file.getFilename());
            }
        }
    }

    private int saveSealInfos(Long sealId, Collection<Long> relativeFileIds) {
        return achievementFileMapper.update(null, new LambdaUpdateWrapper<AchievementFileDO>()
                .in(AchievementFileDO::getId, relativeFileIds)
                .set(AchievementFileDO::getSealId, sealId)
                .set(AchievementFileDO::getSealedStatus, SealStatusEnum.WAIT_SUBMIT.getStatus()));
    }

    private int resetSealInfoBySealId(Long sealId) {
        return achievementFileMapper.update(null, new LambdaUpdateWrapper<AchievementFileDO>()
                .eq(AchievementFileDO::getSealId, sealId)
                .set(AchievementFileDO::getSealId, 0L)
                .set(AchievementFileDO::getSealedStatus, SealStatusEnum.NOT_APPLY.getStatus()));
    }

    private int resetSealInfosByFileId(Collection<Long> relativeFileIds) {
        return achievementFileMapper.update(null, new LambdaUpdateWrapper<AchievementFileDO>()
                .in(AchievementFileDO::getId, relativeFileIds)
                .set(AchievementFileDO::getSealId, 0L)
                .set(AchievementFileDO::getSealedStatus, SealStatusEnum.NOT_APPLY.getStatus()));
    }

    private int deleteRelativeFile(Long sealId) {
        return achievementRelativeFileMapper.deleteByAchievementId(SEAL.getType(), sealId);
    }

    private void insertRelativeFile(Long sealId, List<Long> fileIds) {
        achievementRelativeFileMapper.insertBatch(SEAL.getType(), sealId, fileIds);
    }

    private void saveSealedFileIds(List<SealedFileVO> sealedFiles) {
        for (SealedFileVO vo : sealedFiles) {
            achievementFileMapper.update(null, new LambdaUpdateWrapper<AchievementFileDO>()
                    .eq(AchievementFileDO::getId, vo.getId())
                    .set(AchievementFileDO::getSealedFileId, vo.getSealedFileId()));
        }
    }

    private int updateSealStatus(Long sealId, Integer status) {
        return achievementFileMapper.update(null, new LambdaUpdateWrapper<AchievementFileDO>()
                .eq(AchievementFileDO::getSealId, sealId)
                .set(AchievementFileDO::getSealedStatus, status));
    }
}
