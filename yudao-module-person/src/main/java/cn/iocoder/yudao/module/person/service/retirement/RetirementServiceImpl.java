package cn.iocoder.yudao.module.person.service.retirement;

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
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementRespVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;
import cn.iocoder.yudao.module.person.dal.mysql.retirement.RetirementMapper;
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
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.RETIREMENT_NOT_EXISTS;

/**
 * 退休员工审核 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class RetirementServiceImpl implements RetirementService {

    @Resource
    private FileService fileService;

    @Resource
    private RetirementMapper retirementMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private DeptService deptService;

    @Resource
    private BpmPermissionChecker permissionChecker;

    @Override
    public Long createRetirement(RetirementSaveReqVO createReqVO) {
        // 插入
        RetirementDO retirement = BeanUtils.toBean(createReqVO, RetirementDO.class);
        retirementMapper.insert(retirement);

        // 返回
        return retirement.getId();
    }

    @Override
    public void updateRetirement(RetirementSaveReqVO updateReqVO) {
        // 校验存在
        validateRetirementExists(updateReqVO.getId());
        // 更新
        RetirementDO updateObj = BeanUtils.toBean(updateReqVO, RetirementDO.class);
        retirementMapper.updateById(updateObj);
    }

    @Override
    public void deleteRetirement(Long id) {
        // 校验存在
        validateRetirementExists(id);
        // 删除
        retirementMapper.deleteById(id);
    }

    @Override
    public void deleteRetirementListByIds(List<Long> ids) {
        // 删除
        retirementMapper.deleteByIds(ids);
    }


    private void validateRetirementExists(Long id) {
        if (retirementMapper.selectById(id) == null) {
            throw exception(RETIREMENT_NOT_EXISTS);
        }
    }

    /**
     * 获得退休员工审核
     *
     * @param id                编号
     * @param processInstanceId
     * @return 退休员工审核
     */
    @Override
    public RetirementRespVO getRetirement(Long id, String processInstanceId) {
        if (StringUtils.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            permissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getRetirementRespVO(id));
        }
        return getRetirementRespVO(id);
    }

    public RetirementRespVO getRetirementRespVO(Long id) {
        RetirementDO retirementDO = retirementMapper.selectById(id);
        RetirementRespVO bean = BeanUtils.toBean(retirementDO, RetirementRespVO.class);
        // 拼接附件
        bean.setAttachmentOneList(fileService.getFiles(JSON.parseArray(retirementDO.getAttachmentOneIds())));
        bean.setAttachmentTwoList(fileService.getFiles(JSON.parseArray(retirementDO.getAttachmentTwoIds())));
        bean.setAttachmentThreeList(fileService.getFiles(JSON.parseArray(retirementDO.getAttachmentThreeIds())));
        return bean;
    }

    @Override
    public PageResult<RetirementDO> getRetirementPage(RetirementPageReqVO pageReqVO) {
        return retirementMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptUnitName()));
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
    public CommonResult<String> submitForApproval(LoginUser loginUser, RetirementSaveReqVO submitReqVO) {
        try {
            LambdaQueryWrapper<RetirementDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(RetirementDO::getId, submitReqVO.getId());
            RetirementDO existRetirement = retirementMapper.selectOne(lambdaQueryWrapper);

            RetirementDO retirementVO = BeanUtils.toBean(submitReqVO, RetirementDO.class);

            if (existRetirement == null) {
                log.info("新增退休管理数据");
                retirementVO.setUserId(loginUser.getId());
                retirementVO.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                retirementVO.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                retirementVO.setCreateTime(LocalDateTime.now());
                retirementVO.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());

                retirementMapper.insert(retirementVO);
            } else {
                if (BpmProcessStatusEnum.APPROVING.getStatus().equals(existRetirement.getProcessStatus())) {
                    return CommonResult.error("该退休申请正在审批中，请勿重复提交");
                }

                log.info("修改退休管理数据");
                retirementVO.setUpdateTime(LocalDateTime.now());
                retirementVO.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                retirementVO.setCreator(existRetirement.getCreator());
                retirementVO.setUserId(existRetirement.getUserId());
                retirementVO.setDeptId(existRetirement.getDeptId());
                retirementVO.setCreateTime(existRetirement.getCreateTime());
                retirementVO.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
                retirementVO.setProcessInstanceId(null);

                retirementMapper.updateById(retirementVO);
            }

            log.info("开始提交退休管理审批流程，retirementId={}", retirementVO.getId());
            Map<String, Object> variables = submitReqVO.getVariables();
            variables.put("deptId", submitReqVO.getDeptUnitName());


            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setVariables(variables);
            // 根据调岗类型选择对应的流程定义Key
            String processKey = BpmTableTypeEnum.TXGL.getType();
            reqDTO.setProcessDefinitionKey(processKey);
            reqDTO.setBusinessKey(String.valueOf(retirementVO.getId()));

            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            retirementVO.setProcessInstanceId(processInstanceId);
            retirementMapper.updateById(retirementVO);

            log.info("退休管理审批流程提交成功，jobTransferId={}, processInstanceId={}", retirementVO.getId(), processInstanceId);
            return CommonResult.success(processInstanceId);
        } catch (Exception e) {
            log.error("退休管理审批流程提交失败", e);
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId) {
        RetirementDO retirementDO = retirementMapper.selectOne(new LambdaQueryWrapper<RetirementDO>()
                .eq(RetirementDO::getProcessInstanceId, processInstanceId));

        if (retirementDO == null) {
            return;
        }

        retirementDO.setProcessStatus(status);
        retirementDO.setUpdateTime(LocalDateTime.now());
        retirementDO.setProcessEndTime(LocalDate.now());
        retirementMapper.updateById(retirementDO);
    }
}
