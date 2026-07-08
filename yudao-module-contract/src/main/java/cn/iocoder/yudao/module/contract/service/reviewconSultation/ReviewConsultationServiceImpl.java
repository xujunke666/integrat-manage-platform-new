package cn.iocoder.yudao.module.contract.service.reviewconSultation;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewconSultation.ReviewConsultationMapper;
import cn.iocoder.yudao.module.contract.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants;
import cn.iocoder.yudao.module.contract.util.GenerateNumUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_CONSULTATION_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.ZXXM;

@Service
@Validated
@Slf4j
public class ReviewConsultationServiceImpl implements ReviewConsultationService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewConsultationMapper reviewConsultationMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewConsultation(ReviewConsultationSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.ZXXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        ReviewConsultationDO reviewConsultation = BeanUtils.toBean(createReqVO, ReviewConsultationDO.class);
        reviewConsultation.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        reviewConsultation.setCreateTime(LocalDateTime.now());
        reviewConsultation.setUpdateTime(LocalDateTime.now());
        reviewConsultation.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewConsultationMapper.insert(reviewConsultation);

        saveProjectPurchaseData(createReqVO, projectNumber);
        return reviewConsultation.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewConsultation(ReviewConsultationSaveReqVO updateReqVO) {
        validateReviewConsultationExists(updateReqVO.getId());
        ReviewConsultationDO updateObj = BeanUtils.toBean(updateReqVO, ReviewConsultationDO.class);
        updateObj.setUpdateTime(LocalDateTime.now());
        editProjectPurchaseData(updateReqVO);
        reviewConsultationMapper.updateById(updateObj);
    }

    @Override
    public void deleteReviewConsultation(Long id) {
        validateReviewConsultationExists(id);
        reviewConsultationMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteReviewConsultationListByIds(List<Long> ids) {
        reviewConsultationMapper.deleteByIds(ids);
    }

    private void validateReviewConsultationExists(Long id) {
        if (reviewConsultationMapper.selectById(id) == null) {
            throw exception(REVIEW_CONSULTATION_NOT_EXISTS);
        }
    }

    @Override
    public ReviewConsultationDO getReviewConsultation(Long id) {
        return reviewConsultationMapper.selectById(id);
    }

    @Override
    public PageResult<ReviewConsultationDO> getReviewConsultationPage(ReviewConsultationPageReqVO pageReqVO) {
        return reviewConsultationMapper.selectPage(pageReqVO);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(ReviewConsultationSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                .projectType(ZXXM.getDesc())
                .projectNumber(projectNumber)
                .projectName(createReqVO.getProjectName())
                .processStatus(ProcessStatusEnum.getByCode(1).getDesc())
                .build();
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderId())) {
            projectPurchaseDo.setProjectLeaderId(createReqVO.getProjectLeaderId());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderName())) {
            projectPurchaseDo.setProjectLeaderName(createReqVO.getProjectLeaderName());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderDept())) {
            projectPurchaseDo.setProjectLeaderDept(createReqVO.getProjectLeaderDept());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectAmount())) {
            projectPurchaseDo.setProjectAmount(createReqVO.getProjectAmount());
        }
        projectPurchaseDo.setUserId(SecurityFrameworkUtils.getLoginUserId());
        projectPurchaseDo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        projectPurchaseDo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseDo.setCreateTime(LocalDateTime.now());
        projectPurchaseMapper.insert(projectPurchaseDo);
    }

    @Transactional(rollbackFor = Exception.class)
    public void editProjectPurchaseData(ReviewConsultationSaveReqVO updateReqVO) {
        ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                .eq(ProjectPurchaseDO::getProjectNumber, updateReqVO.getProjectNumber())
        );
        if (ObjectUtils.isNotEmpty(updateReqVO.getProjectNumber())) {
            projectPurchaseDo.setProjectName(updateReqVO.getProjectName());
        }
        if (StringUtils.isNotEmpty(updateReqVO.getProjectName())) {
            projectPurchaseDo.setProjectName(updateReqVO.getProjectName());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getProjectLeaderId())) {
            projectPurchaseDo.setProjectLeaderId(updateReqVO.getProjectLeaderId());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getProjectLeaderName())) {
            projectPurchaseDo.setProjectLeaderName(updateReqVO.getProjectLeaderName());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getProjectLeaderDept())) {
            projectPurchaseDo.setProjectLeaderDept(updateReqVO.getProjectLeaderDept());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getProjectAmount())) {
            projectPurchaseDo.setProjectAmount(updateReqVO.getProjectAmount());
        }
        projectPurchaseDo.setUpdateTime(LocalDateTime.now());
        projectPurchaseDo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseMapper.updateById(projectPurchaseDo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitReviewConsultationForApproval(LoginUser loginUser, ReviewConsultationSaveReqVO reviewConsultationVo) {
        ReviewConsultationDO bean;
        String projectNumber = ProjectNumPrefixConstants.ZXXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(reviewConsultationVo.getId())) {
                bean = BeanUtils.toBean(reviewConsultationVo, ReviewConsultationDO.class);
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                bean.setProjectNumber(projectNumber);
                bean.setCreateTime(LocalDateTime.now());
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                reviewConsultationMapper.insert(bean);
            } else {
                bean = BeanUtils.toBean(reviewConsultationVo, ReviewConsultationDO.class);
            }
            Long id = bean.getId();
            HashMap<String, Object> variables = new HashMap<>();
            //生产单位-项目负责人
            variables.put("projectLeaderId", bean.getProjectLeaderId());
            //生产单位-部门负责人
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());
            //封装审批数据
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(ZXXM.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            reviewConsultationMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(ZXXM.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(reviewConsultationVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .processInstanceId(processInstanceId)
                    .build();

            if (ObjectUtils.isNotEmpty(reviewConsultationVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(reviewConsultationVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(reviewConsultationVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(reviewConsultationVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(reviewConsultationVo.getProjectLeaderDept())) {
                projectPurchaseDo.setProjectLeaderDept(reviewConsultationVo.getProjectLeaderDept());
            }
            if (ObjectUtils.isNotEmpty(reviewConsultationVo.getProjectAmount())) {
                projectPurchaseDo.setProjectAmount(reviewConsultationVo.getProjectAmount());
            }
            projectPurchaseDo.setUserId(loginUser.getId());
            projectPurchaseDo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
            projectPurchaseDo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
            projectPurchaseDo.setCreateTime(LocalDateTime.now());
            projectPurchaseMapper.insert(projectPurchaseDo);

            return CommonResult.success("0");
        } catch (Exception e) {
            log.error("发起申请流程失败：{}", e.getMessage());
            return CommonResult.error("1");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, String processInstanceId) {
        log.info("updateStatusAndFormData 开始执行：processInstanceId={}, status={}", processInstanceId, status);

        ReviewConsultationDO reviewConsultationDo = reviewConsultationMapper.selectOne(new LambdaQueryWrapper<ReviewConsultationDO>()
                .eq(ReviewConsultationDO::getProcessInstanceId, processInstanceId).eq(ReviewConsultationDO::getDeleted, "0"));

        if (ObjUtil.isEmpty(reviewConsultationDo)) {
            log.warn("ReviewConsultationDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewConsultationDo.setProcessStatus(status);
        reviewConsultationDo.setUpdateTime(LocalDateTime.now());

        int reviewConsultationResult = reviewConsultationMapper.updateById(reviewConsultationDo);
        log.info("reviewConsultation 更新结果：result={}", reviewConsultationResult);

        if (reviewConsultationResult <= 0) {
            log.error("reviewConsultation 更新失败，processInstanceId={}, status={}", processInstanceId, status);
            throw new RuntimeException("后端reviewConsultation表单更新状态出错");
        }

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        Integer projectPurchaseResult = projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);
        log.info("projectPurchase 更新结果：result={}", projectPurchaseResult);

        if (projectPurchaseResult <= 0) {
            log.error("projectPurchase 更新失败，processInstanceId={}, status={}", processInstanceId, status);
            throw new RuntimeException("后端projectPurchase表单更新状态出错");
        }

        log.info("updateStatusAndFormData 执行完成：processInstanceId={}, status={}", processInstanceId, status);
    }

}
