package cn.iocoder.yudao.module.person.service.salaryLevel;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.annotation.DataPermission;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.process.BpmProcessStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.PersonEmployeeChanges;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.PersonAddSalaryGradingDetail;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.SalaryLevelDO;
import cn.iocoder.yudao.module.person.dal.mysql.change.ChangeMapper;
import cn.iocoder.yudao.module.person.dal.mysql.change.PersonEmployeeChangesMapper;
import cn.iocoder.yudao.module.person.dal.mysql.info.PersonInfoMapper;
import cn.iocoder.yudao.module.person.dal.mysql.salaryLevel.PersonAddSalaryGradingDetailMapper;
import cn.iocoder.yudao.module.person.dal.mysql.salaryLevel.SalaryLevelMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import cn.iocoder.yudao.module.system.dal.mysql.dept.DeptMapper;
import cn.iocoder.yudao.module.system.dal.mysql.user.AdminUserMapper;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.SALARY_LEVEL_HAS_EXISTS;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.SALARY_LEVEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.USER_NOT_EXISTS;

/**
 * 新增人员工资定级 Service 实现类
 */
@Slf4j
@Service
@Validated
public class SalaryLevelServiceImpl implements SalaryLevelService {

    @Resource
    private PersonAddSalaryGradingDetailMapper personAddSalaryGradingDetailMapper;

