package cn.iocoder.yudao.module.qualitysafety.service.projectInformationFill;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.process.BpmProcessStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.*;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill.*;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectInformationFill.*;
import cn.iocoder.yudao.module.qualitysafety.util.ProcessStatusEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Slf4j
@Service
public class ProjectInformationFillServiceImpl implements ProjectInformationFillService {

    @Resource
    private ProjectInformationFillMapper projectInformationFillMapper;

    @Resource
    private ProjectProgressInfoMapper projectProgressInfoMapper;

    @Resource
    private ProjectTechSystemFileMapper projectTechSystemFileMapper;

    @Resource
    private AchievementReportMapper achievementReportMapper;

    @Resource
    private ProjectAcceptanceMapper projectAcceptanceMapper;

    @Resource
    private ProjectScheduleMapper projectScheduleMapper;

    @Resource
    private HazardousEngineeringManagementMapper hazardousEngineeringManagementMapper;

    @Resource
    private SpecialEquipmentManagementMapper specialEquipmentManagementMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    @Lazy
    private BpmPermissionChecker bpmPermissionChecker;

    @Resource
    private FileService fileService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProjectInformationFill(ProjectInformationFillSaveReqVO createReqVO) {
        ProjectInformationFillDO bean = BeanUtils.toBean(createReqVO, ProjectInformationFillDO.class);
        bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
        bean.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        bean.setCreateTime(LocalDateTime.now());
        bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        bean.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        projectInformationFillMapper.insert(bean);
        Long id = bean.getId();
        addOrEditBuildData(createReqVO, id);
        return id;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> updateProjectInformationFill(ProjectInformationFillSaveReqVO createReqVO) {
        if (ObjectUtil.isEmpty(projectInformationFillMapper.selectById(createReqVO.getId()))) {
            return CommonResult.error("暂无此条数据");
        }
        ProjectInformationFillDO bean = BeanUtils.toBean(createReqVO, ProjectInformationFillDO.class);
        Long id = bean.getId();
        projectInformationFillMapper.updateById(bean);

        deleteProjectInformationFillData(createReqVO);
        addOrEditBuildData(createReqVO, id);
        return CommonResult.success("修改成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> deleteProjectInformationFill(Long id) {
        if (ObjectUtil.isEmpty(projectInformationFillMapper.selectById(id))) {
            return CommonResult.error("该条数据不存在");
        }
        projectInformationFillMapper.deleteById(id);
        ProjectInformationFillSaveReqVO projectInformationFillSaveReqVO = new ProjectInformationFillSaveReqVO();
        deleteProjectInformationFillData(projectInformationFillSaveReqVO.setId(id));
        return CommonResult.success("删除成功");
    }


    @Override
    public ProjectInformationFillRespVO getProjectInformationFill(Long id) {
        ProjectInformationFillDO supplierBasicInfoDo = projectInformationFillMapper.selectById(id);
        ProjectInformationFillRespVO vo = BeanUtils.toBean(supplierBasicInfoDo, ProjectInformationFillRespVO.class);
        List<ProjectProgressInfoDO> projectProgressInfos = projectProgressInfoMapper.selectList(new LambdaQueryWrapper<ProjectProgressInfoDO>()
                .eq(ProjectProgressInfoDO::getProjectInformationFillId, vo.getId())
        );
        vo.setProjectProgressList(projectProgressInfos);

        List<ProjectTechSystemFileDO> projectTechSystemFiles = projectTechSystemFileMapper.selectList(new LambdaQueryWrapper<ProjectTechSystemFileDO>()
                .eq(ProjectTechSystemFileDO::getProjectInformationFillId, vo.getId())
        );
        List<ProjectTechSystemFileRespVO> techSystemFileRespVOList = BeanUtils.toBean(projectTechSystemFiles, ProjectTechSystemFileRespVO.class);
        techSystemFileRespVOList.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getFileIds())) {
                item.setFileList(fileService.getFiles(item.getFileIds()));
            }
        });
        vo.setProjectTechSystemFileList(techSystemFileRespVOList);

        List<AchievementReportDO> achievementReports = achievementReportMapper.selectList(new LambdaQueryWrapper<AchievementReportDO>()
                .eq(AchievementReportDO::getProjectInformationFillId, vo.getId())
        );
        vo.setAchievementReportList(achievementReports);

        List<ProjectAcceptanceDO> projectAcceptances = projectAcceptanceMapper.selectList(new LambdaQueryWrapper<ProjectAcceptanceDO>()
                .eq(ProjectAcceptanceDO::getProjectInformationFillId, vo.getId())
        );
        List<ProjectAcceptanceRespVO> acceptanceRespVOList = BeanUtils.toBean(projectAcceptances, ProjectAcceptanceRespVO.class);
        acceptanceRespVOList.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getContractResultAttachmentNameIds())) {
                item.setContractResultAttachmentNameList(fileService.getFiles(item.getContractResultAttachmentNameIds()));
            }
            if (ObjectUtils.isNotEmpty(item.getAcceptanceDocumentIds())) {
                item.setAcceptanceDocumentList(fileService.getFiles(item.getAcceptanceDocumentIds()));
            }
        });
        vo.setProjectAcceptanceList(acceptanceRespVOList);

        List<ProjectScheduleDO> projectSchedules = projectScheduleMapper.selectList(new LambdaQueryWrapper<ProjectScheduleDO>()
                .eq(ProjectScheduleDO::getProjectInformationFillId, vo.getId())
        );
        vo.setProjectScheduleList(projectSchedules);

        List<HazardousEngineeringManagementDO> hazardousEngineeringManagements = hazardousEngineeringManagementMapper.selectList(new LambdaQueryWrapper<HazardousEngineeringManagementDO>()
                .eq(HazardousEngineeringManagementDO::getProjectInformationFillId, vo.getId())
        );
        vo.setHazardousEngineeringManagementList(hazardousEngineeringManagements);

        List<SpecialEquipmentManagementDO> specialEquipmentManagements = specialEquipmentManagementMapper.selectList(new LambdaQueryWrapper<SpecialEquipmentManagementDO>()
                .eq(SpecialEquipmentManagementDO::getProjectInformationFillId, vo.getId())
        );
        vo.setSpecialEquipmentManagementList(specialEquipmentManagements);
        return vo;
    }

    @Override
    public PageResult<ProjectInformationFillRespVO> selectProjectInformationFillPageList(ProjectInformationFillPageReqVO createReqVO) {
        LambdaQueryWrapper<ProjectInformationFillDO> queryWrapper = new LambdaQueryWrapper<>();
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectManageId())) {
            queryWrapper.eq(ProjectInformationFillDO::getProjectManageId, createReqVO.getProjectManageId());
        }
        if (StringUtils.isNotEmpty(createReqVO.getProjectNumber())) {
            queryWrapper.like(ProjectInformationFillDO::getProjectNumber, createReqVO.getProjectNumber());
        }
        if (StringUtils.isNotEmpty(createReqVO.getProjectName())) {
            queryWrapper.like(ProjectInformationFillDO::getProjectName, createReqVO.getProjectName());
        }
        if (StringUtils.isNotEmpty(createReqVO.getProcessStatus())) {
            queryWrapper.like(ProjectInformationFillDO::getProcessStatus, createReqVO.getProcessStatus());
        }
        queryWrapper.eq(ProjectInformationFillDO::getDeleted, 0);
        queryWrapper.orderByDesc(ProjectInformationFillDO::getCreateTime);
        IPage<ProjectInformationFillDO> page = MyBatisUtils.buildPage(createReqVO);
        IPage<ProjectInformationFillDO> supplierBasicInfoDoIPage = projectInformationFillMapper.selectPage(page, queryWrapper);
        return new PageResult<>(BeanUtils.toBean(supplierBasicInfoDoIPage.getRecords(), ProjectInformationFillRespVO.class), supplierBasicInfoDoIPage.getTotal());
    }


    public ProjectInformationFillRespVO getProjectInformationFillByBpmId(String bpmId, String processInstanceId) {
        if (StrUtil.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            bpmPermissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getApprovalDetails(bpmId));
        }
        return getApprovalDetails(bpmId);
    }

    private ProjectInformationFillRespVO getApprovalDetails(String bpmId) {
        ProjectInformationFillDO supplierBasicInfoDo = projectInformationFillMapper.selectOne(new LambdaQueryWrapper<ProjectInformationFillDO>().eq(ProjectInformationFillDO::getProcessInstanceId, bpmId));
        ProjectInformationFillRespVO vo = BeanUtils.toBean(supplierBasicInfoDo, ProjectInformationFillRespVO.class);
        List<ProjectProgressInfoDO> projectProgressInfos = projectProgressInfoMapper.selectList(new LambdaQueryWrapper<ProjectProgressInfoDO>()
                .eq(ProjectProgressInfoDO::getProjectInformationFillId, vo.getId())
        );
        vo.setProjectProgressList(projectProgressInfos);

        List<ProjectTechSystemFileDO> projectTechSystemFiles = projectTechSystemFileMapper.selectList(new LambdaQueryWrapper<ProjectTechSystemFileDO>()
                .eq(ProjectTechSystemFileDO::getProjectInformationFillId, vo.getId())
        );
        List<ProjectTechSystemFileRespVO> vos = BeanUtils.toBean(projectTechSystemFiles, ProjectTechSystemFileRespVO.class);
        vos.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getFileIds())) {
                item.setFileList(fileService.getFiles(item.getFileIds()));
            }
        });
        vo.setProjectTechSystemFileList(vos);

        List<AchievementReportDO> achievementReports = achievementReportMapper.selectList(new LambdaQueryWrapper<AchievementReportDO>()
                .eq(AchievementReportDO::getProjectInformationFillId, vo.getId())
        );
        vo.setAchievementReportList(achievementReports);

        List<ProjectAcceptanceDO> projectAcceptances = projectAcceptanceMapper.selectList(new LambdaQueryWrapper<ProjectAcceptanceDO>()
                .eq(ProjectAcceptanceDO::getProjectInformationFillId, vo.getId())
        );
        List<ProjectAcceptanceRespVO> acceptanceRespVOList = BeanUtils.toBean(projectAcceptances, ProjectAcceptanceRespVO.class);
        acceptanceRespVOList.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getContractResultAttachmentNameIds())) {
                item.setContractResultAttachmentNameList(fileService.getFiles(item.getContractResultAttachmentNameIds()));
            }
            if (ObjectUtils.isNotEmpty(item.getAcceptanceDocumentIds())) {
                item.setAcceptanceDocumentList(fileService.getFiles(item.getAcceptanceDocumentIds()));
            }
        });
        vo.setProjectAcceptanceList(acceptanceRespVOList);

        List<ProjectScheduleDO> projectSchedules = projectScheduleMapper.selectList(new LambdaQueryWrapper<ProjectScheduleDO>()
                .eq(ProjectScheduleDO::getProjectInformationFillId, vo.getId())
        );
        vo.setProjectScheduleList(projectSchedules);

        List<HazardousEngineeringManagementDO> hazardousEngineeringManagements = hazardousEngineeringManagementMapper.selectList(new LambdaQueryWrapper<HazardousEngineeringManagementDO>()
                .eq(HazardousEngineeringManagementDO::getProjectInformationFillId, vo.getId())
        );
        vo.setHazardousEngineeringManagementList(hazardousEngineeringManagements);

        List<SpecialEquipmentManagementDO> specialEquipmentManagements = specialEquipmentManagementMapper.selectList(new LambdaQueryWrapper<SpecialEquipmentManagementDO>()
                .eq(SpecialEquipmentManagementDO::getProjectInformationFillId, vo.getId())
        );
        vo.setSpecialEquipmentManagementList(specialEquipmentManagements);
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object submitForApproval(ProjectInformationFillSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<ProjectInformationFillDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ProjectInformationFillDO::getId, submitReqVO.getId());
            ProjectInformationFillDO existInfoFill = projectInformationFillMapper.selectOne(lambdaQueryWrapper);

            ProjectInformationFillDO infoFillVo = BeanUtils.toBean(submitReqVO, ProjectInformationFillDO.class);

            if (ObjectUtils.isEmpty(infoFillVo.getId())) {
                log.info("新增项目信息填报数据");
                infoFillVo.setUserId(SecurityFrameworkUtils.getLoginUserId());
                infoFillVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                infoFillVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                infoFillVo.setCreateTime(LocalDateTime.now());
                infoFillVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                projectInformationFillMapper.insert(infoFillVo);
                Long id = infoFillVo.getId();
                addOrEditBuildData(submitReqVO, id);
            } else {
                log.info("修改项目信息填报数据");
                infoFillVo.setUpdateTime(LocalDateTime.now());
                infoFillVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                infoFillVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                infoFillVo.setProcessInstanceId(null);

                projectInformationFillMapper.updateById(infoFillVo);
                deleteProjectInformationFillData(submitReqVO);
                addOrEditBuildData(submitReqVO, infoFillVo.getId());
            }

            log.info("开始提交项目信息填报流程，infoFillId={}", infoFillVo.getId());
            HashMap<String, Object> variables = new HashMap<>();
            // Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.XMBGL_ZLAQGL_XMXXTB.getType());
            reqDTO.setBusinessKey(String.valueOf(infoFillVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                    reqDTO);

            infoFillVo.setProcessInstanceId(processInstanceId);
            projectInformationFillMapper.updateById(infoFillVo);

            log.info("项目信息填报流程提交成功，resignId={}, processInstanceId={}", infoFillVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("项目信息填报流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void addOrEditBuildData(ProjectInformationFillSaveReqVO createReqVO, Long id) {
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectProgressList())) {
            List<ProjectProgressInfoDO> projectProgressList = createReqVO.getProjectProgressList();
            projectProgressList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            projectProgressInfoMapper.insert(createReqVO.getProjectProgressList());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectTechSystemFileList())) {
            List<ProjectTechSystemFileDO> projectTechSystemFileList = BeanUtils.toBean(createReqVO.getProjectTechSystemFileList(), ProjectTechSystemFileDO.class);
            projectTechSystemFileList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            projectTechSystemFileMapper.insert(projectTechSystemFileList);
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getAchievementReportList())) {

            List<AchievementReportDO> achievementReportList = createReqVO.getAchievementReportList();
            achievementReportList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            achievementReportMapper.insert(achievementReportList);
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectAcceptanceList())) {
            List<ProjectAcceptanceDO> projectAcceptanceList = BeanUtils.toBean(createReqVO.getProjectAcceptanceList(), ProjectAcceptanceDO.class);
            projectAcceptanceList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            projectAcceptanceMapper.insert(projectAcceptanceList);
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectScheduleList())) {
            List<ProjectScheduleDO> serviceProvidedList = createReqVO.getProjectScheduleList();
            serviceProvidedList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            projectScheduleMapper.insert(serviceProvidedList);
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getHazardousEngineeringManagementList())) {
            List<HazardousEngineeringManagementDO> hazardousEngineeringManagementList = createReqVO.getHazardousEngineeringManagementList();
            hazardousEngineeringManagementList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            hazardousEngineeringManagementMapper.insert(hazardousEngineeringManagementList);
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getSpecialEquipmentManagementList())) {
            List<SpecialEquipmentManagementDO> specialEquipmentManagementList = createReqVO.getSpecialEquipmentManagementList();
            specialEquipmentManagementList.forEach(item -> item.setProjectInformationFillId(id).setId(null));
            specialEquipmentManagementMapper.insert(specialEquipmentManagementList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteProjectInformationFillData(ProjectInformationFillSaveReqVO createReqVO) {
        projectProgressInfoMapper.delete(new LambdaQueryWrapper<ProjectProgressInfoDO>().in(ProjectProgressInfoDO::getProjectInformationFillId, createReqVO.getId()));
        projectTechSystemFileMapper.delete(new LambdaQueryWrapper<ProjectTechSystemFileDO>().in(ProjectTechSystemFileDO::getProjectInformationFillId, createReqVO.getId()));
        achievementReportMapper.delete(new LambdaQueryWrapper<AchievementReportDO>().in(AchievementReportDO::getProjectInformationFillId, createReqVO.getId()));
        projectAcceptanceMapper.delete(new LambdaQueryWrapper<ProjectAcceptanceDO>().in(ProjectAcceptanceDO::getProjectInformationFillId, createReqVO.getId()));
        projectScheduleMapper.delete(new LambdaQueryWrapper<ProjectScheduleDO>().in(ProjectScheduleDO::getProjectInformationFillId, createReqVO.getId()));
        hazardousEngineeringManagementMapper.delete(new LambdaQueryWrapper<HazardousEngineeringManagementDO>().in(HazardousEngineeringManagementDO::getProjectInformationFillId, createReqVO.getId()));
        specialEquipmentManagementMapper.delete(new LambdaQueryWrapper<SpecialEquipmentManagementDO>().in(SpecialEquipmentManagementDO::getProjectInformationFillId, createReqVO.getId()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, String processInstanceId) {
        ProjectInformationFillDO fillDO = projectInformationFillMapper.selectOne(new LambdaQueryWrapper<ProjectInformationFillDO>()
                .eq(ProjectInformationFillDO::getProcessInstanceId, processInstanceId));

        if (fillDO == null) {
            return;
        }
        fillDO.setProcessStatus(status);
        fillDO.setUpdateTime(LocalDateTime.now());
        projectInformationFillMapper.updateById(fillDO);
    }
}
