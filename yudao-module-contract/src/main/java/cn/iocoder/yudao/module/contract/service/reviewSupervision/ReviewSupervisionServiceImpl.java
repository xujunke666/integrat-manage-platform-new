package cn.iocoder.yudao.module.contract.service.reviewSupervision;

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
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision.ReviewSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSupervision.ReviewSupervisionMapper;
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
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_SUPERVISION_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.JDPG;

@Service
@Validated
@Slf4j
public class ReviewSupervisionServiceImpl implements ReviewSupervisionService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewSupervisionMapper reviewSupervisionMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewSupervision(ReviewSupervisionSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.JDPG_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        ReviewSupervisionDO reviewSupervision = BeanUtils.toBean(createReqVO, ReviewSupervisionDO.class);
        reviewSupervision.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        reviewSupervision.setCreateTime(LocalDateTime.now());
        reviewSupervision.setUpdateTime(LocalDateTime.now());
        reviewSupervision.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewSupervisionMapper.insert(reviewSupervision);

        saveProjectPurchaseData(createReqVO, projectNumber);
        return reviewSupervision.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewSupervision(ReviewSupervisionSaveReqVO updateReqVO) {
        validateReviewSupervisionExists(updateReqVO.getId());
        ReviewSupervisionDO updateObj = BeanUtils.toBean(updateReqVO, ReviewSupervisionDO.class);
        updateObj.setUpdateTime(LocalDateTime.now());
        reviewSupervisionMapper.updateById(updateObj);

        editProjectPurchaseData(updateReqVO);
    }

    @Override
    public void deleteReviewSupervision(Long id) {
        validateReviewSupervisionExists(id);
        reviewSupervisionMapper.deleteById(id);
    }

    @Override
    public void deleteReviewSupervisionListByIds(List<Long> ids) {
        reviewSupervisionMapper.deleteByIds(ids);
    }

    private void validateReviewSupervisionExists(Long id) {
        if (reviewSupervisionMapper.selectById(id) == null) {
            throw exception(REVIEW_SUPERVISION_NOT_EXISTS);
        }
    }

    @Override
    public ReviewSupervisionDO getReviewSupervision(Long id) {
        return reviewSupervisionMapper.selectById(id);
    }

    @Override
    public PageResult<ReviewSupervisionDO> getReviewSupervisionPage(ReviewSupervisionPageReqVO pageReqVO) {
        return reviewSupervisionMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitReviewSupervisionForApproval(LoginUser loginUser, ReviewSupervisionSaveReqVO reviewSupervisionVo) {
        ReviewSupervisionDO bean;
        String projectNumber = ProjectNumPrefixConstants.JDPG_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(reviewSupervisionVo.getId())) {
                bean = BeanUtils.toBean(reviewSupervisionVo, ReviewSupervisionDO.class);
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                bean.setProjectNumber(projectNumber);
                bean.setCreateTime(LocalDateTime.now());
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                reviewSupervisionMapper.insert(bean);
            } else {
                bean = BeanUtils.toBean(reviewSupervisionVo, ReviewSupervisionDO.class);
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
            reqDTO.setProcessDefinitionKey(JDPG.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            reviewSupervisionMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(JDPG.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(reviewSupervisionVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .processInstanceId(processInstanceId)
                    .build();

            if (ObjectUtils.isNotEmpty(reviewSupervisionVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(reviewSupervisionVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(reviewSupervisionVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(reviewSupervisionVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(reviewSupervisionVo.getProjectLeaderDept())) {
                projectPurchaseDo.setProjectLeaderDept(reviewSupervisionVo.getProjectLeaderDept());
            }
            if (ObjectUtils.isNotEmpty(reviewSupervisionVo.getProjectAmount())) {
                projectPurchaseDo.setProjectAmount(reviewSupervisionVo.getProjectAmount());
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

        ReviewSupervisionDO reviewDO = reviewSupervisionMapper.selectOne(new LambdaQueryWrapper<ReviewSupervisionDO>()
                .eq(ReviewSupervisionDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewDO)) {
            log.warn("ReviewSupervisionDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewDO.setProcessStatus(status);
        reviewDO.setUpdateTime(LocalDateTime.now());
        reviewSupervisionMapper.updateById(reviewDO);

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }
    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(ReviewSupervisionSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                .projectType(JDPG.getDesc())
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
    public void editProjectPurchaseData(ReviewSupervisionSaveReqVO updateReqVO) {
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
