package cn.iocoder.yudao.module.person.service.change;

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
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.config.ConfigDO;
import cn.iocoder.yudao.module.infra.dal.mysql.config.ConfigMapper;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.PersonEmployeeChanges;
import cn.iocoder.yudao.module.person.dal.dataobject.info.*;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;
import cn.iocoder.yudao.module.person.dal.mysql.approval.ApprovalMapper;
import cn.iocoder.yudao.module.person.dal.mysql.change.ChangeMapper;
import cn.iocoder.yudao.module.person.dal.mysql.change.PersonEmployeeChangesMapper;
import cn.iocoder.yudao.module.person.dal.mysql.info.*;
import cn.iocoder.yudao.module.person.dal.mysql.jobTransfer.JobTransferMapper;
import cn.iocoder.yudao.module.person.dal.mysql.resign.ResignMapper;
import cn.iocoder.yudao.module.person.dal.mysql.retirement.RetirementMapper;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.person.service.info.PersonInfoService;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.user.UserSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import cn.iocoder.yudao.module.system.dal.mysql.dept.DeptMapper;
import cn.iocoder.yudao.module.system.dal.mysql.dict.DictDataMapper;
import cn.iocoder.yudao.module.system.dal.mysql.user.AdminUserMapper;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import cn.iocoder.yudao.module.system.service.user.AdminUserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.CHANGE_HAS_EXISTS;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.CHANGE_NOT_EXISTS;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.USER_NOT_EXISTS;

/**
 * 人员增减 Service 实现类
 */
@Slf4j
@Service
@Validated
public class ChangeServiceImpl implements ChangeService {

    @Resource
    private PersonEmployeeChangesMapper personEmployeeChangesMapper;

