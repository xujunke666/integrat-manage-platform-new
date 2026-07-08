package cn.iocoder.yudao.module.contract.service.reviewManagement;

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
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewManagement.ReviewManagementMapper;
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
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_MANAGEMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.XMGL;

@Service
@Validated
@Slf4j
public class ReviewManagementServiceImpl implements ReviewManagementService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewManagementMapper reviewManagementMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewManagement(ReviewManagementSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.XMGL_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        ReviewManagementDO reviewManagement = BeanUtils.toBean(createReqVO, ReviewManagementDO.class);
        reviewManagement.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        reviewManagement.setCreateTime(LocalDateTime.now());
        reviewManagement.setUpdateTime(LocalDateTime.now());
        reviewManagement.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewManagementMapper.insert(reviewManagement);

        saveProjectPurchaseData(createReqVO, projectNumber);
        return reviewManagement.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewManagement(ReviewManagementSaveReqVO updateReqVO) {
        validateReviewManagementExists(updateReqVO.getId());
        ReviewManagementDO updateObj = BeanUtils.toBean(updateReqVO, ReviewManagementDO.class);
        updateObj.setUpdateTime(LocalDateTime.now());
        reviewManagementMapper.updateById(updateObj);

        editProjectPurchaseData(updateReqVO);
    }

    @Override
    public void deleteReviewManagement(Long id) {
        validateReviewManagementExists(id);
        reviewManagementMapper.deleteById(id);
    }

    @Override
    public void deleteReviewManagementListByIds(List<Long> ids) {
        reviewManagementMapper.deleteByIds(ids);
    }

    private void validateReviewManagementExists(Long id) {
        if (reviewManagementMapper.selectById(id) == null) {
            throw exception(REVIEW_MANAGEMENT_NOT_EXISTS);
        }
    }

    @Override
    public ReviewManagementDO getReviewManagement(Long id) {
        return reviewManagementMapper.selectById(id);
    }

    @Override
    public PageResult<ReviewManagementDO> getReviewManagementPage(ReviewManagementPageReqVO pageReqVO) {
        return reviewManagementMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitReviewManagementForApproval(LoginUser loginUser, ReviewManagementSaveReqVO reviewManagementVo) {
        ReviewManagementDO bean;
        String projectNumber = ProjectNumPrefixConstants.XMGL_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(reviewManagementVo.getId())) {
                bean = BeanUtils.toBean(reviewManagementVo, ReviewManagementDO.class);
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                bean.setProjectNumber(projectNumber);
                bean.setCreateTime(LocalDateTime.now());
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                reviewManagementMapper.insert(bean);
            } else {
                bean = BeanUtils.toBean(reviewManagementVo, ReviewManagementDO.class);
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
            reqDTO.setProcessDefinitionKey(XMGL.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            reviewManagementMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(XMGL.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(reviewManagementVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .processInstanceId(processInstanceId)
                    .build();

            if (ObjectUtils.isNotEmpty(reviewManagementVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(reviewManagementVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(reviewManagementVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(reviewManagementVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(reviewManagementVo.getProjectLeaderDept())) {
                projectPurchaseDo.setProjectLeaderDept(reviewManagementVo.getProjectLeaderDept());
            }
            if (ObjectUtils.isNotEmpty(reviewManagementVo.getProjectAmount())) {
                projectPurchaseDo.setProjectAmount(reviewManagementVo.getProjectAmount());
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
        log.info("updateStatusAndFormData - processInstanceId={}, status={}", processInstanceId, status);

        ReviewManagementDO reviewDO = reviewManagementMapper.selectOne(new LambdaQueryWrapper<ReviewManagementDO>()
                .eq(ReviewManagementDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewDO)) {
            log.warn("ReviewManagementDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewDO.setProcessStatus(status);
        reviewDO.setUpdateTime(LocalDateTime.now());
        reviewManagementMapper.updateById(reviewDO);

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(ReviewManagementSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                .projectType(XMGL.getDesc())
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
    public void editProjectPurchaseData(ReviewManagementSaveReqVO updateReqVO) {
        ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                .eq(ProjectPurchaseDO::getProjectNumber, updateReqVO.getProjectNumber())
        );
        if (StringUtils.isNotEmpty(updateReqVO.getProjectNumber())) {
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
}
