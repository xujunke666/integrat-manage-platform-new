package cn.iocoder.yudao.module.person.service.resign;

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
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignRespVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.person.dal.mysql.info.PersonInfoMapper;
import cn.iocoder.yudao.module.person.dal.mysql.resign.ResignMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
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
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.RESIGN_NOT_EXISTS;

/**
 * 离职审批 Service 实现类
 */
@Slf4j
@Service
@Validated
public class ResignServiceImpl implements ResignService {

    @Resource
    private FileService fileService;

    @Resource
    private ResignMapper resignMapper;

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
    public Long createResign(ResignSaveReqVO createReqVO) {
        // 插入
        ResignDO resign = BeanUtils.toBean(createReqVO, ResignDO.class);
        resign.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        resign.setUserId(SecurityFrameworkUtils.getLoginUserId());
        resign.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        resign.setCreateTime(LocalDateTime.now());
        resign.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        resignMapper.insert(resign);
        // 返回
        return resign.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateResign(ResignSaveReqVO updateReqVO) {
        // 校验存在
        validateResignExists(updateReqVO.getId());
        // 更新
        ResignDO updateObj = BeanUtils.toBean(updateReqVO, ResignDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }
        resignMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteResign(Long id) {
        // 校验存在
        validateResignExists(id);
        // 删除
        resignMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteResignListByIds(List<Long> ids) {
        // 删除
        resignMapper.deleteByIds(ids);
    }


    private void validateResignExists(Long id) {
        if (resignMapper.selectById(id) == null) {
            throw exception(RESIGN_NOT_EXISTS);
        }
    }

    /**
     * 获得离职审批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 离职审批
     */
    @Override
    public ResignRespVO getResign(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getResignRespVo(id));
        }
        return getResignRespVo(id);
    }

    public ResignRespVO getResignRespVo(Long id) {
        ResignDO resignDO = resignMapper.selectById(id);
        ResignRespVO bean = BeanUtils.toBean(resignDO, ResignRespVO.class);
        // 拼接附件
        bean.setResignReportList(fileService.getFiles(JSON.parseArray(resignDO.getResignReportIds())));
        return bean;
    }

    @Override
    public PageResult<ResignDO> getResignPage(ResignPageReqVO pageReqVO) {
        return resignMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getApplicantDept()));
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
        ResignDO resignDO = resignMapper.selectOne(new LambdaQueryWrapper<ResignDO>()
                .eq(ResignDO::getProcessInstanceId, processInstanceId));

        if (resignDO == null) {
            return;
        }

        resignDO.setProcessStatus(status);
        resignDO.setUpdateTime(LocalDateTime.now());
        resignDO.setProcessEndTime(LocalDate.now());
        resignMapper.updateById(resignDO);

        if ("审批通过".equals(status)) {
            // updatePersonStatusToResigned(resignDO);
        }
    }

    private void updatePersonStatusToResigned(ResignDO resignDO) {
        PersonInfoDO personInfoDO = personInfoMapper.selectById(resignDO.getUserId());
        if (personInfoDO != null) {
            personInfoDO.setDeleted(true);
            personInfoDO.setUpdateTime(LocalDateTime.now());
            personInfoMapper.updateById(personInfoDO);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, ResignSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<ResignDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ResignDO::getId, submitReqVO.getId());
            ResignDO existResign = resignMapper.selectOne(lambdaQueryWrapper);

            ResignDO resignVo = BeanUtils.toBean(submitReqVO, ResignDO.class);

            if (existResign == null) {
                log.info("新增离职审批数据");
                resignVo.setUserId(loginUser.getId());
                resignVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                resignVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                resignVo.setCreateTime(LocalDateTime.now());
                resignVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                resignMapper.insert(resignVo);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existResign.getProcessStatus())) {
                    return CommonResult.error("该离职申请正在审批中，请勿重复提交");
                }

                log.info("修改离职审批数据");
                resignVo.setUpdateTime(LocalDateTime.now());
                resignVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                resignVo.setCreator(existResign.getCreator());
                resignVo.setUserId(existResign.getUserId());
                resignVo.setDeptId(existResign.getDeptId());
                resignVo.setCreateTime(existResign.getCreateTime());
                resignVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                resignVo.setProcessInstanceId(null);

                resignMapper.updateById(resignVo);
            }

            log.info("开始提交离职审批流程，resignId={}", resignVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", submitReqVO.getApplicantDept());
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.LZGL.getType());
            reqDTO.setBusinessKey(String.valueOf(resignVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            resignVo.setProcessInstanceId(processInstanceId);
            resignMapper.updateById(resignVo);

            log.info("离职审批流程提交成功，resignId={}, processInstanceId={}", resignVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("离职审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
