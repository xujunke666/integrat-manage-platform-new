package cn.iocoder.yudao.module.contract.service.projectPurchase;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.utils.BpmPermissionChecker;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchasePageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseSaveReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoRespVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision.ReviewSupervisionDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewManagement.ReviewManagementMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewResearch.ReviewResearchMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSign.ReviewSignMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSupervision.ReviewSupervisionMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewconSultation.ReviewConsultationMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewenginEeringSupervision.ReviewEngineeringSupervisionMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.purchaseReview.PurchaseReviewMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.tenderInfo.TenderInfoMapper;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.person.service.info.PersonInfoService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.PROJECT_PURCHASE_NOT_EXISTS;

/**
 * 合同管理-项目/采购评审 Service 实现类
 */
@Service
@Validated
@Slf4j
public class ProjectPurchaseServiceImpl implements ProjectPurchaseService {

    @Resource
    private FileService fileService;

    @Resource
    private TenderInfoMapper vehicleTenderInfoMapper;

    @Resource
    private PurchaseReviewMapper vehiclePurchaseReviewMapper;

    @Resource
    private ReviewConsultationMapper projectReviewConsultationMapper;

    @Resource
    private ReviewEngineeringSupervisionMapper projectReviewEngineeringSupervisionMapper;

    @Resource
    private ReviewManagementMapper projectReviewManagementMapper;

    @Resource
    private ReviewResearchMapper projectReviewResearchMapper;

    @Resource
    private ReviewSupervisionMapper projectReviewSupervisionMapper;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private ReviewSignMapper reviewSignMapper;

    @Resource
    @Lazy
    private BpmPermissionChecker bpmPermissionChecker;

    private static final String TBXM = "HTGL-TBXM";
    private static final String CGXM = "HTGL-CGXM";
    private static final String GCJL = "HTGL-GCJL";
    private static final String JDPG = "HTGL-JDPG";
    private static final String KYXM = "HTGL-KYXM";
    private static final String XMGL = "HTGL-XMGL";
    private static final String ZXXM = "HTGL-ZXXM";
    private static final String NOT_FOUND_MESSAGE = "表单数据不存在";

    // 查询策略
    private final Map<String, Function<String, Object>> QUERY_STRATEGIES = new HashMap<>();
    // 删除策略
    private final Map<String, Function<String, Integer>> DELETE_STRATEGIES = new HashMap<>();
    // BPM策略（可根据需要扩展）
    private final Map<String, Function<String, Object>> SELECT_BPM = new HashMap<>();

    @PostConstruct
    public void initStrategies() {
        // 初始化查询策略
        initQueryStrategies();
        // 初始化删除策略
        initDeleteStrategies();
        // 初始化更新策略（示例）
        initBpmSelectStrategies();
    }

    private void initQueryStrategies() {
        QUERY_STRATEGIES.put(TBXM, this::queryTenderInfo);
        QUERY_STRATEGIES.put(CGXM, this::queryPurchaseReview);
        QUERY_STRATEGIES.put(GCJL, this::queryEngineeringSupervision);
        QUERY_STRATEGIES.put(JDPG, this::querySupervision);
        QUERY_STRATEGIES.put(KYXM, this::queryResearch);
        QUERY_STRATEGIES.put(XMGL, this::queryManagement);
        QUERY_STRATEGIES.put(ZXXM, this::queryConsultation);
    }

    private void initDeleteStrategies() {
        DELETE_STRATEGIES.put(TBXM, this::deleteTenderInfo);
        DELETE_STRATEGIES.put(CGXM, this::deletePurchaseReview);
        DELETE_STRATEGIES.put(GCJL, this::deleteEngineeringSupervision);
        DELETE_STRATEGIES.put(JDPG, this::deleteSupervision);
        DELETE_STRATEGIES.put(KYXM, this::deleteResearch);
        DELETE_STRATEGIES.put(XMGL, this::deleteManagement);
        DELETE_STRATEGIES.put(ZXXM, this::deleteConsultation);
    }

