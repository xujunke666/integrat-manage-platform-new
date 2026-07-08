package cn.iocoder.yudao.module.contract.service.reviewSign;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseRespVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.contractTree.ContractTreeDo;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;
import cn.iocoder.yudao.module.contract.dal.mysql.contractTree.ContractTreeMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSign.ReviewSignMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.summary.SummaryMapper;
import cn.iocoder.yudao.module.contract.enums.ProcessStatusEnum;
import cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants;
import cn.iocoder.yudao.module.contract.service.projectPurchase.ProjectPurchaseService;
import cn.iocoder.yudao.module.contract.util.GenerateNumUtil;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.REVIEW_SIGN_NOT_EXISTS;

/**
 * 合同审签单 Service 实现类
 */
@Service
@Validated
@Slf4j
public class ReviewSignServiceImpl implements ReviewSignService {

    @Resource
    private FileService fileService;

    @Resource
    private GenerateNumUtil generateNumUtil;

    @Resource
    private ContractTreeMapper contractTreeMapper;

    @Resource
    private ReviewSignMapper reviewSignMapper;

    @Resource
    private SummaryMapper summaryMapper;

    @Resource
    private ProjectPurchaseService projectPurchaseService;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    @Lazy
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private ContractTreeMapper menuContractMapper;