    @Resource
    private ChangeMapper changeMapper;
    @Resource
    private ApprovalMapper approvalMapper;
    @Resource
    private DeptMapper deptMapper;
    @Resource
    private JobTransferMapper jobTransferMapper;
    @Resource
    private PersonInfoMapper personInfoMapper;
    @Resource
    private PersonInfoEducationMapper educationMapper;
    @Resource
    private PersonInfoCertificateMapper certificateMapper;
    @Resource
    private PersonInfoAwardMapper awardMapper;
    @Resource
    private PersonInfoProfessionalTitleMapper professionalTitleMapper;
    @Resource
    private PersonInfoContractMapper contractMapper;
    @Resource
    private ResignMapper resignMapper;
    @Resource
    private RetirementMapper retirementMapper;
    @Resource
    private DictDataMapper dictDataMapper;
    @Resource
    private PersonInfoService personInfoService;
    @Resource
    private AdminUserMapper adminUserMapper;
    @Resource
    private DeptService deptService;
    @Resource
    private AdminUserService adminUserService;
    @Resource
    private ConfigMapper configMapper;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createChange(ChangeSaveReqVO createReqVO) {
        // 插入
        ChangeDO change = BeanUtils.toBean(createReqVO, ChangeDO.class);
        if (StringUtils.isNotEmpty(createReqVO.getYearMonth())) {
            String[] split = createReqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            change.setYearMonth(searchParam);
        }
        change.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        change.setUserId(SecurityFrameworkUtils.getLoginUserId());
        change.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        change.setCreateTime(LocalDateTime.now());
        change.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        change.setFillTableDate(LocalDateTime.now());
        changeMapper.insert(change);
        if (ObjectUtils.isNotEmpty(createReqVO.getTableData())) {
            List<PersonEmployeeChanges> PersonEmployeeChanges = createReqVO.getTableData();
            PersonEmployeeChanges.forEach(item -> item.setPersonStaffChangeId(Long.valueOf(change.getId())));
            personEmployeeChangesMapper.insert(PersonEmployeeChanges);
        }

        // 返回
        return change.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateChange(ChangeSaveReqVO updateReqVO) {
        // 校验存在
        validateChangeExists(updateReqVO.getId());
        // 更新
        ChangeDO updateObj = BeanUtils.toBean(updateReqVO, ChangeDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setFillTableDate(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus("待提交");
        }
        changeMapper.updateById(updateObj);
        // 先全删掉，再重新添加
        personEmployeeChangesMapper.delete(new LambdaQueryWrapper<PersonEmployeeChanges>()
                .eq(PersonEmployeeChanges::getPersonStaffChangeId, updateObj.getId()));
        if (ObjectUtils.isNotEmpty(updateReqVO.getTableData())) {
            List<PersonEmployeeChanges> PersonHireCondition = updateReqVO.getTableData();
            PersonHireCondition.forEach(item -> item.setPersonStaffChangeId(Long.valueOf(updateObj.getId())));
            personEmployeeChangesMapper.insert(PersonHireCondition);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteChange(Integer id) {
        // 校验存在
        validateChangeExists(id);
        // 删除
        changeMapper.deleteById(id);
        personEmployeeChangesMapper.delete(new LambdaQueryWrapper<PersonEmployeeChanges>()
                .eq(PersonEmployeeChanges::getPersonStaffChangeId, id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteChangeListByIds(List<Integer> ids) {
        // 删除
        changeMapper.deleteByIds(ids);
        personEmployeeChangesMapper.delete(new LambdaQueryWrapper<PersonEmployeeChanges>()
                .eq(PersonEmployeeChanges::getPersonStaffChangeId, ids));
    }


    private void validateChangeExists(Integer id) {
        if (changeMapper.selectById(id) == null) {
            throw exception(CHANGE_NOT_EXISTS);
        }
    }

    @Override
    public ChangeRespVO getChange(Integer id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getChangeRespVO(id));
        }
        return getChangeRespVO(id);
    }

    public ChangeRespVO getChangeRespVO(Integer id) {
        ChangeDO changeDO = changeMapper.selectById(id);
        ChangeRespVO bean = BeanUtils.toBean(changeDO, ChangeRespVO.class);
        List<PersonEmployeeChanges> personEmployeeChanges = personEmployeeChangesMapper.selectList(new LambdaQueryWrapper<PersonEmployeeChanges>()
                .eq(PersonEmployeeChanges::getPersonStaffChangeId, id));
        bean.setTableData(personEmployeeChanges);
        return bean;
    }

    @Override
    public PageResult<ChangeDO> getChangePage(ChangePageReqVO pageReqVO) {
        return changeMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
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
        ChangeDO changeDO = changeMapper.selectOne(new LambdaQueryWrapper<ChangeDO>()
                .eq(ChangeDO::getProcessInstanceId, processInstanceId));

        if (changeDO == null) {
            return;
        }

        changeDO.setProcessStatus(status);
        changeDO.setUpdateTime(LocalDateTime.now());
        changeDO.setProcessEndTime(LocalDate.now());
        changeMapper.updateById(changeDO);
        if ("审批通过".equals(status) && "2".equals(changeDO.getLabelType())) {

            List<PersonEmployeeChanges> employeeChanges = personEmployeeChangesMapper.selectList(
                    new LambdaQueryWrapper<PersonEmployeeChanges>()
                            .eq(PersonEmployeeChanges::getPersonStaffChangeId, changeDO.getId()));

            for (PersonEmployeeChanges item : employeeChanges) {
                switch (item.getType()) {
                    case "新增":
                        handleNewEmployee(item);
                        break;
                    case "内调":
                    case "外调":
                        handleTransferEmployee(item);
                        break;
                    case "减少":
                        handleDimissionEmployee(item, "离职");
                        break;
                    case "退休":
                        handleDimissionEmployee(item, "退休");
                        break;
                }
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, ChangeSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<ChangeDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ChangeDO::getId, submitReqVO.getId());
            ChangeDO existChange = changeMapper.selectOne(lambdaQueryWrapper);

            ChangeDO changeVo = BeanUtils.toBean(submitReqVO, ChangeDO.class);

            if (existChange == null) {
                log.info("新增人员增减数据");
                changeVo.setUserId(loginUser.getId());
                changeVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                changeVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                changeVo.setCreateTime(LocalDateTime.now());
                changeVo.setFillTableDate(LocalDateTime.now());
                changeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                changeMapper.insert(changeVo);

                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonEmployeeChanges> personEmployeeChanges = submitReqVO.getTableData();
                    personEmployeeChanges.forEach(item -> item.setPersonStaffChangeId(Long.valueOf(changeVo.getId())));
                    personEmployeeChangesMapper.insert(personEmployeeChanges);
                }
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existChange.getProcessStatus())) {
                    return CommonResult.error("该人员增减申请正在审批中，请勿重复提交");
                }

                log.info("修改人员增减数据");
                changeVo.setUpdateTime(LocalDateTime.now());
                changeVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                changeVo.setCreator(existChange.getCreator());
                changeVo.setUserId(existChange.getUserId());
                changeVo.setDeptId(existChange.getDeptId());
                changeVo.setCreateTime(existChange.getCreateTime());
                changeVo.setFillTableDate(LocalDateTime.now());
                changeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                changeVo.setProcessInstanceId(null);

                changeMapper.updateById(changeVo);

                personEmployeeChangesMapper.delete(new LambdaQueryWrapper<PersonEmployeeChanges>()
                        .eq(PersonEmployeeChanges::getPersonStaffChangeId, changeVo.getId()));
                if (ObjectUtils.isNotEmpty(submitReqVO.getTableData())) {
                    List<PersonEmployeeChanges> personEmployeeChanges = submitReqVO.getTableData();
                    personEmployeeChanges.forEach(item -> item.setPersonStaffChangeId(Long.valueOf(changeVo.getId())));
                    personEmployeeChangesMapper.insert(personEmployeeChanges);
                }
            }

            log.info("开始提交人员增减审批流程，changeId={}", changeVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("labelType", changeVo.getLabelType());
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.RYZJ.getType());
            reqDTO.setBusinessKey(String.valueOf(changeVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            changeVo.setProcessInstanceId(processInstanceId);
            changeMapper.updateById(changeVo);

            log.info("人员增减审批流程提交成功，changeId={}, processInstanceId={}", changeVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("人员增减审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    @Override
    @DataPermission(enable = false)
    public CommonResult<?> findDeptChangeList(ChangeSaveReqVO changeSaveReqVO) {
        // ---------- 优化1：一次查询当前登录人及其部门，避免后面重复查 ----------
        // PersonInfoDO loginPerson = personInfoMapper.selectById(SecurityFrameworkUtils.getLoginUserId());
        // PersonInfoDO loginPerson = personInfoMapper.selectOne(PersonInfoDO::getName,SecurityFrameworkUtils.getLoginUserNickname());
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
        LocalDate today = LocalDate.now();
        String yearMonth = today.format(DateTimeFormatter.ofPattern("yyyy年MM月"));
        String dateStrForRecord = today.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日"));

        // 判断当月是否已存在记录
        ChangeDO changeDO = changeMapper.selectOne(new LambdaQueryWrapper<ChangeDO>()
                .eq(ChangeDO::getYearMonth, yearMonth)
                .eq(ChangeDO::getLabelType, changeSaveReqVO.getLabelType())
                .eq(ChangeDO::getDeptUnitName, deptDO.getAllName())
        );
        if (changeDO != null) {
            return CommonResult.error(CHANGE_HAS_EXISTS);
        }

        ChangeRespVO respVO = new ChangeRespVO();

        if ("1".equals(changeSaveReqVO.getLabelType())) {
            // ========== 分支1：从各类审批单汇总生成 ==========
            LocalDate now = LocalDate.now();
            LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
            LocalDateTime startOfNextMonth = now.plusMonths(1).withDayOfMonth(1).atStartOfDay();

            // 使用前面已查到的 deptDO，不再重复查库
            String deptAllName = deptDO.getAllName();

            ChangeSaveReqVO saveData = new ChangeSaveReqVO();
            saveData.setYearMonth(dateStrForRecord);
            saveData.setDeptUnitName(deptAllName);
            saveData.setFillTableDate(LocalDateTime.now());

            // 查询四类审批数据
            List<ApprovalDO> ApprovalDoList = approvalMapper.selectList(new LambdaQueryWrapper<ApprovalDO>()
                    .ge(ApprovalDO::getProcessEndTime, startOfMonth)
                    .lt(ApprovalDO::getProcessEndTime, startOfNextMonth)
                    .eq(ApprovalDO::getProcessStatus, "审批通过")
                    .eq(ApprovalDO::getDeleted, false)
                    .in(ApprovalDO::getApplicantUnit, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId()))));

            List<JobTransferDO> jobTransferDOS = jobTransferMapper.selectList(new LambdaQueryWrapper<JobTransferDO>()
                    .ge(JobTransferDO::getProcessEndTime, startOfMonth)
                    .lt(JobTransferDO::getProcessEndTime, startOfNextMonth)
                    .eq(JobTransferDO::getProcessStatus, "审批通过")
                    .eq(JobTransferDO::getDeleted, false)
                    .in(JobTransferDO::getTransferOutProjectDepartment, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId())))
                    .or()
                    .in(JobTransferDO::getTransferOutUnit, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId())))
                    .or()
                    .in(JobTransferDO::getTransferOutDepartment, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId())))

            );

            List<ResignDO> resignDOS = resignMapper.selectList(new LambdaQueryWrapper<ResignDO>()
                    .ge(ResignDO::getProcessEndTime, startOfMonth)
                    .lt(ResignDO::getProcessEndTime, startOfNextMonth)
                    .eq(ResignDO::getProcessStatus, "审批通过")
                    .eq(ResignDO::getDeleted, false)
                    .in(ResignDO::getApplicantDept, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId()))));

