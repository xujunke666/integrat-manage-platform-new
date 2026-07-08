package cn.iocoder.yudao.module.person.service.check;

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
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.check.CheckDO;
import cn.iocoder.yudao.module.person.dal.mysql.check.CheckMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.CHECK_NOT_EXISTS;

/**
 * 试用期考核 Service 实现类
 */
@Slf4j
@Service
@Validated
public class CheckServiceImpl implements CheckService {

    @Resource
    private CheckMapper checkMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCheck(CheckSaveReqVO createReqVO) {
        // 插入
        CheckDO check = BeanUtils.toBean(createReqVO, CheckDO.class);
        check.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        check.setUserId(SecurityFrameworkUtils.getLoginUserId());
        check.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        check.setCreateTime(LocalDateTime.now());
        check.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        checkMapper.insert(check);

        // 返回
        return check.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCheck(CheckSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckExists(updateReqVO.getId());
        // 更新
        CheckDO updateObj = BeanUtils.toBean(updateReqVO, CheckDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus("待提交");
        }
        checkMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCheck(Long id) {
        // 校验存在
        validateCheckExists(id);
        // 删除
        checkMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCheckListByIds(List<Long> ids) {
        // 删除
        checkMapper.deleteByIds(ids);
    }


    private void validateCheckExists(Long id) {
        if (checkMapper.selectById(id) == null) {
            throw exception(CHECK_NOT_EXISTS);
        }
    }

    /**
     * 获得试用期考核
     *
     * @param id                编号
     * @param processInstanceId
     * @return 试用期考核
     */
    @Override
    public CheckDO getCheck(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getCheckRespVO(id));
        }
        return getCheckRespVO(id);
    }

    public CheckDO getCheckRespVO(Long id) {
        return checkMapper.selectById(id);
    }

    @Override
    public PageResult<CheckDO> getCheckPage(CheckPageReqVO pageReqVO) {
        return checkMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getEmployOrgan()));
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
        CheckDO checkDO = checkMapper.selectOne(new LambdaQueryWrapper<CheckDO>()
                .eq(CheckDO::getProcessInstanceId, processInstanceId));

        if (checkDO == null) {
            return;
        }

        checkDO.setProcessStatus(status);
        checkDO.setUpdateTime(LocalDateTime.now());
        checkMapper.updateById(checkDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, CheckSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<CheckDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(CheckDO::getId, submitReqVO.getId());
            CheckDO existCheck = checkMapper.selectOne(lambdaQueryWrapper);

            CheckDO checkVo = BeanUtils.toBean(submitReqVO, CheckDO.class);

            if (existCheck == null) {
                log.info("新增试用期考核数据");
                checkVo.setUserId(loginUser.getId());
                checkVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                checkVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                checkVo.setCreateTime(LocalDateTime.now());
                checkVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                checkMapper.insert(checkVo);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existCheck.getProcessStatus())) {
                    return CommonResult.error("该试用期考核申请正在审批中，请勿重复提交");
                }

                log.info("修改试用期考核数据");
                checkVo.setUpdateTime(LocalDateTime.now());
                checkVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                checkVo.setCreator(existCheck.getCreator());
                checkVo.setUserId(existCheck.getUserId());
                checkVo.setDeptId(existCheck.getDeptId());
                checkVo.setCreateTime(existCheck.getCreateTime());
                checkVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                checkVo.setProcessInstanceId(null);

                checkMapper.updateById(checkVo);
            }

            log.info("开始提交试用期考核审批流程，checkId={}", checkVo.getId());
            HashMap<String, Object> variables = new HashMap<>();
            variables.put("deptId", submitReqVO.getEmployOrgan());
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.SYQKH.getType());
            reqDTO.setBusinessKey(String.valueOf(checkVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            checkVo.setProcessInstanceId(processInstanceId);
            checkMapper.updateById(checkVo);

            log.info("试用期考核审批流程提交成功，checkId={}, processInstanceId={}", checkVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("试用期考核审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
