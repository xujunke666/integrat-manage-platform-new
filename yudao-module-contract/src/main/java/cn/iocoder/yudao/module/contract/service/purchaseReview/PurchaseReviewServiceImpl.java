package cn.iocoder.yudao.module.contract.service.purchaseReview;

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
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.purchaseReview.PurchaseReviewMapper;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.VEHICLE_PURCHASE_REVIEW_NOT_EXISTS;
import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.CGXM;

@Service
@Validated
@Slf4j
public class PurchaseReviewServiceImpl implements PurchaseReviewService {

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private PurchaseReviewMapper vehiclePurchaseReviewMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createVehiclePurchaseReview(PurchaseReviewSaveReqVO createReqVO) {
        String projectNumber = ProjectNumPrefixConstants.CGXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        PurchaseReviewDO vehiclePurchaseReview = BeanUtils.toBean(createReqVO, PurchaseReviewDO.class);
        // 手动处理日期转换（支持多种格式）
        vehiclePurchaseReview.setContractSignDate(parseDateTime(createReqVO.getContractSignDate()));
        // 处理 declarationDate
        if (createReqVO.getDeclarationDate() != null) {
            vehiclePurchaseReview.setDeclarationDate(parseDateTime(createReqVO.getDeclarationDate()));
        }
        vehiclePurchaseReview.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        // 处理 createTime
        if (createReqVO.getCreateTime() != null) {
            vehiclePurchaseReview.setCreateTime(parseDateTime(createReqVO.getCreateTime()));
        } else {
            vehiclePurchaseReview.setCreateTime(LocalDateTime.now());
        }
        vehiclePurchaseReview.setUpdateTime(LocalDateTime.now());
        vehiclePurchaseReview.setUserId(SecurityFrameworkUtils.getLoginUserId());
        vehiclePurchaseReview.setAutoGenNumber(projectNumber);
        vehiclePurchaseReviewMapper.insert(vehiclePurchaseReview);

        saveProjectPurchaseData(createReqVO, projectNumber);

        return vehiclePurchaseReview.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateVehiclePurchaseReview(PurchaseReviewSaveReqVO updateReqVO) {
        validateVehiclePurchaseReviewExists(updateReqVO.getId());
        // 查询原有数据，保留 createTime
        PurchaseReviewDO existingData = vehiclePurchaseReviewMapper.selectById(updateReqVO.getId());
        PurchaseReviewDO updateObj = BeanUtils.toBean(updateReqVO, PurchaseReviewDO.class);
        // 手动处理日期转换
        if (StringUtils.isNotEmpty(updateReqVO.getContractSignDate())) {
            String dateStr = updateReqVO.getContractSignDate().trim();

            LocalDateTime contractSignDate;

            if (dateStr.length() == 10) {
                // yyyy-MM-dd
                LocalDate localDate = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                contractSignDate = localDate.atStartOfDay();
            } else {
                // yyyy-MM-dd HH:mm:ss
                contractSignDate = LocalDateTime.parse(
                        dateStr,
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                );
            }

            updateObj.setContractSignDate(contractSignDate);
        } else {
            updateObj.setContractSignDate(null);
        }
        // 处理 declarationDate
        if (updateReqVO.getDeclarationDate() != null) {
            updateObj.setDeclarationDate(parseDateTime(updateReqVO.getDeclarationDate()));
        }
        // 保留原有的 createTime 不变
        updateObj.setCreateTime(existingData.getCreateTime());
        // 更新 updateTime 为当前时间
        updateObj.setUpdateTime(LocalDateTime.now());
        vehiclePurchaseReviewMapper.updateById(updateObj);

        editProjectPurchaseData(updateReqVO);
    }

    @Override
    public void deleteVehiclePurchaseReview(Long id) {
        validateVehiclePurchaseReviewExists(id);
        vehiclePurchaseReviewMapper.deleteById(id);
    }

    @Override
    public void deleteVehiclePurchaseReviewListByIds(List<Long> ids) {
        vehiclePurchaseReviewMapper.deleteByIds(ids);
    }

    private void validateVehiclePurchaseReviewExists(Long id) {
        if (vehiclePurchaseReviewMapper.selectById(id) == null) {
            throw exception(VEHICLE_PURCHASE_REVIEW_NOT_EXISTS);
        }
    }

    @Override
    public PurchaseReviewDO getVehiclePurchaseReview(Long id) {
        return vehiclePurchaseReviewMapper.selectById(id);
    }

    @Override
    public PageResult<PurchaseReviewDO> getVehiclePurchaseReviewPage(PurchaseReviewPageReqVO pageReqVO) {
        return vehiclePurchaseReviewMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitVehiclePurchaseReviewForApproval(LoginUser loginUser, PurchaseReviewSaveReqVO vehiclePurchaseReviewVo) {
        PurchaseReviewDO bean;
        String projectNumber = ProjectNumPrefixConstants.CGXM_PREFIX.getDesc() + generateNumUtil.getProjectNumber();
        try {
            if (ObjectUtils.isEmpty(vehiclePurchaseReviewVo.getId())) {
                bean = BeanUtils.toBean(vehiclePurchaseReviewVo, PurchaseReviewDO.class);
                // 手动处理日期转换
                if (StringUtils.isNotEmpty(vehiclePurchaseReviewVo.getContractSignDate())) {
                    String dateStr = vehiclePurchaseReviewVo.getContractSignDate().trim();

                    LocalDateTime contractSignDate;

                    if (dateStr.length() == 10) {
                        // yyyy-MM-dd
                        LocalDate localDate = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        contractSignDate = localDate.atStartOfDay();
                    } else {
                        // yyyy-MM-dd HH:mm:ss
                        contractSignDate = LocalDateTime.parse(
                                dateStr,
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                        );
                    }
                    bean.setContractSignDate(contractSignDate);
                } else {
                    bean.setContractSignDate(null);  // 明确设置为 null
                }
                // 处理 declarationDate
                if (vehiclePurchaseReviewVo.getDeclarationDate() != null) {
                    bean.setDeclarationDate(parseDateTime(vehiclePurchaseReviewVo.getDeclarationDate()));
                }
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                // 处理 createTime
                if (vehiclePurchaseReviewVo.getCreateTime() != null) {
                    bean.setCreateTime(parseDateTime(vehiclePurchaseReviewVo.getCreateTime()));
                } else {
                    bean.setCreateTime(LocalDateTime.now());
                }
                bean.setUpdateTime(LocalDateTime.now());
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setAutoGenNumber(projectNumber);
                vehiclePurchaseReviewMapper.insert(bean);
            } else {
                // 查询原有数据，保留 createTime
                PurchaseReviewDO existingData = vehiclePurchaseReviewMapper.selectById(vehiclePurchaseReviewVo.getId());
                bean = BeanUtils.toBean(vehiclePurchaseReviewVo, PurchaseReviewDO.class);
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
            //总工-副总工
            String engineer = bean.getEngineer();
            //2057294828733169664,2057293961317548032
            String[] split = engineer.split(",");
            variables.put("engineerId", split[0]);
            variables.put("viceEngineerId", split[1]);
            //封装审批数据
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(CGXM.getDesc());
            reqDTO.setBusinessKey(String.valueOf(id));
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);
            bean.setProcessInstanceId(processInstanceId);
            vehiclePurchaseReviewMapper.updateById(bean);

            ProjectPurchaseDO source = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                    .eq(ProjectPurchaseDO::getAutoGenNumber, bean.getAutoGenNumber()).eq(ProjectPurchaseDO::getDeleted, false)
            );
            if (ObjectUtils.isNotEmpty(source)) {
                projectPurchaseMapper.deleteById(source);
            }
            ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                    .projectType(CGXM.getDesc())
                    .projectNumber(bean.getProjectNumber())
                    .projectName(vehiclePurchaseReviewVo.getProjectName())
                    .processStatus(BpmTaskStatusEnum.RUNNING.getName())
                    .processStartTime(System.currentTimeMillis())
                    .processInstanceId(processInstanceId)
                    .autoGenNumber(bean.getAutoGenNumber())
                    .build();

            if (ObjectUtils.isNotEmpty(vehiclePurchaseReviewVo.getProjectLeaderId())) {
                projectPurchaseDo.setProjectLeaderId(vehiclePurchaseReviewVo.getProjectLeaderId());
            }
            if (ObjectUtils.isNotEmpty(vehiclePurchaseReviewVo.getProjectLeaderName())) {
                projectPurchaseDo.setProjectLeaderName(vehiclePurchaseReviewVo.getProjectLeaderName());
            }
            if (ObjectUtils.isNotEmpty(vehiclePurchaseReviewVo.getContractAmount())) {
                projectPurchaseDo.setProjectAmount(vehiclePurchaseReviewVo.getContractAmount());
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, String processInstanceId) {
        log.info("updateStatusAndFormData - processInstanceId={}, status={}", processInstanceId, status);

        PurchaseReviewDO reviewDO = vehiclePurchaseReviewMapper.selectOne(new LambdaQueryWrapper<PurchaseReviewDO>()
                .eq(PurchaseReviewDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewDO)) {
            log.warn("VehiclePurchaseReviewDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewDO.setProcessStatus(status);
        reviewDO.setUpdateTime(LocalDateTime.now());
        vehiclePurchaseReviewMapper.updateById(reviewDO);

        Long processEndTime = null;
        if (!"审批中".equals(status)) {
            processEndTime = System.currentTimeMillis();
        }
        projectPurchaseMapper.updateStatusByTypeNumber(processInstanceId, status, processEndTime);

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveProjectPurchaseData(PurchaseReviewSaveReqVO createReqVO, String projectNumber) {
        ProjectPurchaseDO projectPurchaseDo = ProjectPurchaseDO.builder()
                .projectType(CGXM.getDesc())
                .projectNumber(projectNumber)
                .projectName(createReqVO.getProjectName())
                .processStatus(ProcessStatusEnum.getByCode(1).getDesc())
                .autoGenNumber(projectNumber)
                .build();
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderId())) {
            projectPurchaseDo.setProjectLeaderId(createReqVO.getProjectLeaderId());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getProjectLeaderName())) {
            projectPurchaseDo.setProjectLeaderName(createReqVO.getProjectLeaderName());
        }
        if (ObjectUtils.isNotEmpty(createReqVO.getContractAmount())) {
            projectPurchaseDo.setProjectAmount(createReqVO.getContractAmount());
        }
        projectPurchaseDo.setUserId(SecurityFrameworkUtils.getLoginUserId());
        projectPurchaseDo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        projectPurchaseDo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseDo.setCreateTime(LocalDateTime.now());
        projectPurchaseMapper.insert(projectPurchaseDo);
    }

    @Transactional(rollbackFor = Exception.class)
    public void editProjectPurchaseData(PurchaseReviewSaveReqVO updateReqVO) {
        ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(new LambdaQueryWrapper<ProjectPurchaseDO>()
                .eq(ProjectPurchaseDO::getAutoGenNumber, updateReqVO.getAutoGenNumber())
        );
        if (StringUtils.isNotEmpty(updateReqVO.getAutoGenNumber())) {
            projectPurchaseDo.setProjectNumber(updateReqVO.getProjectNumber());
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
        if (ObjectUtils.isNotEmpty(updateReqVO.getContractAmount())) {
            projectPurchaseDo.setProjectAmount(updateReqVO.getContractAmount());
        }
        projectPurchaseDo.setUpdateTime(LocalDateTime.now());
        projectPurchaseDo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        projectPurchaseMapper.updateById(projectPurchaseDo);
    }

    /**
     * 解析日期时间字符串，支持多种格式
     * @param dateStr 日期字符串（支持 yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss 格式）
     * @return LocalDateTime 对象，如果解析失败返回 null
     */
    private LocalDateTime parseDateTime(String dateStr) {
        if (StringUtils.isEmpty(dateStr)) {
            return null;
        }
        // 定义支持的日期格式
        String[] patterns = {"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd"};

        for (String pattern : patterns) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
                if (pattern.equals("yyyy-MM-dd")) {
                    // 如果只有日期，默认时间为 00:00:00
                    return LocalDateTime.parse(dateStr + " 00:00:00", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                }
                return LocalDateTime.parse(dateStr, formatter);
            } catch (Exception e) {
                // 尝试下一个格式
                continue;
            }
        }
        return null;
    }
}
