package cn.iocoder.yudao.module.person.service.jobTransfer;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.process.BpmProcessStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;
import cn.iocoder.yudao.module.person.dal.mysql.info.PersonInfoMapper;
import cn.iocoder.yudao.module.person.dal.mysql.jobTransfer.JobTransferMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.JOB_TRANSFER_NOT_EXISTS;

/**
 * 调岗管理 Service 实现类
 */
@Slf4j
@Service
@Validated
public class JobTransferServiceImpl implements JobTransferService {

    @Resource
    private JobTransferMapper jobTransferMapper;

    @Resource
    private PersonInfoMapper personInfoMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createJobTransfer(JobTransferSaveReqVO createReqVO) {
        // 插入
        JobTransferDO jobTransfer = BeanUtils.toBean(createReqVO, JobTransferDO.class);
        jobTransfer.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        jobTransfer.setUserId(SecurityFrameworkUtils.getLoginUserId());
        jobTransfer.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        jobTransfer.setCreateTime(LocalDateTime.now());
        jobTransfer.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        jobTransferMapper.insert(jobTransfer);
        // 返回
        return jobTransfer.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateJobTransfer(JobTransferSaveReqVO updateReqVO) {
        // 校验存在
        validateJobTransferExists(updateReqVO.getId());
        // 更新
        JobTransferDO updateObj = BeanUtils.toBean(updateReqVO, JobTransferDO.class);
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }
        jobTransferMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteJobTransfer(Long id) {
        // 校验存在
        validateJobTransferExists(id);
        // 删除
        jobTransferMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteJobTransferListByIds(List<Long> ids) {
        // 删除
        jobTransferMapper.deleteByIds(ids);
    }


    private void validateJobTransferExists(Long id) {
        if (jobTransferMapper.selectById(id) == null) {
            throw exception(JOB_TRANSFER_NOT_EXISTS);
        }
    }

    /**
     * 获得调岗管理
     *
     * @param id                编号
     * @param processInstanceId
     * @return 调岗管理
     */
    @Override
    public JobTransferDO getJobTransfer(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getJobTransferRespVO(id));
        }
        return getJobTransferRespVO(id);
    }

    public JobTransferDO getJobTransferRespVO(Long id) {
        return jobTransferMapper.selectById(id);
    }

    @Override
    public PageResult<JobTransferDO> getJobTransferPage(JobTransferPageReqVO pageReqVO) {
        return jobTransferMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId) {
        JobTransferDO jobTransferDO = jobTransferMapper.selectOne(new LambdaQueryWrapper<JobTransferDO>()
                .eq(JobTransferDO::getProcessInstanceId, processInstanceId));

        if (jobTransferDO == null) {
            return;
        }

        jobTransferDO.setProcessStatus(status);
        jobTransferDO.setUpdateTime(LocalDateTime.now());
        jobTransferDO.setProcessEndTime(LocalDate.now());
        jobTransferMapper.updateById(jobTransferDO);

        if ("审批通过".equals(status)) {
            // updatePersonDepartment(jobTransferDO);
        }
    }

    private void updatePersonDepartment(JobTransferDO jobTransferDO) {
        PersonInfoDO personInfoDO = personInfoMapper.selectById(jobTransferDO.getUserId());
        if (personInfoDO != null) {
            personInfoDO.setDeptId(jobTransferDO.getDeptId());
            personInfoDO.setJobTitle(jobTransferDO.getTransferCategory());
            personInfoDO.setUpdateTime(LocalDateTime.now());
            personInfoMapper.updateById(personInfoDO);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, JobTransferSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<JobTransferDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(JobTransferDO::getId, submitReqVO.getId());
            JobTransferDO existJobTransfer = jobTransferMapper.selectOne(lambdaQueryWrapper);

            JobTransferDO jobTransferVo = BeanUtils.toBean(submitReqVO, JobTransferDO.class);

            if (existJobTransfer == null) {
                log.info("新增调岗管理数据");
                jobTransferVo.setUserId(loginUser.getId());
                jobTransferVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                jobTransferVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                jobTransferVo.setCreateTime(LocalDateTime.now());
                jobTransferVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                jobTransferMapper.insert(jobTransferVo);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existJobTransfer.getProcessStatus())) {
                    return CommonResult.error("该调岗申请正在审批中，请勿重复提交");
                }

                log.info("修改调岗管理数据");
                jobTransferVo.setUpdateTime(LocalDateTime.now());
                jobTransferVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                jobTransferVo.setCreator(existJobTransfer.getCreator());
                jobTransferVo.setUserId(existJobTransfer.getUserId());
                jobTransferVo.setDeptId(existJobTransfer.getDeptId());
                jobTransferVo.setCreateTime(existJobTransfer.getCreateTime());
                jobTransferVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                jobTransferVo.setProcessInstanceId(null);

                jobTransferMapper.updateById(jobTransferVo);
            }

            log.info("开始提交调岗管理审批流程，jobTransferId={}", jobTransferVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("transferType", jobTransferVo.getTransferType());
            if ("内调".equals(jobTransferVo.getTransferType())) {
                // 调出项目部（站、室）
                variables.put("deptId", submitReqVO.getTransferOutProjectDepartment());
            } else {
                // 调出部门
                variables.put("deptId", submitReqVO.getTransferOutDepartment());
            }

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            // 根据调岗类型选择对应的流程定义Key
            String processKey = "内调".equals(jobTransferVo.getTransferType())
                    ? BpmTableTypeEnum.GWGLND.getType()
                    : BpmTableTypeEnum.GWGLWD.getType();
            reqDTO.setProcessDefinitionKey(processKey);
            reqDTO.setBusinessKey(String.valueOf(jobTransferVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            jobTransferVo.setProcessInstanceId(processInstanceId);
            jobTransferMapper.updateById(jobTransferVo);

            log.info("调岗管理审批流程提交成功，jobTransferId={}, processInstanceId={}", jobTransferVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("调岗管理审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
