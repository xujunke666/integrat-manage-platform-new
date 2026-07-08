package cn.iocoder.yudao.module.person.service.salaryChange;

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
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.PersonOnJobSalaryChangeDetail;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;
import cn.iocoder.yudao.module.person.dal.mysql.salaryChange.PersonOnJobSalaryChangeDetailMapper;
import cn.iocoder.yudao.module.person.dal.mysql.salaryChange.SalaryChangeMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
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
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.SALARY_CHANGE_NOT_EXISTS;

/**
 * 在职职工工资变更 Service 实现类
 */
@Slf4j
@Service
@Validated
public class SalaryChangeServiceImpl implements SalaryChangeService {

    @Resource
    private PersonOnJobSalaryChangeDetailMapper detailMapper;

    @Resource
    private SalaryChangeMapper salaryChangeMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSalaryChange(SalaryChangeSaveReqVO createReqVO) {
        // 插入
        SalaryChangeDO salaryChange = BeanUtils.toBean(createReqVO, SalaryChangeDO.class);
        if (StringUtils.isNotEmpty(createReqVO.getYearMonth())) {
            String[] split = createReqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            salaryChange.setYearMonth(searchParam);
        }
        salaryChange.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        salaryChange.setUserId(SecurityFrameworkUtils.getLoginUserId());
        salaryChange.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        salaryChange.setCreateTime(LocalDateTime.now());
        salaryChange.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        salaryChange.setFillTableDate(LocalDateTime.now());
        salaryChangeMapper.insert(salaryChange);
        if (ObjectUtils.isNotEmpty(createReqVO.getTableData())) {
            List<PersonOnJobSalaryChangeDetail> PersonEmployeeChanges = createReqVO.getTableData();
            PersonEmployeeChanges.forEach(item -> item.setPersonOnJobSalaryChangeId(salaryChange.getId()));
            detailMapper.insert(PersonEmployeeChanges);
        }
        // 返回
        return salaryChange.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSalaryChange(SalaryChangeSaveReqVO updateReqVO) {
        // 校验存在
        validateSalaryChangeExists(updateReqVO.getId());
        // 更新
        SalaryChangeDO updateObj = BeanUtils.toBean(updateReqVO, SalaryChangeDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setFillTableDate(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }
        salaryChangeMapper.updateById(updateObj);
        // 先全删掉，再重新添加
        detailMapper.delete(new LambdaQueryWrapper<PersonOnJobSalaryChangeDetail>()
                .eq(PersonOnJobSalaryChangeDetail::getPersonOnJobSalaryChangeId, updateObj.getId()));
        if (ObjectUtils.isNotEmpty(updateReqVO.getTableData())) {
            List<PersonOnJobSalaryChangeDetail> PersonEmployeeChanges = updateReqVO.getTableData();
            PersonEmployeeChanges.forEach(item -> item.setPersonOnJobSalaryChangeId(updateObj.getId()));
            detailMapper.insert(PersonEmployeeChanges);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSalaryChange(Long id) {
        // 校验存在
        validateSalaryChangeExists(id);
        // 删除
        salaryChangeMapper.deleteById(id);
        // 先全删掉，再重新添加
        detailMapper.delete(new LambdaQueryWrapper<PersonOnJobSalaryChangeDetail>()
                .eq(PersonOnJobSalaryChangeDetail::getPersonOnJobSalaryChangeId, id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSalaryChangeListByIds(List<Long> ids) {
        // 删除
        salaryChangeMapper.deleteByIds(ids);
        // 先全删掉，再重新添加
        detailMapper.delete(new LambdaQueryWrapper<PersonOnJobSalaryChangeDetail>()
                .in(PersonOnJobSalaryChangeDetail::getPersonOnJobSalaryChangeId, ids));
    }


    private void validateSalaryChangeExists(Long id) {
        if (salaryChangeMapper.selectById(id) == null) {
            throw exception(SALARY_CHANGE_NOT_EXISTS);
        }
    }


    /**
     * 获得在职职工工资变更
     *
     * @param id                编号
     * @param processInstanceId
     * @return 在职职工工资变更
     */
    @Override
    public SalaryChangeRespVO getSalaryChange(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getSalaryChangeRespVO(id));
        }
        return getSalaryChangeRespVO(id);
    }

    public SalaryChangeRespVO getSalaryChangeRespVO(Long id) {
        SalaryChangeDO salaryChangeDO = salaryChangeMapper.selectById(id);
        SalaryChangeRespVO bean = BeanUtils.toBean(salaryChangeDO, SalaryChangeRespVO.class);
        List<PersonOnJobSalaryChangeDetail> personOnJobSalaryChangeDetails = detailMapper.selectList(new LambdaQueryWrapper<PersonOnJobSalaryChangeDetail>()
                .eq(PersonOnJobSalaryChangeDetail::getPersonOnJobSalaryChangeId, bean.getId()));
        bean.setTableData(personOnJobSalaryChangeDetails);
        return bean;
    }

    @Override
    public PageResult<SalaryChangeDO> getSalaryChangePage(SalaryChangePageReqVO pageReqVO) {
        return salaryChangeMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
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
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId) {
        SalaryChangeDO salaryChangeDO = salaryChangeMapper.selectOne(new LambdaQueryWrapper<SalaryChangeDO>()
                .eq(SalaryChangeDO::getProcessInstanceId, processInstanceId));

        if (salaryChangeDO == null) {
            return;
        }

        salaryChangeDO.setProcessStatus(status);
        salaryChangeDO.setUpdateTime(LocalDateTime.now());
        salaryChangeMapper.updateById(salaryChangeDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, SalaryChangeSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<SalaryChangeDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(SalaryChangeDO::getId, submitReqVO.getId());
            SalaryChangeDO existSalaryChange = salaryChangeMapper.selectOne(lambdaQueryWrapper);

            SalaryChangeDO salaryChangeVo = BeanUtils.toBean(submitReqVO, SalaryChangeDO.class);

            if (existSalaryChange == null) {
                log.info("新增在职职工工资变更数据");
                if (StringUtils.isNotEmpty(submitReqVO.getYearMonth())) {
                    String[] split = submitReqVO.getYearMonth().split("-");
                    String searchParam = split[0] + "年" + split[1] + "月";
                    salaryChangeVo.setYearMonth(searchParam);
                }
                salaryChangeVo.setUserId(loginUser.getId());
                salaryChangeVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                salaryChangeVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                salaryChangeVo.setCreateTime(LocalDateTime.now());
                salaryChangeVo.setFillTableDate(LocalDateTime.now());
                salaryChangeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                salaryChangeMapper.insert(salaryChangeVo);

                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonOnJobSalaryChangeDetail> personOnJobSalaryChangeDetails = submitReqVO.getTableData();
                    personOnJobSalaryChangeDetails.forEach(item -> item.setPersonOnJobSalaryChangeId(salaryChangeVo.getId()));
                    detailMapper.insert(personOnJobSalaryChangeDetails);
                }
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existSalaryChange.getProcessStatus())) {
                    return CommonResult.error("该在职职工工资变更申请正在审批中，请勿重复提交");
                }

                log.info("修改在职职工工资变更数据");
                if (StringUtils.isNotEmpty(submitReqVO.getYearMonth())) {
                    String[] split = submitReqVO.getYearMonth().split("-");
                    String searchParam = split[0] + "年" + split[1] + "月";
                    salaryChangeVo.setYearMonth(searchParam);
                }
                salaryChangeVo.setUpdateTime(LocalDateTime.now());
                salaryChangeVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                salaryChangeVo.setCreator(existSalaryChange.getCreator());
                salaryChangeVo.setUserId(existSalaryChange.getUserId());
                salaryChangeVo.setDeptId(existSalaryChange.getDeptId());
                salaryChangeVo.setCreateTime(existSalaryChange.getCreateTime());
                salaryChangeVo.setFillTableDate(LocalDateTime.now());
                salaryChangeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                salaryChangeVo.setProcessInstanceId(null);

                salaryChangeMapper.updateById(salaryChangeVo);

                detailMapper.delete(new LambdaQueryWrapper<PersonOnJobSalaryChangeDetail>()
                        .eq(PersonOnJobSalaryChangeDetail::getPersonOnJobSalaryChangeId, salaryChangeVo.getId()));
                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonOnJobSalaryChangeDetail> personOnJobSalaryChangeDetails = submitReqVO.getTableData();
                    personOnJobSalaryChangeDetails.forEach(item -> item.setPersonOnJobSalaryChangeId(salaryChangeVo.getId()));
                    detailMapper.insert(personOnJobSalaryChangeDetails);
                }
            }

            log.info("开始提交在职职工工资变更审批流程，salaryChangeId={}", salaryChangeVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.ZGGZ.getType());
            reqDTO.setBusinessKey(String.valueOf(salaryChangeVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            salaryChangeVo.setProcessInstanceId(processInstanceId);
            salaryChangeMapper.updateById(salaryChangeVo);

            log.info("在职职工工资变更审批流程提交成功，salaryChangeId={}, processInstanceId={}", salaryChangeVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("在职职工工资变更审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
