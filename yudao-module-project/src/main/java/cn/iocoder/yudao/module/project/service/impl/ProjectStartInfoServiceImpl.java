package cn.iocoder.yudao.module.project.service.impl;

import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.enums.BpmBusinessTypeEnum;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.project.controller.admin.project.vo.*;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectProgressPlanDo;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectStartInfoDo;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectProgressPlanMapper;
import cn.iocoder.yudao.module.project.dal.mysql.project.projectStart.ProjectStartInfoMapper;
import cn.iocoder.yudao.module.project.enums.ProjectProcessStatusEnum;
import cn.iocoder.yudao.module.project.service.ProjectStartInfoService;
import cn.iocoder.yudao.module.project.util.GenerateNumberUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Slf4j
@Service
public class ProjectStartInfoServiceImpl implements ProjectStartInfoService {

    @Resource
    private ProjectStartInfoMapper projectStartInfoMapper;

    @Resource
    private ProjectProgressPlanMapper projectProgressPlanMapper;

    @Resource
    private GenerateNumberUtil createNumberUtil;

    @Resource
    private BpmProcessInstanceApi  bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Long> createProjectStartInfo(LoginUser loginUser, @Valid ProjectStartInfoVo createReqVO) {
        ProjectStartInfoDo entity = BeanUtils.toBean(createReqVO, ProjectStartInfoDo.class);
        if (loginUser != null) {
            entity.setUserId(loginUser.getId());
        }
        entity.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());

        if (entity.getProjectNumber() == null || entity.getProjectNumber().isEmpty()) {
            entity.setProjectNumber(createNumberUtil.getProjectNumber());
        }

