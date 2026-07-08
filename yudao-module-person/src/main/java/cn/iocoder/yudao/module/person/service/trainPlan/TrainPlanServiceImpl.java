package cn.iocoder.yudao.module.person.service.trainPlan;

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
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanRespVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.trainPlan.TrainPlanDO;
import cn.iocoder.yudao.module.person.dal.mysql.trainPlan.TrainPlanMapper;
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
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.TRAIN_PLAN_NOT_EXISTS;

/**
 * 人员培训计划审批 Service 实现类
 */
@Slf4j
@Service
@Validated
public class TrainPlanServiceImpl implements TrainPlanService {

    @Resource
    private FileService fileService;

    @Resource
    private TrainPlanMapper trainPlanMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createTrainPlan(TrainPlanSaveReqVO createReqVO) {
        // 插入
        TrainPlanDO trainPlan = BeanUtils.toBean(createReqVO, TrainPlanDO.class);
        trainPlan.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        trainPlan.setUserId(SecurityFrameworkUtils.getLoginUserId());
        trainPlan.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        trainPlan.setCreateTime(LocalDateTime.now());
        trainPlan.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        trainPlanMapper.insert(trainPlan);
        // 返回
        return trainPlan.getId();


    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateTrainPlan(TrainPlanSaveReqVO updateReqVO) {
        // 校验存在
        validateTrainPlanExists(updateReqVO.getId());
        // 更新
        TrainPlanDO updateObj = BeanUtils.toBean(updateReqVO, TrainPlanDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        updateObj.setUpdateTime(LocalDateTime.now());
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        }
        trainPlanMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTrainPlan(Long id) {
        // 校验存在
        validateTrainPlanExists(id);
        // 删除
        trainPlanMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTrainPlanListByIds(List<Long> ids) {
        // 删除
        trainPlanMapper.deleteByIds(ids);
    }


    private void validateTrainPlanExists(Long id) {
        if (trainPlanMapper.selectById(id) == null) {
            throw exception(TRAIN_PLAN_NOT_EXISTS);
        }
    }

    /**
     * 获得人员培训计划审批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 人员培训计划审批
     */
    @Override
    public TrainPlanRespVO getTrainPlan(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getTrainPlanRespVO(id));
        }
        return getTrainPlanRespVO(id);
    }

    public TrainPlanRespVO getTrainPlanRespVO(Long id) {
        TrainPlanDO trainPlanDO = trainPlanMapper.selectById(id);
        TrainPlanRespVO bean = BeanUtils.toBean(trainPlanDO, TrainPlanRespVO.class);
        if (ObjectUtils.isNotEmpty(bean)) {
            bean.setTrainPersonLinkList(fileService.getFiles(JSON.parseArray(trainPlanDO.getTrainPersonLinkIds())));
        }
        return bean;
    }

    @Override
    public PageResult<TrainPlanDO> getTrainPlanPage(TrainPlanPageReqVO pageReqVO) {
        return trainPlanMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getApplicantDept()));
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
        TrainPlanDO trainPlanDO = trainPlanMapper.selectOne(new LambdaQueryWrapper<TrainPlanDO>()
                .eq(TrainPlanDO::getProcessInstanceId, processInstanceId));

        if (trainPlanDO == null) {
            return;
        }

        trainPlanDO.setProcessStatus(status);
        trainPlanDO.setUpdateTime(LocalDateTime.now());
        trainPlanMapper.updateById(trainPlanDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitForApproval(LoginUser loginUser, TrainPlanSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<TrainPlanDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(TrainPlanDO::getId, submitReqVO.getId());
            TrainPlanDO existTrainPlan = trainPlanMapper.selectOne(lambdaQueryWrapper);

            TrainPlanDO trainPlanVo = BeanUtils.toBean(submitReqVO, TrainPlanDO.class);

            if (existTrainPlan == null) {
                log.info("新增人员培训计划审批数据");
                trainPlanVo.setUserId(loginUser.getId());
                trainPlanVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                trainPlanVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                trainPlanVo.setCreateTime(LocalDateTime.now());
                trainPlanVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                trainPlanMapper.insert(trainPlanVo);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existTrainPlan.getProcessStatus())) {
                    return CommonResult.error("该人员培训计划审批申请正在审批中，请勿重复提交");
                }

                log.info("修改人员培训计划审批数据");
                trainPlanVo.setUpdateTime(LocalDateTime.now());
                trainPlanVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                trainPlanVo.setCreator(existTrainPlan.getCreator());
                trainPlanVo.setUserId(existTrainPlan.getUserId());
                trainPlanVo.setDeptId(existTrainPlan.getDeptId());
                trainPlanVo.setCreateTime(existTrainPlan.getCreateTime());
                trainPlanVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                trainPlanVo.setProcessInstanceId(null);

                trainPlanMapper.updateById(trainPlanVo);
            }

            log.info("开始提交人员培训计划审批流程，trainPlanId={}", trainPlanVo.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());

            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.RYPX.getType());
            reqDTO.setBusinessKey(String.valueOf(trainPlanVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            trainPlanVo.setProcessInstanceId(processInstanceId);
            trainPlanMapper.updateById(trainPlanVo);

            log.info("人员培训计划审批流程提交成功，trainPlanId={}, processInstanceId={}", trainPlanVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("人员培训计划审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

}