    @Resource
    private SalaryLevelMapper salaryLevelMapper;
    @Resource
    private DeptMapper deptMapper;
    @Resource
    private PersonInfoMapper personInfoMapper;
    @Resource
    private ChangeMapper changeMapper;
    @Resource
    private PersonEmployeeChangesMapper personEmployeeChangesMapper;
    @Resource
    private AdminUserMapper adminUserMapper;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private DeptService deptService;
    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSalaryLevel(SalaryLevelSaveReqVO createReqVO) {
        // 插入
        SalaryLevelDO salaryLevel = BeanUtils.toBean(createReqVO, SalaryLevelDO.class);
        if (StringUtils.isNotEmpty(createReqVO.getYearMonth())) {
            String[] split = createReqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            salaryLevel.setYearMonth(searchParam);
        }
        salaryLevel.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        salaryLevel.setUserId(SecurityFrameworkUtils.getLoginUserId());
        salaryLevel.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        salaryLevel.setCreateTime(LocalDateTime.now());
        salaryLevel.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        salaryLevel.setFillTableDate(LocalDateTime.now());
        salaryLevelMapper.insert(salaryLevel);
        if (ObjectUtils.isNotEmpty(createReqVO.getTableData())) {
            List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = createReqVO.getTableData();
            personAddSalaryGradingDetails.forEach(item -> item.setPersonAddSalaryGradingId(salaryLevel.getId()));
            personAddSalaryGradingDetailMapper.insert(personAddSalaryGradingDetails);
        }
        // 返回
        return salaryLevel.getId();

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSalaryLevel(SalaryLevelSaveReqVO updateReqVO) {
        // 校验存在
        validateSalaryLevelExists(updateReqVO.getId());
        // 更新
        SalaryLevelDO updateObj = BeanUtils.toBean(updateReqVO, SalaryLevelDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setFillTableDate(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }
        salaryLevelMapper.updateById(updateObj);

        // 先全删掉，再重新添加
        personAddSalaryGradingDetailMapper.delete(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>().eq(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, updateObj.getId()));
        if (ObjectUtils.isNotEmpty(updateReqVO.getTableData())) {
            List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = updateReqVO.getTableData();
            personAddSalaryGradingDetails.forEach(item -> item.setPersonAddSalaryGradingId(updateObj.getId()));
            personAddSalaryGradingDetailMapper.insert(personAddSalaryGradingDetails);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSalaryLevel(Long id) {
        // 校验存在
        validateSalaryLevelExists(id);
        // 删除
        salaryLevelMapper.deleteById(id);
        personAddSalaryGradingDetailMapper.delete(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>()
                .eq(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSalaryLevelListByIds(List<Long> ids) {
        // 删除
        salaryLevelMapper.deleteByIds(ids);
        personAddSalaryGradingDetailMapper.delete(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>()
                .in(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, ids));
    }


    private void validateSalaryLevelExists(Long id) {
        if (salaryLevelMapper.selectById(id) == null) {
            throw exception(SALARY_LEVEL_NOT_EXISTS);
        }
    }

    /**
     * 获得新增人员工资定级
     *
     * @param id                编号
     * @param processInstanceId
     * @return 新增人员工资定级
     */
    @Override
    public SalaryLevelRespVO getSalaryLevel(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getSalaryLevelRespVO(id));
        }
        return getSalaryLevelRespVO(id);
    }

    public SalaryLevelRespVO getSalaryLevelRespVO(Long id) {
        SalaryLevelDO salaryLevelDO = salaryLevelMapper.selectById(id);
        List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = personAddSalaryGradingDetailMapper.selectList(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>()
                .eq(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, id));
        SalaryLevelRespVO bean = BeanUtils.toBean(salaryLevelDO, SalaryLevelRespVO.class);
        bean.setTableData(personAddSalaryGradingDetails);
        return bean;
    }

    @Override
    public PageResult<SalaryLevelDO> getSalaryLevelPage(SalaryLevelPageReqVO pageReqVO) {
        return salaryLevelMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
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
        SalaryLevelDO salaryLevelDO = salaryLevelMapper.selectOne(new LambdaQueryWrapper<SalaryLevelDO>()
                .eq(SalaryLevelDO::getProcessInstanceId, processInstanceId));

        if (salaryLevelDO == null) {
            return;
        }

        salaryLevelDO.setProcessStatus(status);
        salaryLevelDO.setUpdateTime(LocalDateTime.now());
        salaryLevelMapper.updateById(salaryLevelDO);

        List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = personAddSalaryGradingDetailMapper.selectList(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>()
                .eq(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, salaryLevelDO.getId())
        );
        if (ObjectUtils.isNotEmpty(personAddSalaryGradingDetails)) {
            personAddSalaryGradingDetails.forEach(item -> {
                PersonInfoDO personInfoDO = personInfoMapper.selectById(item.getPersonId());
                if (ObjectUtils.isNotEmpty(personInfoDO) && StringUtils.isNotEmpty(item.getPostSalary())) {
                    personInfoDO.setPositionSalary(new BigDecimal(item.getPostSalary()));
                }
                personInfoDO.setJobLevel(item.getJobLevel());
                personInfoMapper.updateById(personInfoDO);
            });
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, SalaryLevelSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<SalaryLevelDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(SalaryLevelDO::getId, submitReqVO.getId());
            SalaryLevelDO existSalaryLevel = salaryLevelMapper.selectOne(lambdaQueryWrapper);

            SalaryLevelDO salaryLevelVo = BeanUtils.toBean(submitReqVO, SalaryLevelDO.class);

            if (existSalaryLevel == null) {
                log.info("新增新增人员工资定级数据");
                if (StringUtils.isNotEmpty(submitReqVO.getYearMonth())) {
                    String[] split = submitReqVO.getYearMonth().split("-");
                    String searchParam = split[0] + "年" + split[1] + "月";
                    salaryLevelVo.setYearMonth(searchParam);
                }
                salaryLevelVo.setUserId(loginUser.getId());
                salaryLevelVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                salaryLevelVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                salaryLevelVo.setCreateTime(LocalDateTime.now());
                salaryLevelVo.setFillTableDate(LocalDateTime.now());
                salaryLevelVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                salaryLevelMapper.insert(salaryLevelVo);

                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = submitReqVO.getTableData();
                    personAddSalaryGradingDetails.forEach(item -> item.setPersonAddSalaryGradingId(salaryLevelVo.getId()));
                    personAddSalaryGradingDetailMapper.insert(personAddSalaryGradingDetails);
                }
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existSalaryLevel.getProcessStatus())) {
                    return CommonResult.error("该新增人员工资定级申请正在审批中，请勿重复提交");
                }

                log.info("修改新增人员工资定级数据");
                if (StringUtils.isNotEmpty(submitReqVO.getYearMonth())) {
                    String[] split = submitReqVO.getYearMonth().split("-");
                    String searchParam = split[0] + "年" + split[1] + "月";
                    salaryLevelVo.setYearMonth(searchParam);
                }
                salaryLevelVo.setUpdateTime(LocalDateTime.now());
                salaryLevelVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                salaryLevelVo.setCreator(existSalaryLevel.getCreator());
                salaryLevelVo.setUserId(existSalaryLevel.getUserId());
                salaryLevelVo.setDeptId(existSalaryLevel.getDeptId());
                salaryLevelVo.setCreateTime(existSalaryLevel.getCreateTime());
                salaryLevelVo.setFillTableDate(LocalDateTime.now());
                salaryLevelVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                salaryLevelVo.setProcessInstanceId(null);

                salaryLevelMapper.updateById(salaryLevelVo);

                personAddSalaryGradingDetailMapper.delete(new LambdaQueryWrapper<PersonAddSalaryGradingDetail>()
                        .eq(PersonAddSalaryGradingDetail::getPersonAddSalaryGradingId, salaryLevelVo.getId()));
                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonAddSalaryGradingDetail> personAddSalaryGradingDetails = submitReqVO.getTableData();
                    personAddSalaryGradingDetails.forEach(item -> item.setPersonAddSalaryGradingId(salaryLevelVo.getId()));
                    personAddSalaryGradingDetailMapper.insert(personAddSalaryGradingDetails);
                }
            }

            log.info("开始提交新增人员工资定级审批流程，salaryLevelId={}", salaryLevelVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.RYGZ.getType());
            reqDTO.setBusinessKey(String.valueOf(salaryLevelVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            salaryLevelVo.setProcessInstanceId(processInstanceId);
            salaryLevelMapper.updateById(salaryLevelVo);

            log.info("新增人员工资定级审批流程提交成功，salaryLevelId={}, processInstanceId={}", salaryLevelVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("新增人员工资定级审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }


    @Override
    @DataPermission(enable = false)
    public CommonResult<SalaryLevelRespVO> findAllSalaryLevelList(LoginUser loginUser, SalaryLevelSaveReqVO createReqVO) {
        SalaryLevelRespVO respVO = new SalaryLevelRespVO();
        // ---------- 优化1：一次查询当前登录人及其部门，避免后面重复查 ----------
        // PersonInfoDO loginPerson = personInfoMapper.selectById(SecurityFrameworkUtils.getLoginUserId());
        AdminUserDO loginPerson = adminUserMapper.selectById(SecurityFrameworkUtils.getLoginUserId());
        if (loginPerson == null) {
            return CommonResult.error(1, USER_NOT_EXISTS.getMsg());
        }
        DeptDO deptDO = deptMapper.selectOne(DeptDO::getId, loginPerson.getDeptId(),
                DeptDO::getStatus, CommonStatusEnum.ENABLE.getStatus(),
                DeptDO::getDeleted, false);
        if (deptDO == null) {
            return CommonResult.error(1, "当前部门不存在");
        }
        // ---------- 优化2：使用 DateTimeFormatter 替代 SimpleDateFormat ----------
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        LocalDate today = LocalDate.now();
        String yearMonth = today.format(DateTimeFormatter.ofPattern("yyyy年MM月"));
        String dateStrForRecord = today.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日"));
        // 判断当月是否已存在记录
        SalaryLevelDO salaryLevelDO = salaryLevelMapper.selectOne(new LambdaQueryWrapper<SalaryLevelDO>()
                        .eq(SalaryLevelDO::getYearMonth, yearMonth)
                        .eq(SalaryLevelDO::getDeptUnitName, SecurityFrameworkUtils.getLoginUserId())
                // .or()
                // .eq(SalaryLevelDO::getDeptUnitName, SecurityFrameworkUtils.getLoginUserId())
        );
        if (salaryLevelDO != null) {
            return CommonResult.error(1, SALARY_LEVEL_HAS_EXISTS.getMsg());
        }
        respVO = new SalaryLevelRespVO();

        // 查询人员增减 综合部审批状态为新增的所有数据
        LocalDate now = LocalDate.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
        LocalDateTime startOfNextMonth = now.plusMonths(1).withDayOfMonth(1).atStartOfDay();
        // 使用前面已查到的 deptDO，不再重复查库
        // String deptAllName = deptDO.getAllName();

        List<ChangeDO> changeList = changeMapper.selectList(new LambdaQueryWrapper<ChangeDO>()
                .ge(ChangeDO::getProcessEndTime, startOfMonth)
                .lt(ChangeDO::getProcessEndTime, startOfNextMonth)
                .eq(ChangeDO::getProcessStatus, "审批通过")
                .eq(ChangeDO::getLabelType, "2")
                .eq(ChangeDO::getDeleted, false)
                .in(ChangeDO::getDeptUnitName, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId()))));

        if (ObjectUtils.isNotEmpty(changeList)) {
            List<Integer> idList = changeList.stream().map(ChangeDO::getId).collect(Collectors.toList());
            List<PersonEmployeeChanges> employeeChanges = personEmployeeChangesMapper.selectList(new LambdaQueryWrapper<PersonEmployeeChanges>()
                    .in(PersonEmployeeChanges::getPersonStaffChangeId, idList)
                    .eq(PersonEmployeeChanges::getType, "新增")
            );
            if (ObjectUtils.isNotEmpty(employeeChanges)) {
                respVO.setYearMonth(dateStrForRecord);
                respVO.setDeptUnitName(deptDO.getAllName());
                respVO.setFillTableDate(LocalDateTime.now());
                List<PersonAddSalaryGradingDetail> saveList = new ArrayList<>(500);

                employeeChanges.forEach(employmentApprovalDo -> {
                    PersonInfoDO personInfo = personInfoMapper.selectOne(
                            PersonInfoDO::getDeptId, employmentApprovalDo.getCurrentDept(),
                            PersonInfoDO::getIdCard, employmentApprovalDo.getIdCard(),
                            PersonInfoDO::getDeleted, false);

                    Optional<PersonEmployeeChanges> empOpt = Optional.ofNullable(employmentApprovalDo);
                    PersonAddSalaryGradingDetail detail = new PersonAddSalaryGradingDetail();
                    detail.setDepartment(empOpt.map(PersonEmployeeChanges::getCurrentDept).orElse(""));
                    detail.setName(empOpt.map(PersonEmployeeChanges::getName).orElse(""));
                    detail.setIdCard(empOpt.map(PersonEmployeeChanges::getIdCard).orElse(""));
                    detail.setStartSalaryDate(StringUtils.isNotEmpty(employmentApprovalDo.getSalaryData()) ? employmentApprovalDo.getSalaryData() : "");
                    detail.setEducation(empOpt.map(PersonEmployeeChanges::getQualification).orElse(""));
                    detail.setProfessionalTitle(empOpt.map(PersonEmployeeChanges::getProfessionalTitle).orElse(""));
                    if (ObjectUtils.isNotEmpty(personInfo)) {
                        detail.setPostSalary(ObjectUtils.isNotEmpty(personInfo.getPositionSalary()) ? personInfo.getPositionSalary().toPlainString() : "");
                        detail.setBankCard(StringUtils.isNotEmpty(personInfo.getBankCardNumber()) ? personInfo.getBankCardNumber() : "");
                        detail.setJobLevel(StringUtils.isNotEmpty(personInfo.getJobLevel()) ? personInfo.getJobLevel() : "");
                        detail.setPersonId(personInfo.getId());
                    }
                    detail.setTechnicalLevel("");
                    detail.setSalaryGrade("");
                    detail.setSalaryGradeAmount("");
                    detail.setTotalSalary("");
                    detail.setContractType(empOpt.map(PersonEmployeeChanges::getContractType).orElse(""));
                    detail.setRemark("");
                    saveList.add(detail);
                });
                respVO.setTableData(saveList);
            }
        }
        return CommonResult.success(respVO);
    }
}