    private void initBpmSelectStrategies() {
        SELECT_BPM.put(TBXM, this::queryTenderInfoByBpmId);
        SELECT_BPM.put(CGXM, this::queryPurchaseReviewByBpmId);
        SELECT_BPM.put(GCJL, this::queryEngineeringSupervisionByBpmId);
        SELECT_BPM.put(JDPG, this::querySupervisionByBpmId);
        SELECT_BPM.put(KYXM, this::queryResearchByBpmId);
        SELECT_BPM.put(XMGL, this::queryManagementByBpmId);
        SELECT_BPM.put(ZXXM, this::queryConsultationByBpmId);
    }


    @Override
    public Long createProjectPurchase(ProjectPurchaseSaveReqVO createReqVO) {
        // 插入
        ProjectPurchaseDO projectPurchase = BeanUtils.toBean(createReqVO, ProjectPurchaseDO.class);
        projectPurchaseMapper.insert(projectPurchase);

        // 返回
        return projectPurchase.getId();
    }

    @Override
    public void updateProjectPurchase(ProjectPurchaseSaveReqVO updateReqVO) {
        // 校验存在
        validateProjectPurchaseExists(updateReqVO.getId());
        // 更新
        ProjectPurchaseDO updateObj = BeanUtils.toBean(updateReqVO, ProjectPurchaseDO.class);
        projectPurchaseMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> deleteProjectPurchase(Long id) {
        // 校验存在
        validateProjectPurchaseExists(id);
        ProjectPurchaseDO project = projectPurchaseMapper.selectById(id);
        // 删除
        projectPurchaseMapper.deleteById(id);
        // 根据项目类型删除子表记录
        String projectType = project.getProjectType();
        String projectNumber = project.getProjectNumber();
        Integer subDeleteCount = DELETE_STRATEGIES.getOrDefault(projectType, this::deleteNone)
                .apply(projectNumber);
        // 记录操作日志
        logOperation("DELETE", project, projectType, subDeleteCount);

        // 返回结果
        return buildDeleteResult(subDeleteCount);
    }

    @Override
    public void deleteProjectPurchaseListByIds(List<Long> ids) {
        // 删除
        projectPurchaseMapper.deleteByIds(ids);
    }


    private void validateProjectPurchaseExists(Long id) {
        if (projectPurchaseMapper.selectById(id) == null) {
            throw exception(PROJECT_PURCHASE_NOT_EXISTS);
        }
    }

    @Override
    public Object getProjectPurchase(Long id,String processInstanceId) {
        if (StrUtil.isNotBlank(processInstanceId)) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            bpmPermissionChecker.checkGlobalViewPermission(processInstanceId, SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getDetails(id));
        }
        return getDetails(id);
    }

    private Object getDetails(Long id){
        ProjectPurchaseDO projectPurchaseDO = projectPurchaseMapper.selectById(id);
        if (ObjectUtils.isEmpty(projectPurchaseDO)) {
            return new Object();
        }
        return selectProjectPurchaseDetailById(BeanUtils.toBean(projectPurchaseDO, ProjectPurchaseRespVO.class));
    }

    @Override
    public PageResult<ProjectPurchaseDO> getProjectPurchasePage(ProjectPurchasePageReqVO pageReqVO) {
        // 处理日期范围查询 - 将字符串日期转换为时间戳
        handleDateRange(pageReqVO);
        return projectPurchaseMapper.selectPage(pageReqVO);
    }

    /**
     * 处理日期查询，将字符串日期转换为时间戳
     * - 只输入 processStartTime：查询该日期 00:00:00 之后的数据
     * - 只输入 processEndTime：查询该日期 23:59:59 之前的数据
     * - 同时输入两者：查询中间的数据
     */
    private void handleDateRange(ProjectPurchasePageReqVO pageReqVO) {
        // 处理流程发起时间（开始时间）
        if (StrUtil.isNotBlank(pageReqVO.getProcessStartTime())) {
            java.time.LocalDate date = java.time.LocalDate.parse(pageReqVO.getProcessStartTime());
            // 开始时间：日期的 00:00:00
            long startTime = date.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
            pageReqVO.setProcessStartTimeTs(startTime);
        }
        // 处理流程结束时间
        if (StrUtil.isNotBlank(pageReqVO.getProcessEndTime())) {
            java.time.LocalDate date = java.time.LocalDate.parse(pageReqVO.getProcessEndTime());
            // 结束时间：日期的 23:59:59
            long endTime = date.atTime(23, 59, 59).atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
            pageReqVO.setProcessEndTimeTs(endTime);
        }
    }

