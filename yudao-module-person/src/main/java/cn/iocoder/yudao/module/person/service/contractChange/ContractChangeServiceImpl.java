package cn.iocoder.yudao.module.person.service.contractChange;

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
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.ContractChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableOne;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableTwo;
import cn.iocoder.yudao.module.person.dal.dataobject.info.*;
import cn.iocoder.yudao.module.person.dal.mysql.contractChange.ContractChangeMapper;
import cn.iocoder.yudao.module.person.dal.mysql.contractChange.PersonContractRenewalChangeTableOneMapper;
import cn.iocoder.yudao.module.person.dal.mysql.contractChange.PersonContractRenewalChangeTableTwoMapper;
import cn.iocoder.yudao.module.person.dal.mysql.info.*;
import cn.iocoder.yudao.module.person.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.dal.mysql.dept.DeptMapper;
import cn.iocoder.yudao.module.system.dal.mysql.dict.DictDataMapper;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.CONTRACT_CHANGE_NOT_EXISTS;

/**
 * 劳动合同续订变更 Service 实现类
 */
@Slf4j
@Service
@Validated
public class ContractChangeServiceImpl implements ContractChangeService {

    @Resource
    private PersonContractRenewalChangeTableOneMapper oneMapper;

    @Resource
    private PersonContractRenewalChangeTableTwoMapper twoMapper;

    @Resource
    private ContractChangeMapper contractChangeMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private PersonInfoMapper personInfoMapper;
    @Resource
    private PersonInfoContractMapper personInfoContractMapper;
    @Resource
    private DeptMapper deptMapper;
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
    private DictDataMapper dictDataMapper;
    @Resource
    private DeptService deptService;
    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createContractChange(ContractChangeSaveReqVO createReqVO) {
        // 插入
        ContractChangeDO contractChange = BeanUtils.toBean(createReqVO, ContractChangeDO.class);
        if (StringUtils.isNotEmpty(createReqVO.getYearMonth())) {
            String[] split = createReqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            contractChange.setYearMonth(searchParam);
        }
        contractChange.setProcessStatus("待提交");
        contractChange.setUserId(SecurityFrameworkUtils.getLoginUserId());
        contractChange.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        contractChange.setCreateTime(LocalDateTime.now());
        contractChange.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        contractChange.setFillTableDate(LocalDateTime.now());
        contractChangeMapper.insert(contractChange);
        saveData(createReqVO, contractChange);
        // 返回
        return contractChange.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateContractChange(ContractChangeSaveReqVO updateReqVO) {
        // 校验存在
        validateContractChangeExists(updateReqVO.getId());
        // 更新
        ContractChangeDO updateObj = BeanUtils.toBean(updateReqVO, ContractChangeDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setFillTableDate(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        }
        contractChangeMapper.updateById(updateObj);
        // 先全删掉，再重新添加
        oneMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableOne>()
                .eq(PersonContractRenewalChangeTableOne::getPersonContractRenewalChangeId, updateObj.getId()));
        twoMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                .eq(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, updateObj.getId()));
        if (ObjectUtils.isNotEmpty(updateReqVO.getOldTableData())) {
            List<PersonContractRenewalChangeTableOne> ones = updateReqVO.getOldTableData();
            ones.forEach(item -> {
                PersonInfoDO personInfoDO = personInfoMapper.selectOne(new LambdaQueryWrapper<PersonInfoDO>()
                                // .select(PersonInfoDO::getDeptName)
                                .eq(PersonInfoDO::getName, item.getName())
                        // .eq(PersonInfoDO::getBirthDate, item.getBirthday())
                );
                if (ObjectUtils.isNotEmpty(personInfoDO)) {
                    item.setDeptId(personInfoDO.getDeptId());
                }
                item.setPersonContractRenewalChangeId(updateObj.getId());
            });
            oneMapper.insert(ones);
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getNewTableData())) {
            List<PersonContractRenewalChangeTableTwo> twos = updateReqVO.getNewTableData();
            twos.forEach(item -> {
                PersonInfoDO personInfoDO = personInfoMapper.selectOne(new LambdaQueryWrapper<PersonInfoDO>()
                        // .select(PersonInfoDO::getName)
                        .eq(PersonInfoDO::getName, item.getName())
                );
                if (ObjectUtils.isNotEmpty(personInfoDO)) {
                    item.setDeptId(personInfoDO.getDeptId());
                }
                item.setPersonContractRenewalChangeId(updateObj.getId());
            });
            twoMapper.insert(twos);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteContractChange(Long id) {
        // 校验存在
        validateContractChangeExists(id);
        // 删除
        contractChangeMapper.deleteById(id);
        // 先全删掉，再重新添加
        oneMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableOne>()
                .eq(PersonContractRenewalChangeTableOne::getPersonContractRenewalChangeId, id));
        twoMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>().
                eq(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteContractChangeListByIds(List<Long> ids) {
        // 删除
        contractChangeMapper.deleteByIds(ids);
        // 先全删掉，再重新添加
        oneMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableOne>()
                .in(PersonContractRenewalChangeTableOne::getPersonContractRenewalChangeId, ids));
        twoMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>().
                in(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, ids));
    }