        projectStartInfoMapper.insert(entity);
        return success(entity.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Long> createProjectWithProgressPlans(LoginUser loginUser, @Valid ProjectStartInfoWithProgressPlansVO createReqVO) {
        log.info("接收到的VO数据: {}", createReqVO);

        ProjectStartInfoDo projectStartInfo = BeanUtils.toBean(createReqVO.getProjectStartInfo(), ProjectStartInfoDo.class);

        if (loginUser != null) {
            projectStartInfo.setUserId(loginUser.getId());
        }
        projectStartInfo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());

        if (projectStartInfo.getProjectNumber() == null || projectStartInfo.getProjectNumber().isEmpty()) {
            projectStartInfo.setProjectNumber(createNumberUtil.getProjectNumber());
        }

        projectStartInfoMapper.insert(projectStartInfo);

        List<ProjectProgressPlanVo> progressPlans = createReqVO.getProgressPlans();
        saveProgressPlans(progressPlans, projectStartInfo.getId(), null);

        return success(projectStartInfo.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> updateProjectWithProgressPlans(@Valid ProjectStartInfoWithProgressPlansVO updateReqVO) {
        ProjectStartInfoDo projectStartInfo = BeanUtils.toBean(updateReqVO.getProjectStartInfo(), ProjectStartInfoDo.class);

        ProjectStartInfoDo existProject = projectStartInfoMapper.selectById(projectStartInfo.getId());
        if (existProject == null) {
            return error(GlobalErrorCodeConstants.NOT_FOUND.getCode(), "项目不存在");
        }

        projectStartInfo.setProcessStatus(existProject.getProcessStatus());
        projectStartInfo.setProcessInstanceId(existProject.getProcessInstanceId());

        projectStartInfo.setUpdateTime(LocalDateTime.now());
        projectStartInfoMapper.updateById(projectStartInfo);

        projectProgressPlanMapper.delete(
                new LambdaQueryWrapperX<ProjectProgressPlanDo>()
                        .eq(ProjectProgressPlanDo::getProjectId, projectStartInfo.getId())
        );

        List<ProjectProgressPlanVo> progressPlans = updateReqVO.getProgressPlans();
        saveProgressPlans(progressPlans, projectStartInfo.getId(), null);

        return success(true);
    }

    private void saveProgressPlans(List<ProjectProgressPlanVo> progressPlans, Long projectId, Long parentId) {
        if (progressPlans == null || progressPlans.isEmpty()) {
            return;
        }

        for (ProjectProgressPlanVo planVo : progressPlans) {
            if (planVo == null) {
                continue;
            }

            ProjectProgressPlanDo plan = BeanUtils.toBean(planVo, ProjectProgressPlanDo.class);
            plan.setId(null);
            plan.setProjectId(projectId);
            plan.setParentId(parentId);

            LocalDateTime now = LocalDateTime.now();
            plan.setCreateTime(now);
            plan.setUpdateTime(now);

            projectProgressPlanMapper.insert(plan);

            if (planVo.getChildren() != null && !planVo.getChildren().isEmpty()) {
                saveProgressPlans(planVo.getChildren(), projectId, plan.getId());
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> updateProjectStartInfo(@Valid ProjectStartInfoVo updateReqVO) {
        ProjectStartInfoDo updateObj = BeanUtils.toBean(updateReqVO, ProjectStartInfoDo.class);
        projectStartInfoMapper.updateById(updateObj);
        return success(true);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> deleteProjectStartInfo(Long id) {
        projectStartInfoMapper.deleteById(id);
        return success(true);
    }

    @Override
    public CommonResult<ProjectStartInfoVo> getProjectStartInfo(Long id) {
        ProjectStartInfoDo entity = projectStartInfoMapper.selectById(id);
        if (entity == null) {
            return error(GlobalErrorCodeConstants.NOT_FOUND.getCode(), "项目启动信息不存在");
        }
        return success(BeanUtils.toBean(entity, ProjectStartInfoVo.class));
    }

    @Override
    public CommonResult<ProjectStartInfoVo> getProjectStartInfoByBpmId(String processInstanceId) {
        ProjectStartInfoDo entity = projectStartInfoMapper.selectOne(
                new LambdaQueryWrapperX<ProjectStartInfoDo>()
                        .eq(ProjectStartInfoDo::getProcessInstanceId, processInstanceId)
        );
        if (entity == null) {
            return error(GlobalErrorCodeConstants.NOT_FOUND.getCode(), "项目启动信息不存在");
        }
        return success(BeanUtils.toBean(entity, ProjectStartInfoVo.class));
    }

    @Override
    public CommonResult<PageResult<ProjectStartInfoVo>> getProjectStartInfoPageList(LoginUser loginUser, @Valid ProjectStartInfoPageReqVO pageReqVO) {
        LambdaQueryWrapperX<ProjectStartInfoDo> queryWrapper = new LambdaQueryWrapperX<ProjectStartInfoDo>()
                .likeIfPresent(ProjectStartInfoDo::getProjectName, pageReqVO.getProjectName())
                .likeIfPresent(ProjectStartInfoDo::getProjectNumber, pageReqVO.getProjectNumber())
                .likeIfPresent(ProjectStartInfoDo::getContractName, pageReqVO.getContractName())
                .likeIfPresent(ProjectStartInfoDo::getContractNumber, pageReqVO.getContractNumber())
                .eqIfPresent(ProjectStartInfoDo::getProjectCategory, pageReqVO.getProjectCategory())
                .eqIfPresent(ProjectStartInfoDo::getEngineeringType, pageReqVO.getEngineeringType())
                .eqIfPresent(ProjectStartInfoDo::getProcessStatus, pageReqVO.getProcessStatus())
                .betweenIfPresent(ProjectStartInfoDo::getBudgetAmount, pageReqVO.getMinBudgetAmount(), pageReqVO.getMaxBudgetAmount())
                .betweenIfPresent(ProjectStartInfoDo::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(ProjectStartInfoDo::getUpdateTime);

        Page<ProjectStartInfoDo> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<ProjectStartInfoDo> resultPage = projectStartInfoMapper.selectPage(page, queryWrapper);

        return success(new PageResult<>(
                BeanUtils.toBean(resultPage.getRecords(), ProjectStartInfoVo.class),
                resultPage.getTotal()
        ));
    }

    @Override
    public CommonResult<ProjectStartInfoWithProgressPlansVO> getProjectStartInfoWithProgressPlans(LoginUser loginUser, Long id) {
        ProjectStartInfoDo projectStartInfo = projectStartInfoMapper.selectById(id);
        if (projectStartInfo == null) {
            return error(GlobalErrorCodeConstants.NOT_FOUND.getCode(), "项目不存在");
        }

        List<ProjectProgressPlanDo> progressPlans = projectProgressPlanMapper.selectList(
                new LambdaQueryWrapperX<ProjectProgressPlanDo>()
                        .eq(ProjectProgressPlanDo::getProjectId, id)
                        .orderByAsc(ProjectProgressPlanDo::getNodeLevel)
                        .orderByAsc(ProjectProgressPlanDo::getId)
        );

        ProjectStartInfoWithProgressPlansVO result = new ProjectStartInfoWithProgressPlansVO();
        result.setProjectStartInfo(BeanUtils.toBean(projectStartInfo, ProjectStartInfoVo.class));
        result.setProgressPlans(BeanUtils.toBean(progressPlans, ProjectProgressPlanVo.class));

        result.setContractList(this.getProjectContractList(id));
        result.setSupplierList(this.getProjectSupplierList(id));
        result.setPersonList(this.getProjectPersonList(id));

        return success(result);
    }

    @Override
    public Integer updateStatusByProcessInstanceId(String processInstanceId, String status) {
        log.info("更新项目启动信息状态，processInstanceId: {}, status: {}", processInstanceId, status);
        if (processInstanceId == null || status == null) {
            return 0;
        }

        ProjectStartInfoDo projectStartInfo = projectStartInfoMapper.selectOne(
                new LambdaQueryWrapperX<ProjectStartInfoDo>()
                        .eq(ProjectStartInfoDo::getProcessInstanceId, processInstanceId)
        );

        if (projectStartInfo == null) {
            log.warn("未找到对应的项目启动信息，processInstanceId: {}", processInstanceId);
            return 0;
        }

        projectStartInfo.setProcessStatus(status);
        projectStartInfo.setUpdateTime(LocalDateTime.now());
        return projectStartInfoMapper.updateById(projectStartInfo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitProjectForApproval(LoginUser loginUser, ProjectStartInfoWithProgressPlansSubmitVO submitReqVO) {
        //TODO 项目启动业务保存（保存后更改状态为审批中）
        ProjectStartInfoDo projectStartInfo = BeanUtils.toBean(submitReqVO.getProjectStartInfo(), ProjectStartInfoDo.class);
        //对当前的项目启动实体类进行判断是新增还是修改
        if (projectStartInfo.getId() == null) {
            projectStartInfo.setUserId(loginUser.getId());
            projectStartInfo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
            projectStartInfo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
            if (projectStartInfo.getProjectNumber() == null || projectStartInfo.getProjectNumber().isEmpty()) {
                projectStartInfo.setProjectNumber(createNumberUtil.getProjectNumber());
            }
            projectStartInfoMapper.insert(projectStartInfo);
        } else {
            projectStartInfo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
            projectStartInfo.setUpdateTime(LocalDateTime.now());
            projectStartInfoMapper.updateById(projectStartInfo);
        }
        // 删除旧的进度计划，重新创建
        projectProgressPlanMapper.delete(new LambdaQueryWrapper<ProjectProgressPlanDo>()
                .eq(ProjectProgressPlanDo::getProjectId, projectStartInfo.getId()));

        // 2. 批量创建/更新进度计划
        List<ProjectProgressPlanVo> progressPlans = submitReqVO.getProgressPlans();
        log.info("开始处理进度计划，数量: {}", progressPlans != null ? progressPlans.size() : 0);
        if (progressPlans != null) {
            saveProgressPlans(progressPlans, projectStartInfo.getId(), null);
        }
        log.info("处理进度计划完成");
        //TODO 调用bpm审批基座提交审批流程返回流程id
        try {
            log.info("开始提交项目启动审批流程");

            HashMap<String, Object> variables = new HashMap<>();
          /*  variables.put("PROCESS_BUSINESS_TYPE", BpmBusinessTypeEnum.PROJECT_START.name());*/
            variables.put("projectId", projectStartInfo.getId());
            variables.put("projectName", projectStartInfo.getProjectName());
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            //setProcessDefinitionKey参数必传
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.XMBGL_XMQD.getType());
            //setBusinessKey参数必传
            reqDTO.setBusinessKey(String.valueOf(projectStartInfo.getId()));
            reqDTO.setVariables(variables);
            //reqDTO.setStartUserSelectAssignees(projectStartInfo.getStartUserSelectAssignees());
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            // 将流程id保存到对应的业务表
            projectStartInfo
                    .setProcessInstanceId(processInstanceId)
                    .setProcessStatus(ProjectProcessStatusEnum.APPROVING.getStatus());
            projectStartInfoMapper.updateById(projectStartInfo);

            // 同步更新进度计划的流程实例ID
            projectProgressPlanMapper.update(
                    new LambdaUpdateWrapper<ProjectProgressPlanDo>()
                            .eq(ProjectProgressPlanDo::getProjectId, projectStartInfo.getId())
                            .set(ProjectProgressPlanDo::getProcessInstanceId, processInstanceId)
                            .set(ProjectProgressPlanDo::getProcessStatus, ProjectProcessStatusEnum.APPROVING.getStatus())
            );
            log.info("创建流程实例成功，ID: {}", processInstanceId);
            return success(processInstanceId);
        }catch (Exception e){
            log.error("项目启动审批流程提交失败", e);
            throw e;
        }
    }

    private List<ProjectContractDetailVO> getProjectContractList(Long projectId) {
        // TODO: 待 contract 模块迁移后完善
        return new ArrayList<>();
    }

    private List<ProjectSupplierDetailVO> getProjectSupplierList(Long projectId) {
        // TODO: 待 supplier 模块迁移后完善
        return new ArrayList<>();
    }

    private List<ProjectPersonDetailVO> getProjectPersonList(Long projectId) {
        // TODO: 待 person 模块完善后通过人员API查询
        return new ArrayList<>();
    }

}