    /**
     * 将字符串日期转换为当天的时间范围（00:00:00 到 23:59:59）
     * @param dateStr 日期（格式：yyyy-MM-dd）
     * @return 时间戳数组 [当天开始时间, 当天结束时间]
     */
    private Long[] convertDateToDayRange(String dateStr) {
        try {
            java.time.LocalDate date = java.time.LocalDate.parse(dateStr);
            
            // 当天开始时间：00:00:00
            long startTime = date.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
            // 当天结束时间：23:59:59
            long endTime = date.atTime(23, 59, 59).atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
            
            return new Long[]{startTime, endTime};
        } catch (Exception e) {
            log.warn("日期转换失败: date={}, error={}", dateStr, e.getMessage());
            return null;
        }
    }

    @Override
    public Object selectProjectPurchaseDetailById(ProjectPurchaseRespVO projectPurchaseVo) {
        // 查询项目基本信息
        String projectNumber = StrUtil.isNotEmpty(projectPurchaseVo.getAutoGenNumber())
                ? projectPurchaseVo.getAutoGenNumber()
                : projectPurchaseVo.getProjectNumber();

        LambdaQueryWrapper<ProjectPurchaseDO> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotEmpty(projectPurchaseVo.getAutoGenNumber())) {
            wrapper.eq(ProjectPurchaseDO::getAutoGenNumber, projectNumber);
        } else {
            wrapper.eq(ProjectPurchaseDO::getProjectNumber, projectNumber);
        }

        ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(wrapper);

        if (ObjectUtils.isEmpty(projectPurchaseDo)) {
            throw exception(PROJECT_PURCHASE_NOT_EXISTS);
        }

        // 根据项目类型查询详情
        String projectType = projectPurchaseDo.getProjectType();

        Object result = QUERY_STRATEGIES.getOrDefault(projectType, this::queryNotFound)
                .apply(projectNumber);