    private void validateContractChangeExists(Long id) {
        if (contractChangeMapper.selectById(id) == null) {
            throw exception(CONTRACT_CHANGE_NOT_EXISTS);
        }
    }

    @Override
    public ContractChangeRespVO getContractChange(Long id) {
        ContractChangeDO contractChangeDO = contractChangeMapper.selectById(id);
        ContractChangeRespVO bean = BeanUtils.toBean(contractChangeDO, ContractChangeRespVO.class);
        if (ObjectUtils.isNotEmpty(bean)) {
            List<PersonContractRenewalChangeTableOne> ones = oneMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableOne>().eq(PersonContractRenewalChangeTableOne::getPersonContractRenewalChangeId, bean.getId()));
            List<PersonContractRenewalChangeTableTwo> twos = twoMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>().eq(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, bean.getId()));
            bean.setOldTableData(ones);
            bean.setNewTableData(twos);
        }
        return bean;
    }

    @Override
    public PageResult<ContractChangeDO> getContractChangePage(ContractChangePageReqVO pageReqVO) {
        return contractChangeMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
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
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        if ("审批不通过".equals(status) || "已取消".equals(status)) {
            List<PersonContractRenewalChangeTableTwo> personContractRenewalChangeTableTwos = twoMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                    .eq(PersonContractRenewalChangeTableTwo::getProcessInstanceId, processInstanceId)
            );
            twoMapper.update(new LambdaUpdateWrapper<PersonContractRenewalChangeTableTwo>()
                    .eq(PersonContractRenewalChangeTableTwo::getProcessInstanceId, processInstanceId)
                    .set(PersonContractRenewalChangeTableTwo::getProcessReason, reason)
                    .set(PersonContractRenewalChangeTableTwo::getProcessStatus, status)

            );
        }

        if ("审批通过".equals(status)) {
            List<PersonContractRenewalChangeTableTwo> personContractRenewalChangeTableTwos = twoMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                    .eq(PersonContractRenewalChangeTableTwo::getProcessInstanceId, processInstanceId)
            );
            personContractRenewalChangeTableTwos.forEach(item -> {
                PersonInfoContractDO personInfoContractDO = new PersonInfoContractDO();
                personInfoContractDO.setPersonId(item.getPersonId());
                personInfoContractDO.setContractType(item.getNewContractYpe());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                personInfoContractDO.setContractEndDate(
                        parseDateSafely(item.getNewContractEndDate(), formatter)
                );
                personInfoContractDO.setContractStartDate(
                        parseDateSafely(item.getNewContractStartDate(), formatter)
                );
                personInfoContractDO.setRemark(item.getChangeReason());
                personInfoContractMapper.insert(personInfoContractDO);
            });
            personContractRenewalChangeTableTwos.forEach(item -> {
                item.setProcessReason(reason);
                item.setProcessStatus(BpmProcessStatusEnum.APPROVED.getStatus());
            });
            twoMapper.updateById(personContractRenewalChangeTableTwos);
            contractChangeMapper.update(new LambdaUpdateWrapper<ContractChangeDO>()
                    .set(ContractChangeDO::getProcessStatus, BpmProcessStatusEnum.APPROVED.getStatus())
                    .set(ContractChangeDO::getUpdateTime, LocalDateTime.now())
                    .eq(ContractChangeDO::getId, personContractRenewalChangeTableTwos.get(0).getPersonContractRenewalChangeId())

            )
            ;
        }

    }

    // 封装一个安全转换方法
    private LocalDate parseDateSafely(String dateStr, DateTimeFormatter formatter) {
        if (StringUtils.isBlank(dateStr)) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, formatter);
        } catch (DateTimeParseException e) {
            log.error("日期解析失败: {}", dateStr, e);
            return null;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, ContractChangeSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<ContractChangeDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ContractChangeDO::getId, submitReqVO.getId());
            ContractChangeDO existContractChange = contractChangeMapper.selectOne(lambdaQueryWrapper);

            ContractChangeDO contractChangeVo = BeanUtils.toBean(submitReqVO, ContractChangeDO.class);

            if (existContractChange == null) {
                log.info("新增劳动合同续订变更数据");
                if (StringUtils.isNotEmpty(submitReqVO.getYearMonth())) {
                    String[] split = submitReqVO.getYearMonth().split("-");
                    String searchParam = split[0] + "年" + split[1] + "月";
                    contractChangeVo.setYearMonth(searchParam);
                }
                contractChangeVo.setUserId(loginUser.getId());
                contractChangeVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                contractChangeVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                contractChangeVo.setCreateTime(LocalDateTime.now());
                contractChangeVo.setFillTableDate(LocalDateTime.now());
                contractChangeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                contractChangeMapper.insert(contractChangeVo);

                saveData(submitReqVO, contractChangeVo);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existContractChange.getProcessStatus())) {
                    return CommonResult.error("该劳动合同续订变更申请正在审批中，请勿重复提交");
                }

                log.info("修改劳动合同续订变更数据");
                contractChangeVo.setUpdateTime(LocalDateTime.now());
                contractChangeVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                contractChangeVo.setCreator(existContractChange.getCreator());
                contractChangeVo.setUserId(existContractChange.getUserId());
                contractChangeVo.setDeptId(existContractChange.getDeptId());
                contractChangeVo.setCreateTime(existContractChange.getCreateTime());
                contractChangeVo.setFillTableDate(LocalDateTime.now());
                contractChangeVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                contractChangeVo.setProcessInstanceId(null);

                contractChangeMapper.updateById(contractChangeVo);

                oneMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableOne>()
                        .eq(PersonContractRenewalChangeTableOne::getPersonContractRenewalChangeId, contractChangeVo.getId()));
                twoMapper.delete(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                        .eq(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, contractChangeVo.getId()));
                saveData(submitReqVO, contractChangeVo);
            }

            log.info("开始提交劳动合同续订变更审批流程，contractChangeId={}", contractChangeVo.getId());

            // 根据部门ID进行数据过滤
            List<PersonContractRenewalChangeTableTwo> two = twoMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                    .eq(PersonContractRenewalChangeTableTwo::getPersonContractRenewalChangeId, contractChangeVo.getId())
            );
            Map<Long, List<PersonContractRenewalChangeTableTwo>> changeGroup = two.stream()
                    .collect(Collectors.groupingBy(PersonContractRenewalChangeTableTwo::getDeptId));
            changeGroup.forEach((deptId, list) -> {
                HashMap<String, Object> variables = new HashMap<>();
                variables.put("deptId", deptId);
                BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
                reqDTO.setVariables(variables);
                reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.LGHT.getType());
                reqDTO.setBusinessKey(String.valueOf(list.get(0).getId()));
                // reqDTO.setBusinessKey(String.valueOf(contractChangeVo.getId() + "-" + new Random().nextInt()));
                String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
                log.info("劳动合同续订变更审批流程提交成功，deptId={}, processInstanceId={}", deptId, processInstanceId);

                changeGroup.get(deptId).forEach(item -> item.setProcessInstanceId(processInstanceId));
                // list.forEach(item -> item.setProcessInstanceId(processInstanceId));
            });
            two.forEach(item -> item.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus()));
            twoMapper.updateById(two);
            // contractChangeVo.setProcessInstanceId(processInstanceId);
            // contractChangeMapper.updateById(contractChangeVo);

            return CommonResult.success("创建成功");
        } catch (Exception e) {
            log.error("劳动合同续订变更审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    private void saveData(ContractChangeSaveReqVO submitReqVO, ContractChangeDO contractChangeVo) {
        List<PersonContractRenewalChangeTableOne> one = submitReqVO.getOldTableData();
        if (ObjectUtils.isNotEmpty(one)) {
            List<PersonContractRenewalChangeTableOne> ones = submitReqVO.getOldTableData();
            ones.forEach(item -> {
                PersonInfoDO personInfoDO = personInfoMapper.selectOne(new LambdaQueryWrapper<PersonInfoDO>()
                                .eq(PersonInfoDO::getId, item.getPersonId())
                        // .eq(PersonInfoDO::getBirthDate, item.getBirthday())
                );
                if (ObjectUtils.isNotEmpty(personInfoDO)) {
                    item.setDeptId(personInfoDO.getDeptId());
                }
                item.setPersonContractRenewalChangeId(contractChangeVo.getId());
                item.setId(null);
            });
        }
        oneMapper.insert(one);
        List<PersonContractRenewalChangeTableTwo> two = submitReqVO.getNewTableData();
        if (ObjectUtils.isNotEmpty(two)) {
            List<PersonContractRenewalChangeTableTwo> twos = submitReqVO.getNewTableData();
            twos.forEach(item -> {
                PersonInfoDO personInfoDO = personInfoMapper.selectOne(new LambdaQueryWrapper<PersonInfoDO>()
                        .eq(PersonInfoDO::getId, item.getPersonId())
                );
                if (ObjectUtils.isNotEmpty(personInfoDO)) {
                    item.setDeptId(personInfoDO.getDeptId());
                }
                item.setPersonContractRenewalChangeId(contractChangeVo.getId());
                item.setId(null);
            });
        }
        twoMapper.insert(two);
    }


    @Override
    @DataPermission(enable = false)
    public CommonResult<?> findContractChangeList(ChangeSaveReqVO changeSaveReqVO) {
        // 获取当前日期
        LocalDate now = LocalDate.now();
        // 本月第一天
        LocalDate firstDay = now.withDayOfMonth(1);
        // 本月最后一天
        LocalDate lastDay = now.withDayOfMonth(now.lengthOfMonth());

        // 先查出区间内的 person_id
        LambdaQueryWrapper<PersonInfoContractDO> inWrapper = new LambdaQueryWrapper<>();
        inWrapper.between(PersonInfoContractDO::getContractEndDate, firstDay, lastDay)
                .eq(PersonInfoContractDO::getDeleted, false)
                .select(PersonInfoContractDO::getPersonId);
        List<Object> inList = personInfoContractMapper.selectObjs(inWrapper);

// 再查出区间外有合同的 person_id（排除掉）
        LambdaQueryWrapper<PersonInfoContractDO> outWrapper = new LambdaQueryWrapper<>();
        outWrapper.lt(PersonInfoContractDO::getContractEndDate, firstDay)  // 在区间之前
                .or()
                .gt(PersonInfoContractDO::getContractEndDate, lastDay)      // 在区间之后
                .eq(PersonInfoContractDO::getDeleted, false)
                .select(PersonInfoContractDO::getPersonId);
        List<Object> outList = personInfoContractMapper.selectObjs(outWrapper);

        // 取差集：在区间内但不在区间外
        Set<Long> resultIds = inList.stream()
                .map(o -> (Long) o)
                .filter(id -> !outList.contains(id))
                .collect(Collectors.toSet());

        ContractChangeRespVO respVO = new ContractChangeRespVO();
        if (ObjectUtils.isNotEmpty(resultIds)) {
            List<PersonInfoDO> personInfos = personInfoMapper.selectByIds(resultIds);
            if (ObjectUtils.isNotEmpty(personInfos)) {
                respVO = new ContractChangeRespVO();
                List<PersonContractRenewalChangeTableOne> saveList = new ArrayList<>(500);

                personInfos.forEach(personInfo -> {
                    PersonContractRenewalChangeTableOne tableOne = new PersonContractRenewalChangeTableOne();
                    BeanUtils.copyProperties(personInfo, tableOne);
                    tableOne.setSex(getSexLabel(Integer.valueOf(tableOne.getSex())));
                    if (StringUtils.isNotEmpty(personInfo.getIdCard())) {
                        // 身份证提取生日（统一写法）
                        if (personInfo.getIdCard() != null && personInfo.getIdCard().length() == 18) {
                            String d = personInfo.getIdCard().substring(6, 14);
                            tableOne.setBirthday(d.substring(0, 4) + "-" + d.substring(4, 6) + "-" + d.substring(6, 8));

                        }
                    }

                    tableOne.setNationality(personInfo.getNativePlace());
                    PersonInfoRespVO infoRespVO = getInfo(personInfo.getId());
                    // 学历信息
                    if (ObjectUtils.isNotEmpty(infoRespVO)) {
                        List<PersonInfoEducationRespVO> eduList = infoRespVO.getEducationList();
                        if (eduList != null && !eduList.isEmpty()) {
                            PersonInfoEducationRespVO latest = eduList.stream()
                                    .max(Comparator.comparing(PersonInfoEducationRespVO::getGraduationDate))
                                    .orElse(null);
                            if (latest != null) {
                                // 毕业学校
                                tableOne.setSchool(latest.getGraduationSchool());
                                tableOne.setGraduationDate(ObjectUtils.isNotEmpty(latest.getGraduationDate()) ? latest.getGraduationDate().toString() : null);
                                tableOne.setEducation(latest.getEducationLevel());
                                tableOne.setMajor(latest.getMajor());
                            }
                        }

                        // 职称
                        List<PersonInfoProfessionalTitleRespVO> titleList = infoRespVO.getProfessionalTitleList();
                        if (titleList != null && !titleList.isEmpty()) {
                            PersonInfoProfessionalTitleRespVO latest = titleList.stream()
                                    .max(Comparator.comparing(PersonInfoProfessionalTitleRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                tableOne.setTitle(latest.getTitle());
                            }
                        }

                        // 合同
                        List<PersonInfoContractRespVO> contractList = infoRespVO.getContractList();
                        if (contractList != null && !contractList.isEmpty()) {
                            PersonInfoContractRespVO latest = contractList.stream()
                                    .max(Comparator.comparing(PersonInfoContractRespVO::getCreateTime))
                                    .orElse(null);
                            if (latest != null) {
                                // 原合同类型
                                tableOne.setContractType(latest.getContractType());
                                // 合同期限
                                if (ObjectUtils.isNotEmpty(latest.getContractStartDate()) && ObjectUtils.isNotEmpty(latest.getContractEndDate())) {
                                    tableOne.setContractPeriod(latest.getContractStartDate().toString() + "-" + latest.getContractEndDate().toString());
                                }

                                // 合同截止日期
                                tableOne.setContractEndDate(latest.getContractEndDate().toString());
                            }
                        }
                        DeptDO deptDO = deptMapper.selectById(infoRespVO.getDeptId());
                        if (ObjectUtils.isNotEmpty(deptDO)) {
                            // 原合同所在单位
                            tableOne.setOriginalCompany(deptDO.getAllName());
                            tableOne.setDeptId(deptDO.getId());
                        }
                        tableOne.setPersonId(personInfo.getId());
                        saveList.add(tableOne);
                    }

                });
                respVO.setOldTableData(saveList);
            }
        }
        return CommonResult.success(respVO);
    }

    @Override
    public CommonResult<?> findApproveContractChangeList(ChangeSaveReqVO changeSaveReqVO) {
        if (ObjectUtils.isNotEmpty(changeSaveReqVO.getProcessInstanceId())) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(changeSaveReqVO.getProcessInstanceId(), SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> permissionFindApproveContractChangeList(changeSaveReqVO));
        }
        return permissionFindApproveContractChangeList(changeSaveReqVO);
    }


    public CommonResult<?> permissionFindApproveContractChangeList(ChangeSaveReqVO changeSaveReqVO) {
        List<PersonContractRenewalChangeTableTwo> twos = Collections.emptyList();
        if (ObjectUtils.isNotEmpty(changeSaveReqVO.getProcessInstanceId())) {
            twos = twoMapper.selectList(new LambdaQueryWrapper<PersonContractRenewalChangeTableTwo>()
                    .eq(PersonContractRenewalChangeTableTwo::getProcessInstanceId, changeSaveReqVO.getProcessInstanceId())
            );
        }
        return CommonResult.success(twos);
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

    private String getSexLabel(Integer sex) {
        if (sex == null) return "";
        DictDataDO dict = dictDataMapper.selectByDictTypeAndValue("system_user_sex", String.valueOf(sex));
        return dict != null ? dict.getLabel() : "";
    }
}
