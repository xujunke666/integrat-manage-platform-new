package cn.iocoder.yudao.module.contract.service.reviewEngineeringSupervision;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewenginEeringSupervision.ReviewEngineeringSupervisionMapper;
import cn.iocoder.yudao.module.contract.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants;
import cn.iocoder.yudao.module.contract.util.GenerateNumUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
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
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_ENGINEERING_SUPERVISION_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.GCJL;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.XMGL;

/**
 * 项目要求确定与评审表（工程监理） Service 实现类
 */
@Service
@Validated
@Slf4j
public class ReviewEngineeringSupervisionServiceImpl implements ReviewEngineeringSupervisionService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewEngineeringSupervisionMapper reviewEngineeringSupervisionMapper;

    @Resource
    @Lazy
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewEngineeringSupervision(ReviewEngineeringSupervisionSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.GCJL_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        // 插入
        ReviewEngineeringSupervisionDO reviewEngineeringSupervision = BeanUtils.toBean(createReqVO, ReviewEngineeringSupervisionDO.class);
        reviewEngineeringSupervision.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewEngineeringSupervisionMapper.insert(reviewEngineeringSupervision);

        saveProjectPurchaseData(createReqVO, projectNumber);

        // 返回
        return reviewEngineeringSupervision.getId();
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewEngineeringSupervision(ReviewEngineeringSupervisionSaveReqVO updateReqVO) {
        // 校验存在
        validateReviewEngineeringSupervisionExists(updateReqVO.getId());
        // 更新
        ReviewEngineeringSupervisionDO updateObj = BeanUtils.toBean(updateReqVO, ReviewEngineeringSupervisionDO.class);
        reviewEngineeringSupervisionMapper.updateById(updateObj);

        editProjectPurchaseData(updateReqVO);
    }


    @Override
    public void deleteReviewEngineeringSupervision(Long id) {
        // 校验存在
        validateReviewEngineeringSupervisionExists(id);
        // 删除
        reviewEngineeringSupervisionMapper.deleteById(id);
    }

    @Override
    public void deleteReviewEngineeringSupervisionListByIds(List<Long> ids) {
        // 删除
        reviewEngineeringSupervisionMapper.deleteByIds(ids);
    }


    private void validateReviewEngineeringSupervisionExists(Long id) {
        if (reviewEngineeringSupervisionMapper.selectById(id) == null) {
            throw exception(REVIEW_ENGINEERING_SUPERVISION_NOT_EXISTS);
        }
    }

    @Override
    public ReviewEngineeringSupervisionDO getReviewEngineeringSupervision(Long id) {
        return reviewEngineeringSupervisionMapper.selectById(id);
    }

    @Override
    public PageResult<ReviewEngineeringSupervisionDO> getReviewEngineeringSupervisionPage(ReviewEngineeringSupervisionPageReqVO pageReqVO) {
        return reviewEngineeringSupervisionMapper.selectPage(pageReqVO);
    }


    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(ReviewEngineeringSupervisionSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder().projectType(GCJL.getDesc()).projectNumber(projectNumber).projectName(createReqVO.getProjectName())
                .processStatus(ProcessStatusEnum.getByCode(1).getDesc()).build();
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
    public void editProjectPurchaseData(ReviewEngineeringSupervisionSaveReqVO updateReqVO) {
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> createEngineeringSupervision(Long userId, ReviewEngineeringSupervisionSaveReqVO projectReviewEngineeringSupervisionVo) {
        try {
            String projectNumber = ProjectNumPrefixConstants.GCJL_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
            // 直接判断项目编号是否为空，为空证明是写完数据直接点提交审批，有值则是从详情进来
            ReviewEngineeringSupervisionDO bean;
            if (StringUtils.isEmpty(projectReviewEngineeringSupervisionVo.getProjectNumber())) {
                // 1、先向投标项目表中插入数据
                projectReviewEngineeringSupervisionVo.setProjectNumber(projectNumber);
                projectReviewEngineeringSupervisionVo.setStatus(BpmTaskStatusEnum.RUNNING.getStatus());
                bean = BeanUtils.toBean(projectReviewEngineeringSupervisionVo, ReviewEngineeringSupervisionDO.class);
                bean.setUserId(userId);
                int result = reviewEngineeringSupervisionMapper.insert(bean);
                if (result <= 0) {
                    return CommonResult.error("createEngineeringSupervision-提交审批失败");
                }
            } else {
                bean = BeanUtils.toBean(projectReviewEngineeringSupervisionVo, ReviewEngineeringSupervisionDO.class);
            }
            String id = String.valueOf(bean.getId());

            // 2.发起申请流程
            /**
             * 新增条件扭转：用于是正常走流程还是退回给发起人
             */
            HashMap<String, Object> variables = new HashMap<>();
            //生产单位-项目负责人
            variables.put("projectLeaderId", bean.getProjectLeaderId());
            //生产单位-部门负责人
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());
            //封装审批数据
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(GCJL.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(userId, reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            reviewEngineeringSupervisionMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder().projectType(GCJL.getDesc()).projectNumber(bean.getProjectNumber()).projectName(projectReviewEngineeringSupervisionVo.getProjectName())
                    .processInstanceId(processInstanceId)
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName()).build();
            if (ObjectUtils.isNotEmpty(projectReviewEngineeringSupervisionVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(projectReviewEngineeringSupervisionVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(projectReviewEngineeringSupervisionVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(projectReviewEngineeringSupervisionVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(projectReviewEngineeringSupervisionVo.getProjectLeaderDept())) {
                projectPurchaseDo.setProjectLeaderDept(projectReviewEngineeringSupervisionVo.getProjectLeaderDept());
            }
            if (ObjectUtils.isNotEmpty(projectReviewEngineeringSupervisionVo.getProjectAmount())) {
                projectPurchaseDo.setProjectAmount(projectReviewEngineeringSupervisionVo.getProjectAmount());
            }
            projectPurchaseDo.setProcessStartTime(System.currentTimeMillis());
            projectPurchaseDo.setUserId(userId);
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

        ReviewEngineeringSupervisionDO reviewDO = reviewEngineeringSupervisionMapper.selectOne(new LambdaQueryWrapper<ReviewEngineeringSupervisionDO>()
                .eq(ReviewEngineeringSupervisionDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewDO)) {
            log.warn("ReviewEngineeringSupervisionDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewDO.setProcessStatus(status);
        reviewDO.setUpdateTime(LocalDateTime.now());
        reviewEngineeringSupervisionMapper.updateById(reviewDO);

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }

}
