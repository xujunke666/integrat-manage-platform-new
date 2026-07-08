package cn.iocoder.yudao.module.person.service.approval;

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
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalRespVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.mysql.approval.ApprovalMapper;
import cn.iocoder.yudao.module.person.dal.mysql.info.PersonInfoMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.APPROVAL_NOT_EXISTS;

/**
 * 聘用报批 Service 实现类
 */
@Slf4j
@Service
@Validated
public class ApprovalServiceImpl implements ApprovalService {

    @Resource
    private FileService fileService;

    @Resource
    private ApprovalMapper approvalMapper;

    @Resource
    private PersonInfoMapper personInfoMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createApproval(ApprovalSaveReqVO createReqVO) {
        // 插入
        ApprovalDO approval = BeanUtils.toBean(createReqVO, ApprovalDO.class);
        approval.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        approval.setUserId(SecurityFrameworkUtils.getLoginUserId());
        approval.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        approval.setCreateTime(LocalDateTime.now());
        approval.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        approvalMapper.insert(approval);

        // 返回
        return approval.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateApproval(ApprovalSaveReqVO updateReqVO) {
        // 校验存在
        validateApprovalExists(updateReqVO.getId());
        // 更新
        ApprovalDO updateObj = BeanUtils.toBean(updateReqVO, ApprovalDO.class);
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }
        updateObj.setUpdateTime(LocalDateTime.now());
        approvalMapper.updateById(updateObj);
    }

    @Override
    public void deleteApproval(Long id) {
        // 校验存在
        validateApprovalExists(id);
        // 删除
        approvalMapper.deleteById(id);
    }

    @Override
    public void deleteApprovalListByIds(List<Long> ids) {
        // 删除
        approvalMapper.deleteByIds(ids);
    }


    private void validateApprovalExists(Long id) {
        if (approvalMapper.selectById(id) == null) {
            throw exception(APPROVAL_NOT_EXISTS);
        }
    }

    /**
     * 获得聘用报批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 聘用报批
     */
    @Override
    public ApprovalRespVO getApproval(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getApprovalRespVo(id));
        }
        return getApprovalRespVo(id);
    }

    public ApprovalRespVO getApprovalRespVo(Long id) {
        ApprovalDO approvalDO = approvalMapper.selectById(id);
        ApprovalRespVO bean = BeanUtils.toBean(approvalDO, ApprovalRespVO.class);
        if (ObjectUtils.isNotEmpty(bean)) {
            // 拼接附件
            bean.setResumeAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getResumeAttachmentIds())));
            bean.setEmployeeResumeList(fileService.getFiles(JSON.parseArray(approvalDO.getEmployeeResumeIds())));
            bean.setIdCardAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getIdCardAttachmentIds())));
            bean.setGraduationCertificateAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getGraduationCertificateAttachmentIds())));
            bean.setDegreeCertificateAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getDegreeCertificateAttachmentIds())));
            bean.setTitleCertificateAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getTitleCertificateAttachmentIds())));
            bean.setProfessionalQualificationAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getProfessionalQualificationAttachmentIds())));
            bean.setPhotoAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getPhotoAttachmentIds())));
            bean.setCcbCardAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getCcbCardAttachmentIds())));
            bean.setOtherAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getOtherAttachmentIds())));
            bean.setCheckupAttachmentList(fileService.getFiles(JSON.parseArray(approvalDO.getCheckupAttachmentIds())));
        }
        return bean;
    }

    @Override
    public PageResult<ApprovalDO> getApprovalPage(ApprovalPageReqVO pageReqVO) {
        return approvalMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getApplicantUnit()));
    }

    /**
     * 获得部门条件：查询指定部门的子部门编号们，包括自身
     *
     * @param deptId 部门编号
     * @return 部门编号集合
     */
    private Set<Long> getDeptCondition(String deptId) {
        if (StringUtils.isEmpty(deptId)) {
            return Collections.emptySet();
        }
        Long changeDeptId = Long.valueOf(deptId);
        Set<Long> deptIds = convertSet(deptService.getChildDeptList(changeDeptId), DeptDO::getId);
        deptIds.add(changeDeptId); // 包括自身
        return deptIds;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId) {
        ApprovalDO approvalDO = approvalMapper.selectOne(new LambdaQueryWrapper<ApprovalDO>()
                .eq(ApprovalDO::getProcessInstanceId, processInstanceId));

        if (approvalDO == null) {
            return;
        }

        approvalDO.setProcessStatus(status);
        approvalDO.setUpdateTime(LocalDateTime.now());
        approvalDO.setProcessEndTime(LocalDate.now());
        approvalMapper.updateById(approvalDO);

        if ("审批通过".equals(status)) {
            // addPersonInfo(approvalDO);
        }
    }

    private void addPersonInfo(ApprovalDO approvalDO) {
        PersonInfoDO personInfoDO = new PersonInfoDO();
        personInfoDO.setName(approvalDO.getName());
        personInfoDO.setSex("男".equals(approvalDO.getGender()) ? 1 : 2);
        personInfoDO.setIdCard(approvalDO.getIdNumber());
//        personInfoDO.setGraduationSchool(approvalDO.getGraduationSchool());
//        personInfoDO.setEducationBackground(approvalDO.getEducationBackground());
//        personInfoDO.setMajor(approvalDO.getMajor());
        personInfoDO.setDeptId(approvalDO.getDeptId());
        personInfoDO.setDeleted(false);
        personInfoDO.setCreateTime(LocalDateTime.now());
        personInfoDO.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        personInfoMapper.insert(personInfoDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, ApprovalSaveReqVO submitReqVO) {
        try {
            // 1. 查询业务表是否存在记录
            LambdaQueryWrapper<ApprovalDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ApprovalDO::getId, submitReqVO.getId());
            ApprovalDO existApproval = approvalMapper.selectOne(lambdaQueryWrapper);

            ApprovalDO approvalVo = BeanUtils.toBean(submitReqVO, ApprovalDO.class);

            if (existApproval == null) {
                // 2. 新增数据
                log.info("新增聘用报批数据");
                approvalVo.setUserId(loginUser.getId());
                approvalVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                approvalVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                approvalVo.setCreateTime(LocalDateTime.now());
                approvalVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                approvalMapper.insert(approvalVo);
            } else {
                // 3. 更新数据 - 检查是否已有进行中的流程
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existApproval.getProcessStatus())) {
                    return CommonResult.error("该聘用报批正在审批中，请勿重复提交");
                }

                log.info("修改聘用报批数据");
                approvalVo.setUpdateTime(LocalDateTime.now());
                approvalVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                // 保留创建人信息，不覆盖
                approvalVo.setCreator(existApproval.getCreator());
                approvalVo.setUserId(existApproval.getUserId());
                approvalVo.setDeptId(existApproval.getDeptId());
                approvalVo.setCreateTime(existApproval.getCreateTime());
                // 重置审批状态
                approvalVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                // 清空旧流程ID
                approvalVo.setProcessInstanceId(null);

                approvalMapper.updateById(approvalVo);
            }

            // 4. 调用 BPM 引擎发起审批
            log.info("开始提交聘用报批审批流程，approvalId={}", approvalVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", submitReqVO.getApplicantUnit());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.PYPB.getType());
            reqDTO.setBusinessKey(String.valueOf(approvalVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            // 5. 将流程ID保存到业务表
            approvalVo.setProcessInstanceId(processInstanceId);
            approvalMapper.updateById(approvalVo);

            log.info("聘用报批审批流程提交成功，approvalId={}, processInstanceId={}", approvalVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("聘用报批审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
