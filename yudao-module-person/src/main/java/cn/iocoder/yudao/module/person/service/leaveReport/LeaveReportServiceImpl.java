package cn.iocoder.yudao.module.person.service.leaveReport;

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
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportDataRespVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportRespVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDataDO;
import cn.iocoder.yudao.module.person.dal.mysql.leaveReport.LeaveReportDataMapper;
import cn.iocoder.yudao.module.person.dal.mysql.leaveReport.LeaveReportMapper;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.LEAVE_REPORT_NOT_EXISTS;

/**
 * 请假报告 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class LeaveReportServiceImpl implements LeaveReportService {

    @Resource
    private LeaveReportMapper leaveReportMapper;

    @Resource
    private LeaveReportDataMapper leaveReportDataMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createLeaveReport(LeaveReportSaveReqVO createReqVO) {
        // 插入
        LeaveReportDO leaveReport = BeanUtils.toBean(createReqVO, LeaveReportDO.class);
        leaveReport.setProcessStatus(BpmProcessStatusEnum.PENDING.getStatus());
        leaveReport.setUserId(SecurityFrameworkUtils.getLoginUserId());
        leaveReport.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        leaveReport.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        leaveReport.setCreateTime(LocalDateTime.now());
        leaveReportMapper.insert(leaveReport);
        if (ObjectUtils.isNotEmpty(createReqVO.getReportDataList())) {
            List<LeaveReportDataDO> leaveReportDataDOList = BeanUtils.toBean(createReqVO.getReportDataList(), LeaveReportDataDO.class);
            leaveReportDataDOList.forEach(item -> item.setPersonLeaveReportId(leaveReport.getId()));
            leaveReportDataMapper.insertBatch(leaveReportDataDOList);
        }
        // 返回
        return leaveReport.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateLeaveReport(LeaveReportSaveReqVO updateReqVO) {
        // 校验存在
        validateLeaveReportExists(updateReqVO.getId());
        // 更新
        LeaveReportDO updateObj = BeanUtils.toBean(updateReqVO, LeaveReportDO.class);
        leaveReportMapper.updateById(updateObj);
        // 先全删掉，再重新添加

        leaveReportDataMapper.delete(new LambdaQueryWrapper<LeaveReportDataDO>()
                .eq(LeaveReportDataDO::getPersonLeaveReportId, updateObj.getId()));
        if (ObjectUtils.isNotEmpty(updateReqVO.getReportDataList())) {
            List<LeaveReportDataDO> leaveReportDataDOList = BeanUtils.toBean(updateReqVO.getReportDataList(), LeaveReportDataDO.class);
            leaveReportDataDOList.forEach(item -> item.setPersonLeaveReportId(updateObj.getId()));
            leaveReportDataMapper.insertBatch(leaveReportDataDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteLeaveReport(Integer id) {
        // 校验存在
        validateLeaveReportExists(id);
        // 删除
        leaveReportMapper.deleteById(id);
        leaveReportDataMapper.delete(new LambdaQueryWrapper<LeaveReportDataDO>()
                .eq(LeaveReportDataDO::getPersonLeaveReportId, id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteLeaveReportListByIds(List<Integer> ids) {
        // 删除
        leaveReportMapper.deleteByIds(ids);
        leaveReportDataMapper.deleteBatch(LeaveReportDataDO::getPersonLeaveReportId, ids);
    }


    private void validateLeaveReportExists(Integer id) {
        if (leaveReportMapper.selectById(id) == null) {
            throw exception(LEAVE_REPORT_NOT_EXISTS);
        }
    }

    /**
     * 获得请假报告
     *
     * @param id                编号
     * @param processInstanceId
     * @return 请假报告
     */
    @Override
    public LeaveReportRespVO getLeaveReport(Integer id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getLeaveReportRespVO(id));
        }
        return getLeaveReportRespVO(id);
    }

    public LeaveReportRespVO getLeaveReportRespVO(Integer id) {
        LeaveReportDO leaveReportDO = leaveReportMapper.selectById(id);
        LeaveReportRespVO bean = BeanUtils.toBean(leaveReportDO, LeaveReportRespVO.class);
        List<LeaveReportDataDO> leaveReportDataList = leaveReportDataMapper.selectList(LeaveReportDataDO::getPersonLeaveReportId, bean.getId());
        bean.setReportDataList(BeanUtils.toBean(leaveReportDataList, LeaveReportDataRespVO.class));
        return bean;
    }

    @Override
    public PageResult<LeaveReportDO> getLeaveReportPage(LeaveReportPageReqVO pageReqVO) {
        return leaveReportMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
    }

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
    public CommonResult<String> submitForApproval(LoginUser loginUser, LeaveReportSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<LeaveReportDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(LeaveReportDO::getId, submitReqVO.getId());
            LeaveReportDO existLeaveReport = leaveReportMapper.selectOne(lambdaQueryWrapper);

            LeaveReportDO leaveReportVo = BeanUtils.toBean(submitReqVO, LeaveReportDO.class);

            if (existLeaveReport == null) {
                log.info("新增请假管理审批数据");
                leaveReportVo.setUserId(loginUser.getId());
                leaveReportVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                leaveReportVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                leaveReportVo.setCreateTime(LocalDateTime.now());
                leaveReportVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                leaveReportMapper.insert(leaveReportVo);
                if (ObjectUtils.isNotEmpty(submitReqVO.getReportDataList())) {
                    List<LeaveReportDataDO> leaveReportDataDOList = BeanUtils.toBean(submitReqVO.getReportDataList(), LeaveReportDataDO.class);
                    leaveReportDataDOList.forEach(item -> item.setPersonLeaveReportId(leaveReportVo.getId()));
                    leaveReportDataMapper.insertBatch(leaveReportDataDOList);
                }
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existLeaveReport.getProcessStatus())) {
                    return CommonResult.error("该请假管理审批申请正在审批中，请勿重复提交");
                }

                log.info("修改请假管理审批数据");
                leaveReportVo.setUpdateTime(LocalDateTime.now());
                leaveReportVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                leaveReportVo.setCreator(existLeaveReport.getCreator());
                leaveReportVo.setUserId(SecurityFrameworkUtils.getLoginUserId());
                leaveReportVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                leaveReportVo.setCreateTime(existLeaveReport.getCreateTime());
                leaveReportVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                leaveReportVo.setProcessInstanceId(null);

                leaveReportMapper.updateById(leaveReportVo);
                if (ObjectUtils.isNotEmpty(submitReqVO.getReportDataList())) {
                    leaveReportDataMapper.delete(new LambdaQueryWrapper<LeaveReportDataDO>()
                            .eq(LeaveReportDataDO::getPersonLeaveReportId, leaveReportVo.getId())
                    );
                    List<LeaveReportDataDO> leaveReportDataDOList = BeanUtils.toBean(submitReqVO.getReportDataList(), LeaveReportDataDO.class);
                    leaveReportDataDOList.forEach(item -> item.setPersonLeaveReportId(leaveReportVo.getId()));
                    leaveReportDataMapper.insertBatch(leaveReportDataDOList);
                }
            }

            log.info("开始提交请假管理审批流程，LeaveReportId={}", leaveReportVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());
            // 添加请假类型的状态
            variables.put("leaveReportType", submitReqVO.getLeaveReportType());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.QJGL.getType());
            reqDTO.setBusinessKey(String.valueOf(leaveReportVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            leaveReportVo.setProcessInstanceId(processInstanceId);
            leaveReportMapper.updateById(leaveReportVo);

            log.info("请假管理审批流程提交成功，LeaveReportId={}, processInstanceId={}", leaveReportVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("请假管理审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId) {
        LeaveReportDO leaveReportDO = leaveReportMapper.selectOne(new LambdaQueryWrapper<LeaveReportDO>()
                .eq(LeaveReportDO::getProcessInstanceId, processInstanceId));

        if (leaveReportDO == null) {
            return;
        }

        leaveReportDO.setProcessStatus(status);
        leaveReportDO.setUpdateTime(LocalDateTime.now());
        leaveReportMapper.updateById(leaveReportDO);
    }
}