        switch (projectType) {
            case TBXM:
                return BeanUtils.toBean(result, TenderInfoRespVO.class);
            case CGXM:
                return BeanUtils.toBean(result, PurchaseReviewRespVO.class);
            case GCJL:
                return BeanUtils.toBean(result, ReviewEngineeringSupervisionRespVO.class);
            case JDPG:
                return BeanUtils.toBean(result, ReviewSupervisionRespVO.class);
            case KYXM:
                return BeanUtils.toBean(result, ReviewResearchRespVO.class);
            case XMGL:
                return BeanUtils.toBean(result, ReviewManagementRespVO.class);
            case ZXXM:
                return BeanUtils.toBean(result, ReviewConsultationRespVO.class);
            default:
                return result;
        }
    }

    @Override
    public CommonResult<?> selectProjectPurchaseDetailByBpmId(ProjectPurchaseRespVO projectPurchaseVo) {
        if (StrUtil.isNotBlank(projectPurchaseVo.getProcessInstanceId())) {
            // 1. 是否有权查看？(没权限底层直接抛异常拦截了)
            bpmPermissionChecker.checkGlobalViewPermission(projectPurchaseVo.getProcessInstanceId(), SecurityFrameworkUtils.getLoginUserId());
            // 2. 通过，放行查数据库！
            return DataPermissionUtils.executeIgnore(() -> getApprovalDetails(projectPurchaseVo));
        }
        return getApprovalDetails(projectPurchaseVo);
    }

    private CommonResult<?> getApprovalDetails(ProjectPurchaseRespVO projectPurchaseVo){
        // 根据项目类型查询详情
        String projectType = projectPurchaseVo.getProjectType();
        String bpmId = projectPurchaseVo.getProcessInstanceId();

        Object result = SELECT_BPM.getOrDefault(projectType, this::queryNotFoundByBpmId)
                .apply(bpmId);

        return CommonResult.success(result);
    }

    @Override
    public CommonResult<?> selectDistinctProjectName(ProjectPurchaseRespVO projectPurchaseVo) {
        List<ProjectPurchaseDO> projectPurchaseDos = projectPurchaseMapper.selectList(new LambdaQueryWrapper<ProjectPurchaseDO>()
                .like(ProjectPurchaseDO::getProjectName, projectPurchaseVo.getProjectName())
                .eq(ProjectPurchaseDO::getDeleted, false)
        );
        List<String> collect = projectPurchaseDos.stream()
                .map(ProjectPurchaseDO::getProjectName)
                .distinct()
                .collect(Collectors.toList());
        return CommonResult.success(collect);
    }

    // 查询方法
    private Object queryTenderInfo(String projectNumber) {
        TenderInfoDO source = vehicleTenderInfoMapper.selectOne(
                new LambdaQueryWrapper<TenderInfoDO>()
                        .eq(TenderInfoDO::getProjectNumber, projectNumber).eq(TenderInfoDO::getDeleted, "0"));
        TenderInfoRespVO bean = BeanUtils.toBean(source, TenderInfoRespVO.class);
        // 拼接附件
        bean.setTenderDocumentsList(fileService.getFiles(JSON.parseArray(source.getTenderDocuments())));
        return bean;
    }

    private Object queryPurchaseReview(String projectNumber) {
        PurchaseReviewDO source = vehiclePurchaseReviewMapper.selectOne(
                new LambdaQueryWrapper<PurchaseReviewDO>()
                        .eq(PurchaseReviewDO::getAutoGenNumber, projectNumber).eq(PurchaseReviewDO::getDeleted, "0"));
        PurchaseReviewRespVO bean = BeanUtils.toBean(source, PurchaseReviewRespVO.class);
        if (bean == null) {
            return null;
        }
        bean.setRelevantAttachmentsList(fileService.getFiles(JSON.parseArray(source.getRelevantAttachmentsIds())));
        bean.setSupplementaryAttachmentsList(fileService.getFiles(JSON.parseArray(source.getSupplementaryAttachmentsIds())));
        return bean;
    }

    private Object queryEngineeringSupervision(String projectNumber) {
        return projectReviewEngineeringSupervisionMapper.selectOne(
                new LambdaQueryWrapper<ReviewEngineeringSupervisionDO>()
                        .eq(ReviewEngineeringSupervisionDO::getProjectNumber, projectNumber).eq(ReviewEngineeringSupervisionDO::getDeleted, "0"));
    }

    private Object querySupervision(String projectNumber) {
        return projectReviewSupervisionMapper.selectOne(
                new LambdaQueryWrapper<ReviewSupervisionDO>()
                        .eq(ReviewSupervisionDO::getProjectNumber, projectNumber).eq(ReviewSupervisionDO::getDeleted, "0"));
    }

    private Object queryResearch(String projectNumber) {
        return projectReviewResearchMapper.selectOne(
                new LambdaQueryWrapper<ReviewResearchDO>()
                        .eq(ReviewResearchDO::getProjectNumber, projectNumber).eq(ReviewResearchDO::getDeleted, "0"));
    }

    private Object queryManagement(String projectNumber) {
        return projectReviewManagementMapper.selectOne(
                new LambdaQueryWrapper<ReviewManagementDO>()
                        .eq(ReviewManagementDO::getProjectNumber, projectNumber).eq(ReviewManagementDO::getDeleted, "0"));
    }

    private Object queryConsultation(String projectNumber) {
        return projectReviewConsultationMapper.selectOne(
                new LambdaQueryWrapper<ReviewConsultationDO>()
                        .eq(ReviewConsultationDO::getProjectNumber, projectNumber).eq(ReviewConsultationDO::getDeleted, "0"));
    }

    private Object queryNotFound(String projectNumber) {
        return NOT_FOUND_MESSAGE;
    }

    private Integer deleteNone(String projectNumber) {
        return -1; // 表示未知类型，不执行删除操作
    }

    // 具体删除方法
    private Integer deleteTenderInfo(String tenderNumber) {
        return vehicleTenderInfoMapper.update(new LambdaUpdateWrapper<TenderInfoDO>()
                .eq(TenderInfoDO::getProjectNumber, tenderNumber).set(TenderInfoDO::getDeleted, "1"));
    }

    private void logOperation(String operation, ProjectPurchaseDO project,
                              String projectType, Object result) {
        log.info("项目操作日志 - 操作: {}, 项目ID: {}, 项目号: {}, 类型: {}, 结果: {}",
                operation, project.getId(), project.getProjectNumber(), projectType, result);
    }

    private CommonResult<?> buildDeleteResult(Integer subDeleteCount) {
        if (subDeleteCount > 0) {
            return CommonResult.success("删除成功");
        } else if (subDeleteCount == 0) {
            return CommonResult.success("主表已删除，但未找到对应的子表数据");
        } else {
            return CommonResult.success("删除成功（未知项目类型）");
        }
    }

    private Integer deletePurchaseReview(String projectNumber) {
        return vehiclePurchaseReviewMapper.delete(new LambdaUpdateWrapper<PurchaseReviewDO>()
                .eq(PurchaseReviewDO::getAutoGenNumber, projectNumber).set(PurchaseReviewDO::getDeleted, "1"));
    }

    private Integer deleteEngineeringSupervision(String projectName) {
        return projectReviewEngineeringSupervisionMapper.delete(new LambdaUpdateWrapper<ReviewEngineeringSupervisionDO>()
                .eq(ReviewEngineeringSupervisionDO::getProjectName, projectName).set(ReviewEngineeringSupervisionDO::getDeleted, "1"));
    }

    private Integer deleteSupervision(String projectName) {
        return projectReviewSupervisionMapper.delete(new LambdaUpdateWrapper<ReviewSupervisionDO>()
                .eq(ReviewSupervisionDO::getProjectName, projectName).set(ReviewSupervisionDO::getDeleted, "1"));
    }

    private Integer deleteResearch(String projectName) {
        return projectReviewResearchMapper.delete(new LambdaUpdateWrapper<ReviewResearchDO>()
                .eq(ReviewResearchDO::getProjectName, projectName).set(ReviewResearchDO::getDeleted, "1"));
    }

    private Integer deleteManagement(String projectName) {
        return projectReviewManagementMapper.delete(new LambdaUpdateWrapper<ReviewManagementDO>()
                .eq(ReviewManagementDO::getProjectName, projectName).set(ReviewManagementDO::getDeleted, "1"));
    }

    private Integer deleteConsultation(String projectName) {
        return projectReviewConsultationMapper.delete(new LambdaUpdateWrapper<ReviewConsultationDO>()
                .eq(ReviewConsultationDO::getProjectName, projectName).set(ReviewConsultationDO::getDeleted, "1"));
    }


    // 根据BPM ID查对应表单方法
    private Object queryTenderInfoByBpmId(String bpmId) {
        TenderInfoDO source = vehicleTenderInfoMapper.selectOne(
                new LambdaQueryWrapper<TenderInfoDO>()
                        .eq(TenderInfoDO::getProcessInstanceId, bpmId));
        if (source == null) {
            return null;
        }
        TenderInfoRespVO bean = new TenderInfoRespVO();
        // 手动复制属性，处理类型转换
        bean.setId(source.getId());
        bean.setProjectName(source.getProjectName());
        bean.setProjectNumber(source.getProjectNumber());
        bean.setTenderNumber(source.getTenderNumber());
        bean.setIsMajor(source.getIsMajor());
        bean.setEngineeringGrade(source.getEngineeringGrade());
        bean.setProjectScale(source.getProjectScale());
        bean.setProjectCategory(source.getProjectCategory());
        bean.setTenderer(source.getTenderer());
        bean.setBidderLevel(source.getBidderLevel());
        bean.setTenderForm(source.getTenderForm());
        bean.setAgency(source.getAgency());
        bean.setOpeningMethod(source.getOpeningMethod());
        bean.setTradingPlatform(source.getTradingPlatform());
        bean.setBidBondAmountWan(source.getBidBondAmountWan());
        bean.setControlPriceWan(source.getControlPriceWan());
        bean.setBidDeadline(source.getBidDeadline());
        bean.setBidOpeningTime(source.getBidOpeningTime());
        bean.setProductionUnit(source.getProductionUnit());
        bean.setProjectLeaderId(source.getProjectLeaderId());
        bean.setProjectLeaderName(source.getProjectLeaderName());
        bean.setProjectLeaderMobile(source.getProjectLeaderMobile());
        bean.setIsUnion(source.getIsUnion());
        bean.setConsortiumUnits(source.getConsortiumUnits());
        bean.setProposalFormat(source.getProposalFormat());
        bean.setProposalDeadline(source.getProposalDeadline());
        bean.setProposalSupportStaff(source.getProposalSupportStaff());
        bean.setProjectOverview(source.getProjectOverview());
        bean.setBidderQualificationRequirements(source.getBidderQualificationRequirements());
        bean.setPlannedResources(source.getPlannedResources());
        bean.setBiddersScheduledPersonnel(source.getBiddersScheduledPersonnel());
        bean.setBiddersNoShowPersonnel(source.getBiddersNoShowPersonnel());
        bean.setRiskAnalysis(source.getRiskAnalysis());
        bean.setDeclaringUnit(source.getDeclaringUnit());
        bean.setHandler(source.getHandler());
        bean.setCreateTime(source.getCreateTime() != null ? source.getCreateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null);
        bean.setUpdateTime(source.getUpdateTime() != null ? source.getUpdateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null);
        bean.setProcessInstanceId(source.getProcessInstanceId());
        bean.setStatus(source.getProcessStatus());
        bean.setUserId(source.getUserId());

        // 拼接附件
        bean.setTenderDocumentsList(fileService.getFiles(JSON.parseArray(source.getTenderDocuments())));
        return bean;
    }

    private Object queryPurchaseReviewByBpmId(String bpmId) {
        PurchaseReviewDO source = vehiclePurchaseReviewMapper.selectOne(
                new LambdaQueryWrapper<PurchaseReviewDO>()
                        .eq(PurchaseReviewDO::getProcessInstanceId, bpmId));
        ReviewSignDO reviewSignDO = reviewSignMapper.selectOne(
                new LambdaQueryWrapper<ReviewSignDO>()
                        .eq(ReviewSignDO::getProjectNumber, source.getProjectNumber()));
        PurchaseReviewRespVO bean = BeanUtils.toBean(source, PurchaseReviewRespVO.class);
        bean.setReviewSignId(reviewSignDO.getId());
        // 拼接附件
        bean.setRelevantAttachmentsList(fileService.getFiles(JSON.parseArray(source.getRelevantAttachmentsIds())));
        bean.setSupplementaryAttachmentsList(fileService.getFiles(JSON.parseArray(source.getSupplementaryAttachmentsIds())));
        return bean;
    }

    private Object queryEngineeringSupervisionByBpmId(String bpmId) {
        return projectReviewEngineeringSupervisionMapper.selectOne(
                new LambdaQueryWrapper<ReviewEngineeringSupervisionDO>()
                        .eq(ReviewEngineeringSupervisionDO::getProcessInstanceId, bpmId));
    }

    private Object querySupervisionByBpmId(String bpmId) {
        return projectReviewSupervisionMapper.selectOne(
                new LambdaQueryWrapper<ReviewSupervisionDO>()
                        .eq(ReviewSupervisionDO::getProcessInstanceId, bpmId));
    }

    private Object queryResearchByBpmId(String bpmId) {
        return projectReviewResearchMapper.selectOne(
                new LambdaQueryWrapper<ReviewResearchDO>()
                        .eq(ReviewResearchDO::getProcessInstanceId, bpmId));
    }

    private Object queryManagementByBpmId(String bpmId) {
        return projectReviewManagementMapper.selectOne(
                new LambdaQueryWrapper<ReviewManagementDO>()
                        .eq(ReviewManagementDO::getProcessInstanceId, bpmId));
    }

    private Object queryConsultationByBpmId(String bpmId) {
        return projectReviewConsultationMapper.selectOne(
                new LambdaQueryWrapper<ReviewConsultationDO>()
                        .eq(ReviewConsultationDO::getProcessInstanceId, bpmId));
    }

    private Object queryNotFoundByBpmId(String bpmId) {
        return NOT_FOUND_MESSAGE;
    }


}
