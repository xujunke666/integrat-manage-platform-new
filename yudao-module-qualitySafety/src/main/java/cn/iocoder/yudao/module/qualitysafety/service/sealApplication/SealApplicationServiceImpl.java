package cn.iocoder.yudao.module.qualitysafety.service.sealApplication;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.process.BpmProcessStatusEnum;
import cn.iocoder.yudao.module.bpm.enums.process.BpmTableTypeEnum;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationVo;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile.QualitySafetyFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.sealApplication.SealApplicationDO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile.QualitySafetyFileMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.sealApplication.SealApplicationMapper;
import cn.iocoder.yudao.module.qualitysafety.util.ProcessStatusEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUser;

@Slf4j
@Service
public class SealApplicationServiceImpl implements SealApplicationService {

    @Resource
    private SealApplicationMapper sealApplicationMapper;

    @Resource
    private QualitySafetyFileMapper qualitySafetyFileMapper;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    @Lazy
    private BpmPermissionChecker bpmPermissionChecker;

    @Override
    public Long createSealApplication(SealApplicationSaveReqVO createReqVO) {
        SealApplicationDO bean = BeanUtils.toBean(createReqVO, SealApplicationDO.class);
        bean.setCreateTime(LocalDateTime.now());
        bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        bean.setProcessStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());
        sealApplicationMapper.insert(bean);
        return bean.getId();
    }

    @Override
    public CommonResult<?> updateSealApplication(SealApplicationSaveReqVO createReqVO) {
        if (ObjectUtil.isEmpty(sealApplicationMapper.selectById(createReqVO.getId()))) {
            return CommonResult.error("暂无此条数据");
        }
        SealApplicationDO bean = BeanUtils.toBean(createReqVO, SealApplicationDO.class);
        sealApplicationMapper.updateById(bean);
        return CommonResult.success("修改成功");
    }

    @Override
    public CommonResult<?> deleteSealApplication(Long id) {
        if (ObjectUtil.isEmpty(sealApplicationMapper.selectById(id))) {
            return CommonResult.error("该条数据不存在");
        }
        sealApplicationMapper.deleteById(id);
        return CommonResult.success("删除成功");
    }

    @Override
    public SealApplicationRespVO getSealApplication(Long id) {
        SealApplicationDO supplierBasicInfoDo = sealApplicationMapper.selectById(id);
        return BeanUtils.toBean(supplierBasicInfoDo, SealApplicationRespVO.class);
    }
    @Override
    public SealApplicationRespVO findByProcessInstanceId(String processInstanceId) {
        if (StrUtil.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            bpmPermissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getApprovalDetails(processInstanceId));
        }
        return getApprovalDetails(processInstanceId);
    }

    private SealApplicationRespVO getApprovalDetails(String processInstanceId){
        SealApplicationDO supplierBasicInfoDo = sealApplicationMapper.selectOne(new LambdaQueryWrapper<SealApplicationDO>()
                .eq(SealApplicationDO::getProcessInstanceId, processInstanceId)
        );
        return BeanUtils.toBean(supplierBasicInfoDo, SealApplicationRespVO.class);
    }

    @Override
    public PageResult<SealApplicationRespVO> selectSealApplicationPage(SealApplicationPageReqVO createReqVO) {
        LambdaQueryWrapper<SealApplicationDO> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(createReqVO.getProjectName())) {
            queryWrapper.like(SealApplicationDO::getProjectName, createReqVO.getProjectName());
        }
        if (StringUtils.isNotEmpty(createReqVO.getContractName())) {
            queryWrapper.like(SealApplicationDO::getContractName, createReqVO.getContractName());
        }
        if (StringUtils.isNotEmpty(createReqVO.getProcessStatus())) {
            queryWrapper.like(SealApplicationDO::getProcessStatus, createReqVO.getProcessStatus());
        }
        queryWrapper.orderByDesc(SealApplicationDO::getCreateTime);
        IPage<SealApplicationDO> page = MyBatisUtils.buildPage(createReqVO);
        IPage<SealApplicationDO> supplierBasicInfoDoIPage = sealApplicationMapper.selectPage(page, queryWrapper);
        return new PageResult<>(BeanUtils.toBean(supplierBasicInfoDoIPage.getRecords(), SealApplicationRespVO.class), supplierBasicInfoDoIPage.getTotal());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> submitSealApplication(SealApplicationVo createReqVO) {
        try {
            // 1.先保存数据
            if (ObjectUtils.isNotEmpty(createReqVO.getAttachmentList())) {
                createReqVO.setAttachment(JSON.toJSONString(createReqVO.getAttachmentList()));
            }
            SealApplicationDO bean = BeanUtils.toBean(createReqVO, SealApplicationDO.class);
            if (ObjectUtils.isEmpty(createReqVO.getId())) {
                bean.setProcessStatus(BpmProcessStatusEnum.PENDING.getStatus());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setCreateTime(LocalDateTime.now());
                bean.setDeleted(Boolean.FALSE);
                sealApplicationMapper.insert(bean);
            } else {
                sealApplicationMapper.updateById(bean);
            }
            Long id = bean.getId();
            // 2.发起申请流程
            HashMap<String, Object> variables = new HashMap<>();
            // Map<String, Object> variables = createReqVO.getVariables();
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(getLoginUser().getId(),
                    new BpmProcessInstanceCreateReqDTO()
                            .setProcessDefinitionKey(BpmTableTypeEnum.XMBGL_ZLAQGL_SQYY.getType())
                            .setBusinessKey(String.valueOf(id))
                            .setVariables(variables));

            // 3.将工作流的编号，更新到申请模板中
            bean.setProcessInstanceId(processInstanceId);
            bean.setProcessStatus(BpmProcessStatusEnum.APPROVING.getStatus());
            bean.setDeleted(Boolean.FALSE);
            sealApplicationMapper.updateById(bean);
            // 新增成功后需要再质量安全文件改变该行状态
            Long qualitySafetyFileId = Long.valueOf((Integer) createReqVO.getAttachmentList().get(0).get("id"));
            qualitySafetyFileMapper.update(new LambdaUpdateWrapper<QualitySafetyFileDO>()
                    .set(QualitySafetyFileDO::getStatus, BpmProcessStatusEnum.APPROVING.getStatus())
                    .set(QualitySafetyFileDO::getProcessInstanceId, processInstanceId)
                    .in(QualitySafetyFileDO::getId, qualitySafetyFileId));
            return CommonResult.success("0");

        } catch (Exception e) {
            log.error("发起申请流程失败：{}", e.getMessage());
            throw new RuntimeException("提交审批失败: " + e.getMessage(), e);
        }
    }


    @Override
    public void updateStatusAndFormData(String status, String processInstanceId) {
        SealApplicationDO sealApplicationDO = sealApplicationMapper.selectOne(new LambdaQueryWrapper<SealApplicationDO>()
                .eq(SealApplicationDO::getProcessInstanceId, processInstanceId));
        if (sealApplicationDO == null) {
            return;
        }
        sealApplicationDO.setProcessStatus(status);
        sealApplicationDO.setUpdateTime(LocalDateTime.now());
        sealApplicationMapper.updateById(sealApplicationDO);
        if ("审批通过".equals(status)) {
            if (ObjectUtils.isNotEmpty(sealApplicationDO.getAttachment())) {
                List<Long> ids = new ArrayList<>();
                JSONArray jsonArray = JSON.parseArray(sealApplicationDO.getAttachment());
                jsonArray.forEach(array -> {
                    JSONObject jsonObject = JSONObject.parseObject(JSON.toJSONString(array));
                    Long id = jsonObject.getLong("id");
                    ids.add(id);
                });
                qualitySafetyFileMapper.update(new LambdaUpdateWrapper<QualitySafetyFileDO>()
                        .set(QualitySafetyFileDO::getStatus, status)
                        .in(QualitySafetyFileDO::getId, ids)
                );
            }
        }
    }
}
