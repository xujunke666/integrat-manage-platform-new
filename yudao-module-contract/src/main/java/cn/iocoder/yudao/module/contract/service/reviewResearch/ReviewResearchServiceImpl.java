package cn.iocoder.yudao.module.contract.service.reviewResearch;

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
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewResearch.ReviewResearchMapper;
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
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_RESEARCH_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.KYXM;

@Service
@Validated
@Slf4j
public class ReviewResearchServiceImpl implements ReviewResearchService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewResearchMapper reviewResearchMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewResearch(ReviewResearchSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.KYXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        ReviewResearchDO reviewResearch = BeanUtils.toBean(createReqVO, ReviewResearchDO.class);
        reviewResearch.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        reviewResearch.setCreateTime(LocalDateTime.now());
        reviewResearch.setUpdateTime(LocalDateTime.now());
        reviewResearch.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewResearchMapper.insert(reviewResearch);

        saveProjectPurchaseData(createReqVO, projectNumber);
        return reviewResearch.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewResearch(ReviewResearchSaveReqVO updateReqVO) {
        validateReviewResearchExists(updateReqVO.getId());
        ReviewResearchDO updateObj = BeanUtils.toBean(updateReqVO, ReviewResearchDO.class);
        updateObj.setUpdateTime(LocalDateTime.now());
        reviewResearchMapper.updateById(updateObj);

        editProjectPurchaseData(updateReqVO);
    }

    @Override
    public void deleteReviewResearch(Long id) {
        validateReviewResearchExists(id);
        reviewResearchMapper.deleteById(id);
    }

    @Override
    public void deleteReviewResearchListByIds(List<Long> ids) {
        reviewResearchMapper.deleteByIds(ids);
    }

    private void validateReviewResearchExists(Long id) {
        if (reviewResearchMapper.selectById(id) == null) {
            throw exception(REVIEW_RESEARCH_NOT_EXISTS);
        }
    }

    @Override
    public ReviewResearchDO getReviewResearch(Long id) {
        return reviewResearchMapper.selectById(id);
    }

    @Override
    public PageResult<ReviewResearchDO> getReviewResearchPage(ReviewResearchPageReqVO pageReqVO) {
        return reviewResearchMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitReviewResearchForApproval(LoginUser loginUser, ReviewResearchSaveReqVO reviewResearchVo) {
        ReviewResearchDO bean;
        String projectNumber = ProjectNumPrefixConstants.KYXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(reviewResearchVo.getId())) {
                bean = BeanUtils.toBean(reviewResearchVo, ReviewResearchDO.class);
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                bean.setProjectNumber(projectNumber);
                bean.setCreateTime(LocalDateTime.now());
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                reviewResearchMapper.insert(bean);
            } else {
                bean = BeanUtils.toBean(reviewResearchVo, ReviewResearchDO.class);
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
            reqDTO.setProcessDefinitionKey(KYXM.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            reviewResearchMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(KYXM.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(reviewResearchVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .processInstanceId(processInstanceId)
                    .build();

            if (ObjectUtils.isNotEmpty(reviewResearchVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(reviewResearchVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(reviewResearchVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(reviewResearchVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(reviewResearchVo.getProjectLeaderDept())) {
                projectPurchaseDo.setProjectLeaderDept(reviewResearchVo.getProjectLeaderDept());
            }
            if (ObjectUtils.isNotEmpty(reviewResearchVo.getProjectAmount())) {
                projectPurchaseDo.setProjectAmount(reviewResearchVo.getProjectAmount());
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

        ReviewResearchDO reviewDO = reviewResearchMapper.selectOne(new LambdaQueryWrapper<ReviewResearchDO>()
                .eq(ReviewResearchDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewDO)) {
            log.warn("ReviewResearchDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewDO.setProcessStatus(status);
        reviewDO.setUpdateTime(LocalDateTime.now());
        reviewResearchMapper.updateById(reviewDO);

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(ReviewResearchSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                .projectType(KYXM.getDesc())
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
    public void editProjectPurchaseData(ReviewResearchSaveReqVO updateReqVO) {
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