    @Resource
    @Lazy
    private BpmPermissionChecker bpmPermissionChecker;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReviewSign(ReviewSignSaveReqVO createReqVO) {
        String level = "";
        if (StringUtils.isNotEmpty(createReqVO.getBusinessClassify())) {
            ContractTreeDo contractTreeDo = contractTreeMapper.selectOne(new LambdaQueryWrapper<ContractTreeDo>()
                    .eq(ContractTreeDo::getName, createReqVO.getBusinessClassify().split(ProjectNumPrefixConstants.SPLIT_LINE.getDesc())[0])
            );
            if (ObjectUtils.isNotEmpty(contractTreeDo)) {
                level = contractTreeDo.getValue();
            }
        }
        //TODO 生成合同编号
        String projectNumber =
                ProjectNumPrefixConstants.SIGN_PREFIX.getDesc() + level + ProjectNumPrefixConstants.SPLIT_LINE.getDesc()
                        + generateNumUtil.getProjectNumber();
        createReqVO.setProjectNumber(projectNumber);

        // 插入
        ReviewSignDO reviewSign = BeanUtils.toBean(createReqVO, ReviewSignDO.class);
        reviewSign.setProcessStatus(ProcessStatusEnum.getByCode(1).getDesc());
        reviewSign.setUserId(SecurityFrameworkUtils.getLoginUserId());
        reviewSign.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        reviewSign.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        reviewSignMapper.insert(reviewSign);

        // 返回
        return reviewSign.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReviewSign(ReviewSignSaveReqVO updateReqVO) {
        // 校验存在
        validateReviewSignExists(updateReqVO.getId());
        // 更新
        ReviewSignDO updateObj = BeanUtils.toBean(updateReqVO, ReviewSignDO.class);
        reviewSignMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteReviewSign(Long id) {
        // 校验存在
        validateReviewSignExists(id);
        // 删除
        reviewSignMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteReviewSignListByIds(List<Long> ids) {
        // 删除
        reviewSignMapper.deleteByIds(ids);
    }


    private void validateReviewSignExists(Long id) {
        if (reviewSignMapper.selectById(id) == null) {
            throw exception(REVIEW_SIGN_NOT_EXISTS);
        }
    }

    @Override
    public ReviewSignRespVO getReviewSign(Long id,String processInstanceId) {
        if (StrUtil.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            bpmPermissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getDetails(id));
        }
        return getDetails(id);
    }

    private ReviewSignRespVO getDetails(Long id){
        ReviewSignDO reviewSignDO = reviewSignMapper.selectById(id);
        if (reviewSignDO == null) {
            throw exception(REVIEW_SIGN_NOT_EXISTS);
        }
        ReviewSignRespVO respVO = BeanUtils.toBean(reviewSignDO, ReviewSignRespVO.class);
        // 拼接附件，如果没有获取到数据则返回空数组
        respVO.setOfflineAttachmentLinkList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getOfflineAttachmentLinkIds()))).orElse(Collections.emptyList()));
        respVO.setContractReviewApprovalDraftList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getContractReviewApprovalDraftIds()))).orElse(Collections.emptyList()));
        respVO.setContractPendingReviewAttachmentList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getContractPendingReviewAttachmentIds()))).orElse(Collections.emptyList()));
        respVO.setStampedOriginalContractList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getStampedOriginalContractIds()))).orElse(Collections.emptyList()));
        respVO.setOpinionLegalCounselAttachmentList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getOpinionLegalCounselAttachmentIds()))).orElse(Collections.emptyList()));
        respVO.setAuthorizationLetterList(Optional.ofNullable(fileService.getFiles(JSON.parseArray(reviewSignDO.getAuthorizationLetterIds()))).orElse(Collections.emptyList()));
        return respVO;
    }

    @Override
    public CommonResult<?> selectAccumulateOutsourceAmountByProjectNumber(ReviewSignPageReqVO createReqVO) {
        List<ReviewSignDO> contractReviewSignDos = reviewSignMapper.selectList(new LambdaQueryWrapper<ReviewSignDO>()
                .eq(ReviewSignDO::getIsOtherContract, "1")
                .eq(ReviewSignDO::getProcessStatus, BpmTaskStatusEnum.APPROVE.getName())
                .eq(ReviewSignDO::getDeleted, false)
                .like(ReviewSignDO::getMainContractInformation, createReqVO.getProjectNumber())
        );
        BigDecimal count = BigDecimal.ZERO;
        count = contractReviewSignDos.stream()
                .map(item -> JSON.parseArray(item.getMainContractInformation()))
                .flatMap(jsonArray -> {
                    List<BigDecimal> list = new ArrayList<>();
                    for (int i = 0; i < jsonArray.size(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String amountStr = jsonObject.getString("currentOutsourceAmount");
                        if (StringUtils.isNotEmpty(amountStr)) {
                            try {
                                list.add(new BigDecimal(amountStr.trim()));
                            } catch (NumberFormatException e) {
                                // 忽略无效数字 其中可能别人填文字
                            }
                        }
                    }
                    return list.stream();
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("accumulateOutsourceAmount", count);
        return CommonResult.success(jsonObject);
    }

    @Override
    public PageResult<ReviewSignDO> getReviewSignPage(ReviewSignPageReqVO pageReqVO) {
        return reviewSignMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<String> createContractReviewSign(LoginUser loginUser, ReviewSignSaveReqVO createReqVO) {
        try {
            // 直接判断项目编号是否为空，为空证明是写完数据直接点提交审批，有值则是从详情进来
            ReviewSignDO bean;
            if (ObjectUtils.isEmpty(createReqVO.getId())) {
                String level = "";
                if (StringUtils.isNotEmpty(createReqVO.getBusinessClassify())) {
                    ContractTreeDo systemMenuContractDo = menuContractMapper.selectOne(new LambdaQueryWrapper<ContractTreeDo>()
                            .eq(ContractTreeDo::getName, createReqVO.getBusinessClassify().split("-")[0])
                    );
                    if (ObjectUtils.isNotEmpty(systemMenuContractDo)) {
                        level = systemMenuContractDo.getValue();
                    }
                }
                //TODO 合同编号生成规则
                String projectNumber = ProjectNumPrefixConstants.SIGN_PREFIX.getDesc() + level + ProjectNumPrefixConstants.SPLIT_LINE.getDesc()
                                + generateNumUtil.getProjectNumber();
                createReqVO.setProjectNumber(projectNumber);

                bean = BeanUtils.toBean(createReqVO, ReviewSignDO.class);
                bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
                bean.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
                int result = reviewSignMapper.insert(bean);
                if (result <= 0) {
                    return CommonResult.error("createProjectReviewConsultation-提交审批失败");
                }
            } else {
                bean = BeanUtils.toBean(createReqVO, ReviewSignDO.class);
            }
            String id = String.valueOf(bean.getId());

            // 2.发起申请流程
            HashMap<String, Object> variables = new HashMap<>();
            //业务分类：走不同的流程
            String businessClassify = bean.getBusinessClassify();
            String businessType = "";
            if (businessClassify.contains("-")){
                int index = businessClassify.indexOf("-");
                if (index > 0) {
                    businessType = businessClassify.substring(0, index);
                } else {
                    businessType = businessClassify;
                }
            }else {
                businessType = businessClassify;
            }
            variables.put("businessType", businessType);
            //生产单位-项目负责人
//            variables.put("projectLeaderId", bean.getProjectLeaderId());
            //生产单位-部门负责人
            variables.put("deptId", SecurityFrameworkUtils.getLoginUserDeptId());
            //是否需要法人代表签字
            variables.put("isCorporationSign", bean.getIsCorporationSign());
            //是否会议 根据是否会议的值来走对应的条件分支
            variables.put("isAttendMeeting", bean.getIsAttendMeeting());
            //封装审批数据
            BpmProcessInstanceCreateReqDTO reqDTO = new BpmProcessInstanceCreateReqDTO();
            reqDTO.setProcessDefinitionKey("HTGL-SQD");
            reqDTO.setBusinessKey(String.valueOf(id));
            reqDTO.setVariables(variables);
            //发起审批
            String processInstanceId = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), reqDTO);

            // 3.将工作流的编号，更新到申请模板中
            bean.setProcessInstanceId(processInstanceId);
            bean.setProcessStatus(BpmTaskStatusEnum.RUNNING.getName());
            reviewSignMapper.updateById(bean);
            return CommonResult.success("提交审批成功");
        } catch (Exception e) {
            log.error("发起申请流程失败：{}", e.getMessage());
            throw new RuntimeException("提交审批失败:" + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatusAndFormData(String status, String processInstanceId) {
        log.info("updateStatusAndFormData - processInstanceId={}, status={}", processInstanceId, status);

        ReviewSignDO reviewSignDO = reviewSignMapper.selectOne(new LambdaQueryWrapper<ReviewSignDO>()
                .eq(ReviewSignDO::getProcessInstanceId, processInstanceId));

        if (ObjUtil.isEmpty(reviewSignDO)) {
            log.warn("ReviewSignDO is null, processInstanceId={}", processInstanceId);
            return;
        }

        reviewSignDO.setProcessStatus(status);
        reviewSignDO.setUpdateTime(LocalDateTime.now());
        reviewSignMapper.updateById(reviewSignDO);

        if ("审批通过".equals(status)) {
            saveContractSummary(reviewSignDO);
        }

        log.info("updateStatusAndFormData - 更新成功，processInstanceId={}", processInstanceId);
    }

    private void saveContractSummary(ReviewSignDO reviewSignDO) {
        String projectType = "";
        if (ObjectUtils.isNotEmpty(reviewSignDO) && StringUtils.isNotEmpty(reviewSignDO.getOnlineAttachmentLink())) {
            LambdaQueryWrapper<ProjectPurchaseDO> wrapper = new LambdaQueryWrapper<>();
            if (reviewSignDO.getOnlineAttachmentLink().contains("CG")) {
                wrapper.eq(ProjectPurchaseDO::getAutoGenNumber, reviewSignDO.getOnlineAttachmentLink());
            } else {
                wrapper.eq(ProjectPurchaseDO::getProjectNumber, reviewSignDO.getOnlineAttachmentLink());
            }
            ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(wrapper);
            if (projectPurchaseDo != null) {
                projectType = projectPurchaseDo.getProjectType();
            }
        }

        SummaryDO summaryDO = new SummaryDO();
        summaryDO.setProjectType(projectType);

        // 合同编号
        if (StringUtils.isNotEmpty(reviewSignDO.getProjectNumber())) {
            summaryDO.setContractNumber(reviewSignDO.getProjectNumber());
        }

        // 合同名称和项目名
        if (StringUtils.isNotEmpty(reviewSignDO.getProjectName())) {
            summaryDO.setContractName(reviewSignDO.getProjectName());
            summaryDO.setProjectName(reviewSignDO.getProjectName());
        }

        // 合同承办人
        if (StringUtils.isNotEmpty(reviewSignDO.getOrganizePerson())) {
            summaryDO.setOrganizePerson(reviewSignDO.getOrganizePerson());
        }

        // 项目类别
        if (StringUtils.isNotEmpty(reviewSignDO.getProjectCategory())) {
            summaryDO.setProjectCategory(reviewSignDO.getProjectCategory());
        }

        // 合同金额（转换为BigDecimal）
        if (StringUtils.isNotEmpty(reviewSignDO.getContractAmount())) {
            try {
                summaryDO.setContractAmount(new BigDecimal(reviewSignDO.getContractAmount()));
            } catch (NumberFormatException e) {
                log.warn("合同金额转换失败: amount={}", reviewSignDO.getContractAmount());
            }
        }

        // 委托单位（签约方名称）
        if (StringUtils.isNotEmpty(reviewSignDO.getContractSignName())) {
            summaryDO.setClientOrganization(reviewSignDO.getContractSignName());
        }

        // 合同主要内容
        if (StringUtils.isNotEmpty(reviewSignDO.getMainContent())) {
            summaryDO.setContractMainContent(reviewSignDO.getMainContent());
        }

        // 履约期限
        if (ObjectUtils.isNotEmpty(reviewSignDO.getContractExecStartTime()) &&
                ObjectUtils.isNotEmpty(reviewSignDO.getContractExecEndTime())) {
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String date1 = reviewSignDO.getContractExecStartTime().format(formatter);
            String date2 = reviewSignDO.getContractExecEndTime().format(formatter);
            summaryDO.setPerformanceDeadline(date1 + " - " + date2);
        }

        // 费用及付款方式
        if (StringUtils.isNotEmpty(reviewSignDO.getPayMethod())) {
            summaryDO.setFeesPaymentTerms(reviewSignDO.getPayMethod());
        }

        // 合同签订日期
        if (ObjectUtils.isNotEmpty(reviewSignDO.getContractSignTime())) {
            summaryDO.setContractSignDate(reviewSignDO.getContractSignTime());
        }

        // 用户ID
        if (ObjectUtils.isNotEmpty(reviewSignDO.getUserId())) {
            summaryDO.setUserId(reviewSignDO.getUserId());
        }

        // 部门ID
        if (ObjectUtils.isNotEmpty(reviewSignDO.getDeptId())) {
            summaryDO.setDeptId(reviewSignDO.getDeptId());
        }

        summaryDO.setCreateTime(LocalDateTime.now());
        Integer contractSummary = summaryMapper.insert(summaryDO);
        if (contractSummary < 0) {
            throw new RuntimeException("向contract_summary表插入数据出错");
        }
        log.info("合同审签单审批通过，向合同汇总插入数据成功，contractNumber={}", summaryDO.getContractNumber());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void writeBackFields(Long id, Map<String, Object> fields) {
        if (id == null || fields == null || fields.isEmpty()) {
            return;
        }
        // 1. 读出当前记录,反射给字段赋值
        ReviewSignDO record = reviewSignMapper.selectById(id);
        if (record == null) {
            log.warn("[writeBackFields] 业务记录不存在, id={}", id);
            return;
        }
        for (Map.Entry<String, Object> entry : fields.entrySet()) {
            String fieldName = entry.getKey();
            Object value = entry.getValue();
            // 类型归一化:文件 ID 数组 → 逗号分隔字符串(Yudao 附件存储约定)
            Object normalized = normalizeFieldValue(fieldName, value);
            try {
                BeanUtil.setProperty(record, fieldName, normalized);
                log.info("[writeBackFields] 字段 {} = {} (原值类型 {})", fieldName, normalized,
                        value == null ? "null" : value.getClass().getSimpleName());
            } catch (Exception e) {
                log.warn("[writeBackFields] 设置字段 {} 失败, value={}, normalized={}", fieldName, value, normalized, e);
            }
        }
        record.setUpdateTime(LocalDateTime.now());
        int rows = reviewSignMapper.updateById(record);
        log.info("[writeBackFields] 回写完成, id={}, fields={}, rows={}", id, fields.keySet(), rows);
    }

    /**
     * 字段值类型归一化:把 processVariables 里拿到的值转成 ReviewSignDO 字段能 setProperty 的形式
     * <ul>
     *   <li>Map/FileRespVO 对象 → 优先取 id 字段(Yudao 附件存储约定:字段名以 Ids 结尾,存逗号分隔的 id 字符串),否则取 url</li>
     *   <li>Collection → 递归归一化每个元素,逗号拼接(配合字段名以 Ids 结尾)</li>
     *   <li>其他 → 原值</li>
     * </ul>
     */
    private Object normalizeFieldValue(String fieldName, Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Map) {
            Map<?, ?> m = (Map<?, ?>) value;
            // 优先取 id(Yudao 附件存储约定)
            Object id = m.get("id");
            if (id != null) {
                return id.toString();
            }
            // 回退取 url
            Object url = m.get("url");
            if (url != null) {
                return url.toString();
            }
            return value;
        }
        if (value instanceof Collection) {
            // Yudao 附件存储约定:合同模块字段名以 Ids 结尾,存 JSON 数组字符串(如 [4695])
            // FcDesigner FileUpload 控件 v-model 给的值可能是 ["4703"] 字符串数组(单值场景)
            // 也可能是 [{id,url,name}] 对象数组,这里统一转成 [Long] 再 JSON 化
            List<Long> ids = new java.util.ArrayList<>();
            for (Object item : (Collection<?>) value) {
                // 数字字符串 → Long
                if (item instanceof Number) {
                    ids.add(((Number) item).longValue());
                    continue;
                }
                if (item instanceof CharSequence) {
                    String s = item.toString().trim();
                    try {
                        ids.add(Long.parseLong(s));
                    } catch (NumberFormatException e) {
                        log.warn("[writeBackFields] 字段 {} 集合元素无法转 Long: {}", fieldName, s);
                    }
                    continue;
                }
                // 对象数组(Map/FileRespVO) → 取 id 字段
                if (item instanceof Map) {
                    Object id = ((Map<?, ?>) item).get("id");
                    if (id != null) {
                        try {
                            ids.add(Long.parseLong(id.toString()));
                        } catch (NumberFormatException e) {
                            log.warn("[writeBackFields] 字段 {} Map.id 无法转 Long: {}", fieldName, id);
                        }
                    }
                }
            }
            return JsonUtils.toJsonString(ids);
        }
        return value;
    }
}
