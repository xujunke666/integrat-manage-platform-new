package cn.iocoder.yudao.module.contract.service.tenderInfo;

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
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.tenderInfo.TenderInfoMapper;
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
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.VEHICLE_TENDER_INFO_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.TBXM;

/**
 * 招标/采购项目信息 Service 实现类
 */
@Service
@Validated
@Slf4j
public class TenderInfoServiceImpl implements TenderInfoService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private TenderInfoMapper vehicleTenderInfoMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createVehicleTenderInfo(TenderInfoSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.TBXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);
        // 插入
        TenderInfoDO vehicleTenderInfo = BeanUtils.toBean(createReqVO, TenderInfoDO.class);
        vehicleTenderInfo.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        // 只设置时分秒为0
        if (createReqVO.getCreateTime() != null) {
            vehicleTenderInfo.setCreateTime(LocalDateTime.parse(createReqVO.getCreateTime() + "T00:00:00"));
        } else {
            vehicleTenderInfo.setCreateTime(LocalDateTime.now());
        }
        vehicleTenderInfo.setUpdateTime(LocalDateTime.now());
        vehicleTenderInfo.setUserId(SecurityFrameworkUtils.getLoginUserId());
        vehicleTenderInfoMapper.insert(vehicleTenderInfo);

        saveProjectPurchaseData(createReqVO, projectNumber);
        // 返回
        return vehicleTenderInfo.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateVehicleTenderInfo(TenderInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateVehicleTenderInfoExists(updateReqVO.getId());
        // 更新
        TenderInfoDO updateObj = BeanUtils.toBean(updateReqVO, TenderInfoDO.class);
        vehicleTenderInfoMapper.updateById(updateObj);
        editProjectPurchaseData(updateReqVO);

    }

    @Override
    public void deleteVehicleTenderInfo(Long id) {
        // 校验存在
        validateVehicleTenderInfoExists(id);
        // 删除
        vehicleTenderInfoMapper.deleteById(id);
    }

    @Override
    public void deleteVehicleTenderInfoListByIds(List<Long> ids) {
        // 删除
        vehicleTenderInfoMapper.deleteByIds(ids);
    }


    private void validateVehicleTenderInfoExists(Long id) {
        if (vehicleTenderInfoMapper.selectById(id) == null) {
            throw exception(VEHICLE_TENDER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public TenderInfoDO getVehicleTenderInfo(Long id) {
        return vehicleTenderInfoMapper.selectById(id);
    }

    @Override
    public PageResult<TenderInfoDO> getVehicleTenderInfoPage(TenderInfoPageReqVO pageReqVO) {
        return vehicleTenderInfoMapper.selectPage(pageReqVO);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(TenderInfoSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder().projectType(TBXM.getDesc()).projectNumber(projectNumber).projectName(createReqVO.getProjectName())
                .processStatus(ProcessStatusEnum.getByCode(1).getDesc()).build();
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderId())) {
            projectPurchaseDo.setProjectLeaderId(createReqVO.getProjectLeaderId());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderName())) {
            projectPurchaseDo.setProjectLeaderName(createReqVO.getProjectLeaderName());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getControlPriceWan())) {
            projectPurchaseDo.setProjectAmount(createReqVO.getControlPriceWan().toString());
        }
        projectPurchaseDo.setUserId(SecurityFrameworkUtils.getLoginUserId());
        projectPurchaseDo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        projectPurchaseDo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseDo.setCreateTime(LocalDateTime.now());
        projectPurchaseDo.setTenderNumber(StringUtils.isNotEmpty(createReqVO.getTenderNumber()) ? createReqVO.getTenderNumber() : "");
        // 插入项目汇总信息
        projectPurchaseMapper.insert(projectPurchaseDo);
    }

    @Transactional(rollbackFor = Exception.class)
    public void editProjectPurchaseData(TenderInfoSaveReqVO updateReqVO) {
        ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                .eq(ProjectPurchaseDO::getProjectNumber, updateReqVO.getProjectNumber())
        );
        if (StringUtils.isNotEmpty(updateReqVO.getTenderNumber())) {
            projectPurchaseDo.setTenderNumber(updateReqVO.getTenderNumber());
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
        if (ObjectUtils.isNotEmpty(updateReqVO.getControlPriceWan())) {
            projectPurchaseDo.setProjectAmount(updateReqVO.getControlPriceWan().toString());
        }
        projectPurchaseDo.setUpdateTime(LocalDateTime.now());
        projectPurchaseDo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseMapper.updateById(projectPurchaseDo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitVehicleTenderInfoForApproval(LoginUser loginUser, TenderInfoSaveReqVO vehicleTenderInfoVo) {
        TenderInfoDO bean;
        String projectNumber = ProjectNumPrefixConstants.TBXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(vehicleTenderInfoVo.getId())) {
                bean = BeanUtils.toBean(vehicleTenderInfoVo, TenderInfoDO.class);
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                bean.setProjectNumber(projectNumber);
                // 处理 createTime
                if (vehicleTenderInfoVo.getCreateTime() != null) {
                    bean.setCreateTime(LocalDateTime.parse(vehicleTenderInfoVo.getCreateTime() + "T00:00:00"));
                } else {
                    bean.setCreateTime(LocalDateTime.now());
                }
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                vehicleTenderInfoMapper.insert(bean);
            } else {
                // 查询原有数据，保留 createTime
                TenderInfoDO existingData = vehicleTenderInfoMapper.selectById(vehicleTenderInfoVo.getId());
                bean = BeanUtils.toBean(vehicleTenderInfoVo, TenderInfoDO.class);
                // 保留原有的 createTime 不变
                if (existingData != null) {
                    bean.setCreateTime(existingData.getCreateTime());
                }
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
            reqDTO.setProcessDefinitionKey(TBXM.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            vehicleTenderInfoMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getProjectNumber, bean.getProjectNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(TBXM.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(vehicleTenderInfoVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .tenderNumber(StringUtils.isNotEmpty(bean.getTenderNumber()) ? bean.getTenderNumber() : "")
                    .processInstanceId(processInstanceId)
                    .build();

            if (ObjectUtils.isNotEmpty(vehicleTenderInfoVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(vehicleTenderInfoVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(vehicleTenderInfoVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(vehicleTenderInfoVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(vehicleTenderInfoVo.getControlPriceWan())) {
                projectPurchaseDo.setProjectAmount(vehicleTenderInfoVo.getControlPriceWan().toString());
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

    /**
     * 统一的状态和表单数据更新方法
     *
     * @param status 审批状态（审批中、审批通过、审批不通过、已取消等）
     * @param formData 表单数据（可为null）
     * @param processInstanceId 流程实例ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, String processInstanceId) {
        log.info("updateStatusAndFormData 开始执行：processInstanceId={}, status={}", processInstanceId, status);

        TenderInfoDO vehicleTenderInfoDo = vehicleTenderInfoMapper.selectOne(new LambdaQueryWrapper<TenderInfoDO>()
                .eq(TenderInfoDO::getProcessInstanceId, processInstanceId).eq(TenderInfoDO::getDeleted, "0"));

        if (ObjUtil.isEmpty(vehicleTenderInfoDo)) {
            log.warn("VehicleTenderInfoDo is null, processInstanceId={}", processInstanceId);
            return;
        }

        vehicleTenderInfoDo.setProcessStatus(status);
        vehicleTenderInfoDo.setUpdateTime(LocalDateTime.now());

        int vehicleTenderInfoResult = vehicleTenderInfoMapper.updateById(vehicleTenderInfoDo);
        log.info("vehicleTenderInfo 更新结果：result={}", vehicleTenderInfoResult);

        if (vehicleTenderInfoResult <= 0) {
            log.error("vehicleTenderInfo 更新失败，processInstanceId={}, status={}", processInstanceId, status);
            throw new RuntimeException("后端vehicleTenderInfo表单更新状态出错");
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
