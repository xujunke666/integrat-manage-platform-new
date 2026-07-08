package cn.iocoder.yudao.module.person.service.hire;

import cn.hutool.core.util.StrUtil;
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
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireConditionRespVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HirePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireRespVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireConditionDO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;
import cn.iocoder.yudao.module.person.dal.mysql.hire.HireConditionMapper;
import cn.iocoder.yudao.module.person.dal.mysql.hire.HireMapper;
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
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.HIRE_NOT_EXISTS;

/**
 * 招聘管理 Service 实现类
 */
@Slf4j
@Service
@Validated
public class HireServiceImpl implements HireService {

    @Resource
    private HireConditionMapper hireConditionMapper;

    @Resource
    private HireMapper hireMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createHire(HireSaveReqVO createReqVO) {
        // 插入
        HireDO hire = BeanUtils.toBean(createReqVO, HireDO.class);
        hire.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        hire.setUserId(SecurityFrameworkUtils.getLoginUserId());
        hire.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        hire.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        hire.setCreateTime(LocalDateTime.now());
        hireMapper.insert(hire);
        if (ObjectUtils.isNotEmpty(createReqVO.getHireConditionList())) {
            List<HireConditionDO> hireConditionList = BeanUtils.toBean(createReqVO.getHireConditionList(), HireConditionDO.class);
            hireConditionList.forEach(item -> item.setHireId(hire.getId()));
            hireConditionMapper.insertBatch(hireConditionList);
        }
        // 返回
        return hire.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateHire(HireSaveReqVO updateReqVO) {
        // 校验存在
        validateHireExists(updateReqVO.getId());
        // 更新
        HireDO updateObj = BeanUtils.toBean(updateReqVO, HireDO.class);
        if (StringUtils.isEmpty(updateReqVO.getProcessInstanceId())) {
            updateObj.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        }

        hireMapper.updateById(updateObj);
        // 先全删掉，再重新添加
        hireConditionMapper.deleteByHireId(updateObj.getId());
        if (ObjectUtils.isNotEmpty(updateReqVO.getHireConditionList())) {
            List<HireConditionDO> hireConditionList = BeanUtils.toBean(updateReqVO.getHireConditionList(), HireConditionDO.class);
            hireConditionList.forEach(item -> item.setHireId(updateObj.getId()));
            hireConditionMapper.insertBatch(hireConditionList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteHire(Long id) {
        // 校验存在
        validateHireExists(id);
        // 删除
        hireMapper.deleteById(id);
        hireConditionMapper.delete(HireConditionDO::getHireId, id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteHireListByIds(List<Long> ids) {
        // 删除
        hireMapper.deleteByIds(ids);
        hireConditionMapper.deleteBatch(HireConditionDO::getHireId, ids);
    }


    private void validateHireExists(Long id) {
        if (hireMapper.selectById(id) == null) {
            throw exception(HIRE_NOT_EXISTS);
        }
    }

    @Override
    public HireRespVO getHire(Long id,String processInstanceId,String taskId) {
        if (StrUtil.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getHireRespVO(id));
        }
        return getHireRespVO(id);
    }

    private HireRespVO getHireRespVO(Long id) {
        HireDO hireDO = hireMapper.selectById(id);
        HireRespVO bean = BeanUtils.toBean(hireDO, HireRespVO.class);
        List<HireConditionDO> hireConditionList = hireConditionMapper.selectList(HireConditionDO::getHireId, bean.getId());
        bean.setHireConditionList(BeanUtils.toBean(hireConditionList, HireConditionRespVO.class));
        return bean;
    }

    @Override
    public PageResult<HireDO> getHirePage(HirePageReqVO pageReqVO) {
        return hireMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getApplyUnit()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitProjectForApproval(LoginUser loginUser, HireSaveReqVO submitReqVO) {
        try {
            // 1. 查询业务表是否存在记录
            LambdaQueryWrapper<HireDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(HireDO::getId, submitReqVO.getId());
            HireDO existHire = hireMapper.selectOne(lambdaQueryWrapper);

            HireDO hireVo = BeanUtils.toBean(submitReqVO, HireDO.class);

            if (existHire == null) {
                // 2. 新增数据
                log.info("新增人员招聘数据");
                hireVo.setUserId(loginUser.getId());
                hireVo.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                hireVo.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                hireVo.setCreateTime(LocalDateTime.now());
                hireVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                hireMapper.insert(hireVo);

                // 插入招聘条件
                if (ObjectUtils.isNotEmpty(submitReqVO.getHireConditionList())) {
                    List<HireConditionDO> hireConditionList = BeanUtils.toBean(submitReqVO.getHireConditionList(), HireConditionDO.class);
                    hireConditionList.forEach(item -> item.setHireId(hireVo.getId()));
                    hireConditionMapper.insertBatch(hireConditionList);
                }
            } else {
                // 3. 更新数据 - 检查是否已有进行中的流程
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existHire.getProcessStatus())) {
                    return CommonResult.error("该招聘申请正在审批中，请勿重复提交");
                }

                log.info("修改人员招聘数据");
                hireVo.setUpdateTime(LocalDateTime.now());
                hireVo.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                // 保留创建人信息，不覆盖
                hireVo.setCreator(existHire.getCreator());
                hireVo.setUserId(existHire.getUserId());
                hireVo.setDeptId(existHire.getDeptId());
                hireVo.setCreateTime(existHire.getCreateTime());
                // 重置审批状态
                hireVo.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                // 清空旧流程ID
                hireVo.setProcessInstanceId(null);

                hireMapper.updateById(hireVo);

                // 先全删掉，再重新添加招聘条件
                hireConditionMapper.deleteByHireId(submitReqVO.getId());
                if (ObjectUtils.isNotEmpty(submitReqVO.getHireConditionList())) {
                    List<HireConditionDO> hireConditionList = BeanUtils.toBean(submitReqVO.getHireConditionList(), HireConditionDO.class);
                    hireConditionList.forEach(item -> item.setHireId(submitReqVO.getId()));
                    hireConditionMapper.insertBatch(hireConditionList);
                }
            }

            // 4. 调用 BPM 引擎发起审批
            log.info("开始提交招聘审批流程，hireId={}", hireVo.getId());
            //  HashMap<String, Object> variables = new HashMap<>();
            // TODO 扩展，流程如果需要业务字段判断，则加入variables字段判断
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", hireVo.getDeptId());
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            reqDTO.setProcessDefinitionKey(BpmTableTypeEnum.RYZP.getType());
            reqDTO.setBusinessKey(String.valueOf(hireVo.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            // 5. 将流程ID保存到业务表
            hireVo.setProcessInstanceId(processInstanceId);
            hireMapper.updateById(hireVo);

            log.info("招聘审批流程提交成功，hireId={}, processInstanceId={}", hireVo.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("招聘审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    @Override
    public PageResult<HireDO> findPassHirePlanList(HirePageReqVO pageReqVO) {
        pageReqVO.setProcessStatus(ProcessStatusEnum.PASSED.getDesc());
        return hireMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getApplyUnit()));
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
        HireDO hireDO = hireMapper.selectOne(new LambdaQueryWrapper<HireDO>()
                .eq(HireDO::getProcessInstanceId, processInstanceId));

        if (hireDO == null) {
            return;
        }

        hireDO.setProcessStatus(status);
        hireDO.setUpdateTime(LocalDateTime.now());
        hireMapper.updateById(hireDO);
    }
}