            List<RetirementDO> retirementDOS = retirementMapper.selectList(new LambdaQueryWrapper<RetirementDO>()
                    .ge(RetirementDO::getProcessEndTime, startOfMonth)
                    .lt(RetirementDO::getProcessEndTime, startOfNextMonth)
                    .eq(RetirementDO::getProcessStatus, "审批通过")
                    .eq(RetirementDO::getDeleted, false)
                    .in(RetirementDO::getDeptUnitName, getDeptCondition(String.valueOf(SecurityFrameworkUtils.getLoginUserDeptId()))));

            List<PersonEmployeeChanges> saveList = new ArrayList<>(500);

            // ---------- 聘用报批（新增） ----------
            for (ApprovalDO approval : ApprovalDoList) {
                PersonEmployeeChanges ec = new PersonEmployeeChanges();
                ec.setName(approval.getName());
                ec.setSex(getSexLabel(Integer.valueOf(approval.getGender())));       // 性别转中文（见下方复用）
                ec.setIdCard(approval.getIdNumber());
                // 身份证提取生日（统一写法）
                if (approval.getIdNumber() != null && approval.getIdNumber().length() == 18) {
                    String d = approval.getIdNumber().substring(6, 14);
                    ec.setBirthday(d.substring(0, 4) + "-" + d.substring(4, 6) + "-" + d.substring(6, 8));
                }
                ec.setGraduateSchool(approval.getGraduationSchool());
                ec.setGraduateData(approval.getGraduationTime());
                ec.setGraduateMajor(approval.getMajor());
                ec.setProfessionalTitle(approval.getProfessionalTitle());
                ec.setContractType(approval.getDispatchType());
                ec.setType("新增");
                ec.setSalaryData("");
                ec.setCurrentDept(approval.getApplicantUnit());
                ec.setOldDept("");
                ec.setContractType("");
                ec.setRemark("");
                ec.setQualification(approval.getEducationBackground());
                ec.setContractType(approval.getDispatchType());
                saveList.add(ec);
            }

            // ---------- 调岗（内调/外转） ----------
            for (JobTransferDO transfer : jobTransferDOS) {
                PersonInfoDO personInfo = personInfoMapper.selectOne(PersonInfoDO::getIdCard, transfer.getIdCard(),
                        PersonInfoDO::getDeleted, false);
                if (personInfo != null) {
                    PersonInfoRespVO info = getInfo(personInfo.getId());
                    if (info != null) {
                        PersonEmployeeChanges ec = new PersonEmployeeChanges();
                        ec.setName(transfer.getEmployeeName());
                        ec.setSex(getSexLabel(info.getSex()));

                        String idCard = transfer.getIdCard();
                        ec.setIdCard(idCard != null ? idCard : "");
                        if (idCard != null && idCard.length() == 18) {
                            String d = idCard.substring(6, 14);
                            ec.setBirthday(d.substring(0, 4) + "-" + d.substring(4, 6) + "-" + d.substring(6, 8));
                        }

                        // 学历
                        List<PersonInfoEducationRespVO> eduList = info.getEducationList();
                        if (eduList != null && !eduList.isEmpty()) {
                            PersonInfoEducationRespVO latest = eduList.stream()
                                    .max(Comparator.comparing(PersonInfoEducationRespVO::getGraduationDate))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setGraduateSchool(latest.getGraduationSchool());
                                ec.setGraduateData(latest.getGraduationDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getGraduationDate()) : null);
                                ec.setGraduateMajor(latest.getMajor());
                                ec.setQualification(latest.getEducationLevel());
                            }
                        }
                        // 职称
                        List<PersonInfoProfessionalTitleRespVO> titleList = info.getProfessionalTitleList();
                        if (titleList != null && !titleList.isEmpty()) {
                            PersonInfoProfessionalTitleRespVO latest = titleList.stream()
                                    .max(Comparator.comparing(PersonInfoProfessionalTitleRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setProfessionalTitle(latest.getTitle());
                            }
                        }
                        // 合同
                        List<PersonInfoContractRespVO> contractList = info.getContractList();
                        if (contractList != null && !contractList.isEmpty()) {
                            PersonInfoContractRespVO latest = contractList.stream()
                                    .max(Comparator.comparing(PersonInfoContractRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setSalaryData(latest.getContractStartDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getContractStartDate()) : null);
                                ec.setContractType(latest.getContractType());
                            }
                        }

                        if ("外调".equals(transfer.getTransferType())) {
                            ec.setType("外调");
                            ec.setCurrentDept(transfer.getTransferInUnit());
                            ec.setOldDept(transfer.getTransferOutUnit());
                        } else {
                            ec.setType("内调");
                            ec.setCurrentDept(transfer.getTransferInProjectDepartment());
                            ec.setOldDept(transfer.getTransferOutProjectDepartment());
                        }
                        ec.setRemark("");
                        saveList.add(ec);
                    }
                }
            }

            // ---------- 离职 ----------
            for (ResignDO resign : resignDOS) {
                PersonInfoDO personInfo = personInfoMapper.selectOne(PersonInfoDO::getDeptId, deptDO.getId(),
                        PersonInfoDO::getName, resign.getApplicantName(),
                        PersonInfoDO::getDeleted, false);
                if (personInfo != null) {
                    PersonInfoRespVO info = getInfo(personInfo.getId());
                    if (info != null) {
                        PersonEmployeeChanges ec = new PersonEmployeeChanges();
                        ec.setName(resign.getApplicantName());
                        ec.setSex(getSexLabel(info.getSex()));

                        String idCard = personInfo.getIdCard();
                        ec.setIdCard(idCard != null ? idCard : "");
                        if (idCard != null && idCard.length() == 18) {
                            String d = idCard.substring(6, 14);
                            ec.setBirthday(d.substring(0, 4) + "-" + d.substring(4, 6) + "-" + d.substring(6, 8));
                        }

                        // 学历
                        List<PersonInfoEducationRespVO> eduList = info.getEducationList();
                        if (eduList != null && !eduList.isEmpty()) {
                            PersonInfoEducationRespVO latest = eduList.stream()
                                    .max(Comparator.comparing(PersonInfoEducationRespVO::getGraduationDate))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setGraduateSchool(latest.getGraduationSchool());
                                ec.setGraduateData(latest.getGraduationDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getGraduationDate()) : null);
                                ec.setGraduateMajor(latest.getMajor());
                                ec.setQualification(latest.getEducationLevel());
                            }
                        }

                        List<PersonInfoProfessionalTitleRespVO> titleList = info.getProfessionalTitleList();
                        if (titleList != null && !titleList.isEmpty()) {
                            PersonInfoProfessionalTitleRespVO latest = titleList.stream()
                                    .max(Comparator.comparing(PersonInfoProfessionalTitleRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setProfessionalTitle(latest.getTitle());
                            }
                        }

                        List<PersonInfoContractRespVO> contractList = info.getContractList();
                        if (contractList != null && !contractList.isEmpty()) {
                            PersonInfoContractRespVO latest = contractList.stream()
                                    .max(Comparator.comparing(PersonInfoContractRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setSalaryData(latest.getContractStartDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getContractStartDate()) : null);
                                ec.setContractType(latest.getContractType());
                            }
                        }

                        ec.setType("减少");
                        ec.setCurrentDept(resign.getApplicantDept());
                        ec.setOldDept(resign.getApplicantDept());
                        ec.setRemark("");
                        saveList.add(ec);
                    }
                }
            }

            // ---------- 退休 ----------
            for (RetirementDO retirement : retirementDOS) {
                PersonInfoDO personInfo = personInfoMapper.selectOne(PersonInfoDO::getDeptId, deptDO.getId(),
                        PersonInfoDO::getIdCard, retirement.getIdCard(),
                        PersonInfoDO::getDeleted, false);
                if (personInfo != null) {
                    PersonInfoRespVO info = getInfo(personInfo.getId());
                    if (info != null) {
                        PersonEmployeeChanges ec = new PersonEmployeeChanges();
                        ec.setName(retirement.getApplicantName());
                        ec.setSex(getSexLabel(info.getSex()));

                        String idCard = personInfo.getIdCard();
                        ec.setIdCard(idCard != null ? idCard : "");
                        if (idCard != null && idCard.length() == 18) {
                            String d = idCard.substring(6, 14);
                            ec.setBirthday(d.substring(0, 4) + "-" + d.substring(4, 6) + "-" + d.substring(6, 8));
                        }

                        // 学历
                        List<PersonInfoEducationRespVO> eduList = info.getEducationList();
                        if (eduList != null && !eduList.isEmpty()) {
                            PersonInfoEducationRespVO latest = eduList.stream()
                                    .max(Comparator.comparing(PersonInfoEducationRespVO::getGraduationDate))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setGraduateSchool(latest.getGraduationSchool());
                                ec.setGraduateData(latest.getGraduationDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getGraduationDate()) : null);
                                ec.setGraduateMajor(latest.getMajor());
                                ec.setQualification(latest.getEducationLevel());
                            }
                        }

                        List<PersonInfoProfessionalTitleRespVO> titleList = info.getProfessionalTitleList();
                        if (titleList != null && !titleList.isEmpty()) {
                            PersonInfoProfessionalTitleRespVO latest = titleList.stream()
                                    .max(Comparator.comparing(PersonInfoProfessionalTitleRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setProfessionalTitle(latest.getTitle());
                            }
                        }

                        List<PersonInfoContractRespVO> contractList = info.getContractList();
                        if (contractList != null && !contractList.isEmpty()) {
                            PersonInfoContractRespVO latest = contractList.stream()
                                    .max(Comparator.comparing(PersonInfoContractRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                ec.setSalaryData(latest.getContractStartDate() != null ?
                                        DateTimeFormatter.ofPattern("yyyy-MM-dd").format(latest.getContractStartDate()) : null);
                                ec.setContractType(latest.getContractType());
                            }
                        }

                        ec.setSalaryData(retirement.getHandTime()); // 保留原逻辑：退休时间覆盖合同日期
                        ec.setType("退休");
                        ec.setCurrentDept(retirement.getDeptUnitName());
                        ec.setOldDept(retirement.getDeptUnitName());
                        ec.setRemark("");
                        saveList.add(ec);
                    }
                }
            }

            saveData.setTableData(saveList);
            respVO = BeanUtils.toBean(saveData, ChangeRespVO.class);

        } else {
            // ========== 分支2：从已有变更记录获取 ==========
            LocalDate now = LocalDate.now();
            LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
            LocalDateTime startOfNextMonth = now.plusMonths(1).withDayOfMonth(1).atStartOfDay();

            List<Long> idList = changeMapper.selectObjs(new LambdaQueryWrapper<ChangeDO>()
                    .select(ChangeDO::getId)
                    .ge(ChangeDO::getProcessEndTime, startOfMonth)
                    .lt(ChangeDO::getProcessEndTime, startOfNextMonth)
                    .eq(ChangeDO::getProcessStatus, "审批通过")
                    .eq(ChangeDO::getLabelType, "1")
                    .eq(ChangeDO::getDeleted, false)
            ).stream().map(obj -> (Long) obj).collect(Collectors.toList());

            List<PersonEmployeeChanges> employeeChanges = CollectionUtils.isEmpty(idList) ?
                    Collections.emptyList() : personEmployeeChangesMapper.selectList(new LambdaQueryWrapper<PersonEmployeeChanges>()
                    .in(PersonEmployeeChanges::getPersonStaffChangeId, idList)
            );

            respVO.setYearMonth(dateStrForRecord);
            respVO.setDeptUnitName(deptDO.getAllName());
            respVO.setFillTableDate(LocalDateTime.now());
            employeeChanges.forEach(item -> item.setId(null));
            respVO.setTableData(employeeChanges);
        }

        return CommonResult.success(respVO);
    }

    // 新增一个简单的性别转中文方法（仅此一个新增私有方法，如需完全零新增，可把内容内联，但通常允许添加私有工具）
    private String getSexLabel(Integer sex) {
        if (sex == null) return "";
        DictDataDO dict = dictDataMapper.selectByDictTypeAndValue("system_user_sex", String.valueOf(sex));
        return dict != null ? dict.getLabel() : "";
    }

    public PersonInfoRespVO getInfo(Long id) {
        PersonInfoDO info = personInfoMapper.selectById(id);
        PersonInfoRespVO respVO = BeanUtils.toBean(info, PersonInfoRespVO.class);

        // 学习经历
        List<PersonInfoEducationDO> educationList = educationMapper.selectList(PersonInfoEducationDO::getPersonId, id);
        respVO.setEducationList(BeanUtils.toBean(educationList, PersonInfoEducationRespVO.class));

        // 职业资格/注册相关证书
        List<PersonInfoCertificateDO> certificateList = certificateMapper.selectList(PersonInfoCertificateDO::getPersonId, id);
        respVO.setCertificateList(BeanUtils.toBean(certificateList, PersonInfoCertificateRespVO.class));

        // 奖项
        List<PersonInfoAwardDO> awardList = awardMapper.selectList(PersonInfoAwardDO::getPersonId, id);
        respVO.setAwardList(BeanUtils.toBean(awardList, PersonInfoAwardRespVO.class));

        // 职称
        List<PersonInfoProfessionalTitleDO> professionalTitleList = professionalTitleMapper.selectList(PersonInfoProfessionalTitleDO::getPersonId, id);
        respVO.setProfessionalTitleList(BeanUtils.toBean(professionalTitleList, PersonInfoProfessionalTitleRespVO.class));

        // 合同信息
        List<PersonInfoContractDO> contractList = contractMapper.selectList(PersonInfoContractDO::getPersonId, id);
        respVO.setContractList(BeanUtils.toBean(contractList, PersonInfoContractRespVO.class));
        return respVO;
    }

    /**
     * 处理新增人员：查询审批记录 -> 构建DTO -> 调用创建服务
     */
    @Transactional(rollbackFor = Exception.class)
    public void handleNewEmployee(PersonEmployeeChanges item) {
        // 查询审批记录（增加状态和姓名条件，确保唯一性）
        ApprovalDO approvalDO = approvalMapper.selectOne(
                new LambdaQueryWrapper<ApprovalDO>()
                        .eq(ApprovalDO::getIdNumber, item.getIdCard())
                        .eq(ApprovalDO::getProcessStatus, "审批通过")
                        .eq(ApprovalDO::getName, item.getName()));
        if (approvalDO == null) {
            log.error("未找到对应的审批记录，身份证：{}", item.getIdCard());
            return;
        }

        PersonInfoSaveReqVO infoVO = buildNewPersonInfo(item, approvalDO);
        personInfoService.createInfo(infoVO);
        // 同步向人员表新增条数据
        saveUserData(infoVO);
    }

    public void saveUserData(PersonInfoSaveReqVO info) {
        // 双方数据架构同步
        UserSaveReqVO userSaveReqVO = new UserSaveReqVO();
        userSaveReqVO.setId(info.getId());
        userSaveReqVO.setUsername(info.getName());
        userSaveReqVO.setNickname(info.getName());
        userSaveReqVO.setDeptId(info.getDeptId());
        userSaveReqVO.setEmail(info.getEmail());
        userSaveReqVO.setMobile(info.getMobile());
        userSaveReqVO.setSex(info.getSex());
        ConfigDO configDO = configMapper.selectByKey("system.user.init-password");
        if (configDO == null) {
            userSaveReqVO.setPassword(null);
        } else {
            userSaveReqVO.setPassword(configDO.getValue());
        }
        adminUserService.createUser(userSaveReqVO);
    }

    /**
     * 组装新增人员信息DTO（核心映射逻辑）
     */
    private PersonInfoSaveReqVO buildNewPersonInfo(PersonEmployeeChanges item, ApprovalDO approvalDO) {
        PersonInfoSaveReqVO infoVO = new PersonInfoSaveReqVO();
        infoVO.setName(item.getName());
        infoVO.setIdCard(item.getIdCard());
        infoVO.setMobile(approvalDO.getPhone());

        // 性别：字典转换
        String sexValue = dictDataMapper.selectByDictTypeAndLabel("system_user_sex", item.getSex()).getValue();
        infoVO.setSex(Integer.valueOf(sexValue));

        // 部门
        // Long deptId = getDeptIdByAllName(item.getCurrentDept());
        infoVO.setDeptId(Long.valueOf(item.getCurrentDept()));

        // ---------- 教育经历 ----------
        PersonInfoEducationSaveReqVO eduVO = new PersonInfoEducationSaveReqVO();
        eduVO.setGraduationSchool(item.getGraduateSchool());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        eduVO.setGraduationDate(LocalDate.parse(approvalDO.getGraduationTime(), formatter));
        eduVO.setEducationLevel(approvalDO.getEducationBackground());
        eduVO.setMajor(approvalDO.getMajor());
        eduVO.setEducationFileList(parseAttachmentIds(approvalDO.getGraduationCertificateAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        eduVO.setDegreeFileList(parseAttachmentIds(approvalDO.getDegreeCertificateAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        infoVO.setEducationList(Collections.singletonList(eduVO));

        // ---------- 职称 ----------
        PersonInfoProfessionalTitleSaveReqVO titleVO = new PersonInfoProfessionalTitleSaveReqVO();
        titleVO.setTitle(approvalDO.getProfessionalTitle());
        titleVO.setTitleFileList(parseAttachmentIds(approvalDO.getTitleCertificateAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        infoVO.setProfessionalTitleList(Collections.singletonList(titleVO));

        // ---------- 职业资格证 ----------
        PersonInfoCertificateSaveReqVO certVO = new PersonInfoCertificateSaveReqVO();
        certVO.setCertificateFileList(parseAttachmentIds(approvalDO.getProfessionalQualificationAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        infoVO.setCertificateList(Collections.singletonList(certVO));

        // ---------- 各类附件ID ----------
        infoVO.setResumeFileList(parseAttachmentIds(approvalDO.getResumeAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));

        infoVO.setEmployeeCvFileList(parseAttachmentIds(approvalDO.getEmployeeResumeIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        infoVO.setIdCardFileList(parseAttachmentIds(approvalDO.getIdCardAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));
        infoVO.setPhysicalCheckFileList(parseAttachmentIds(approvalDO.getCheckupAttachmentIds()).stream()
                .map(id -> new FileRespVO().setId(id))
                .collect(Collectors.toList()));

        // ---------- 其他字段 ----------
        infoVO.setBankCardNumber(approvalDO.getCcbCardNumber());
        infoVO.setPhysicalExamResult("是".equals(approvalDO.getPhysicalExaminationQualified()));

        // ---------- 合同信息 ----------
        PersonInfoContractSaveReqVO contractVO = new PersonInfoContractSaveReqVO();
        contractVO.setContractType(approvalDO.getDispatchType());
        contractVO.setContractStartDate(approvalDO.getStartTime().toLocalDate());
        contractVO.setContractEndDate(approvalDO.getEndTime().toLocalDate());
        infoVO.setContractList(Collections.singletonList(contractVO));

        return infoVO;
    }

    /**
     * 处理内转/外转：仅更新人员所属部门
     */
    private void handleTransferEmployee(PersonEmployeeChanges item) {
        // Long deptId = getDeptIdByAllName(item.getCurrentDept());
        PersonInfoDO person = personInfoMapper.selectOne(
                new LambdaQueryWrapper<PersonInfoDO>().eq(PersonInfoDO::getIdCard, item.getIdCard()));
        if (person == null) {
            return;
            // throw new BusinessException("未找到身份证对应人员：" + item.getIdCard());
        }
        person.setDeptId(Long.valueOf(item.getCurrentDept()));
        personInfoMapper.updateById(person);
        adminUserMapper.update(new LambdaUpdateWrapper<AdminUserDO>()
                .set(AdminUserDO::getDeptId, item.getCurrentDept())
                .eq(AdminUserDO::getId, person.getId())
        );
    }

    /**
     * 处理人员状态变更（离职/退休）
     */
    private void handleDimissionEmployee(PersonEmployeeChanges item, String targetStatus) {
        PersonInfoDO person = personInfoMapper.selectOne(
                new LambdaQueryWrapper<PersonInfoDO>().eq(PersonInfoDO::getIdCard, item.getIdCard()));
        if (person == null) {
            return;
        }
        person.setStatus(targetStatus);
        personInfoMapper.updateById(person);
        adminUserMapper.update(new LambdaUpdateWrapper<AdminUserDO>()
                .set(AdminUserDO::getStatus, CommonStatusEnum.DISABLE.getStatus())
                .eq(AdminUserDO::getId, person.getId())
        );
    }

    /**
     * 根据部门全名查询部门ID（带校验）
     */
    private Long getDeptIdByAllName(String allName) {
        DeptDO dept = deptMapper.selectOne(
                new LambdaQueryWrapper<DeptDO>().eq(DeptDO::getAllName, allName));
        if (dept == null) {
            log.error("当前部门:{}不存在", allName);
            // throw exception(DEPT_NOT_FOUND);
            return null;
        }
        return dept.getId();
    }

    /**
     * 通用附件ID字符串解析：兼容 "[1,2,3]" 或 "1,2,3" 格式
     */
    private Set<Long> parseAttachmentIds(String idsStr) {
        return Optional.ofNullable(idsStr)
                .filter(s -> !s.isEmpty())
                .map(s -> s.replaceAll("[\\[\\]]", "").trim())
                .filter(s -> !s.isEmpty())
                .map(s -> Arrays.stream(s.split(","))
                        .map(String::trim)
                        .map(Long::parseLong)
                        .collect(Collectors.toSet()))
                .orElse(Collections.emptySet());
    }
}
