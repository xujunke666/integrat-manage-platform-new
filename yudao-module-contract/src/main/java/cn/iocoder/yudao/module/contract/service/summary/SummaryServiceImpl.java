package cn.iocoder.yudao.module.contract.service.summary;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryExportReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummarySaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;
import cn.iocoder.yudao.module.contract.dal.mysql.projectPurchase.ProjectPurchaseMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.purchaseReview.PurchaseReviewMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.reviewSign.ReviewSignMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.summary.SummaryMapper;
import cn.iocoder.yudao.module.contract.dal.mysql.tenderInfo.TenderInfoMapper;
import cn.iocoder.yudao.module.contract.enums.SummaryExportTypeEnum;
import cn.iocoder.yudao.module.contract.service.projectPurchase.ProjectPurchaseService;
import cn.iocoder.yudao.module.bpm.service.task.BpmTaskService;
import cn.iocoder.yudao.module.contract.service.tenderInfo.TenderInfoService;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoRespVO;
import cn.iocoder.yudao.module.person.service.info.PersonInfoService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.flowable.task.api.history.HistoricTaskInstance;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.contract.enums.ErrorCodeConstants.SUMMARY_NOT_EXISTS;

/**
 * 合同汇总 Service 实现类
 */
@Service
@Validated
@Slf4j
public class SummaryServiceImpl implements SummaryService {

    @Resource
    private ProjectPurchaseService projectPurchaseService;

    @Resource
    private ReviewSignMapper reviewSignMapper;

    @Resource
    private ProjectPurchaseMapper projectPurchaseMapper;

    @Resource
    private SummaryMapper summaryMapper;

    @Resource
    private DeptApi deptApi;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private PersonInfoService personInfoService;

    @Resource
    private TenderInfoService tenderInfoService;

    @Resource
    private TenderInfoMapper tenderInfoMapper;

    @Resource
    private PurchaseReviewMapper purchaseReviewMapper;



    @Override
    public Long createSummary(SummarySaveReqVO createReqVO) {
        // 插入
        SummaryDO summary = BeanUtils.toBean(createReqVO, SummaryDO.class);
        summaryMapper.insert(summary);

        // 返回
        return summary.getId();
    }

    @Override
    public void updateSummary(SummarySaveReqVO updateReqVO) {
        // 校验存在
        validateSummaryExists(updateReqVO.getId());
        // 更新
        SummaryDO updateObj = BeanUtils.toBean(updateReqVO, SummaryDO.class);
        summaryMapper.updateById(updateObj);
    }

    @Override
    public void deleteSummary(Long id) {
        // 校验存在
        validateSummaryExists(id);
        // 删除
        summaryMapper.deleteById(id);
    }

    @Override
    public void deleteSummaryListByIds(List<Long> ids) {
        // 删除
        summaryMapper.deleteByIds(ids);
    }


    private void validateSummaryExists(Long id) {
        if (summaryMapper.selectById(id) == null) {
            throw exception(SUMMARY_NOT_EXISTS);
        }
    }

    @Override
    public CommonResult<?> getSummary(Long id) {
        // return summaryMapper.selectById(id);
        SummaryDO contractSummaryDo = summaryMapper.selectById(id);
        if (ObjectUtils.isEmpty(contractSummaryDo)) {
            throw exception(SUMMARY_NOT_EXISTS);
        }
        SummaryRespVO summaryVo = BeanUtils.toBean(contractSummaryDo, SummaryRespVO.class);
        JSONObject jsonObject = new JSONObject();
        if (StringUtils.isNotEmpty(contractSummaryDo.getContractNumber())) {
            ReviewSignDO contractReviewSignDo = reviewSignMapper.selectOne(new LambdaQueryWrapper<ReviewSignDO>()
                    .eq(ReviewSignDO::getProjectNumber, contractSummaryDo.getContractNumber())
            );
            if (ObjectUtils.isNotEmpty(contractReviewSignDo)) {
                ReviewSignRespVO bean = BeanUtils.toBean(contractReviewSignDo, ReviewSignRespVO.class);
                jsonObject.put("contractReviewSign", bean);
            }
            LambdaQueryWrapper<ProjectPurchaseDO> wrapper = new LambdaQueryWrapper<>();
            if (contractReviewSignDo.getOnlineAttachmentLink().contains("CG")) {
                wrapper.eq(ProjectPurchaseDO::getAutoGenNumber, contractReviewSignDo.getOnlineAttachmentLink());
            } else {
                wrapper.eq(ProjectPurchaseDO::getProjectNumber, contractReviewSignDo.getOnlineAttachmentLink());
            }
            ProjectPurchaseDO projectPurchaseDo = projectPurchaseMapper.selectOne(wrapper);
            if (ObjectUtils.isNotEmpty(projectPurchaseDo)){
            summaryVo.setProjectPurchaseId(projectPurchaseDo.getId());
            if (ObjectUtils.isNotEmpty(projectPurchaseDo)) {
                ProjectPurchaseRespVO projectPurchaseVo = BeanUtils.toBean(projectPurchaseDo, ProjectPurchaseRespVO.class);
                Object result = projectPurchaseService.selectProjectPurchaseDetailById(projectPurchaseVo);
                if (ObjectUtils.isNotEmpty(result)) {
                    jsonObject.put("projectPurchase", result);
                    jsonObject.put("projectType", projectPurchaseDo.getProjectType());
                }
            }
            }
        }
        jsonObject.put("contractSummary", summaryVo);
        return CommonResult.success(jsonObject);
    }

    @Override
    public PageResult<SummaryDO> getSummaryPage(SummaryPageReqVO pageReqVO) {
        //TODO 单表分页查询改成 多表关联分页查询（先确定条件）
        return summaryMapper.selectPage(pageReqVO);
    }

    @Override
    public void exportSummaryByTemplate(SummaryExportReqVO reqVO, HttpServletResponse response) throws IOException {
        // 1. 校验导出类型
        SummaryExportTypeEnum type = SummaryExportTypeEnum.getByCode(reqVO.getType());
        if (type == null) {
            // 没有专门的"导出类型无效"错误码,复用 NOT_EXISTS 不会误导,顶层会被 @RestControllerAdvice 兜底
            throw exception(SUMMARY_NOT_EXISTS);
        }

        // 2. 加载要导出的汇总记录: ids 优先,否则按筛选条件全量
        List<SummaryDO> summaries;
        if (reqVO.getIds() != null && !reqVO.getIds().isEmpty()) {
            summaries = summaryMapper.selectByIds(reqVO.getIds());
        } else {
            SummaryPageReqVO pageReqVO = new SummaryPageReqVO();
            // 复制筛选条件
            BeanUtils.copyProperties(reqVO, pageReqVO);
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
            summaries = summaryMapper.selectPage(pageReqVO).getList();
        }
        if (summaries.isEmpty()) {
            // 仍然写一个空模板(只有表头),不直接 404,前端可以拿到文件
            SummaryTemplateRender.render(type, Collections.emptyList(), response);
            return;
        }

        // 3. 批量取 reviewSign 关联(避免 N+1)
        List<String> contractNumbers = summaries.stream()
                .map(SummaryDO::getContractNumber)
                .filter(StringUtils::isNotEmpty)
                .distinct()
                .collect(Collectors.toList());
        Map<String, ReviewSignDO> reviewSignMap = contractNumbers.isEmpty()
                ? Collections.emptyMap()
                : reviewSignMapper.selectList(new LambdaQueryWrapper<ReviewSignDO>()
                        .in(ReviewSignDO::getProjectNumber, contractNumbers))
                        .stream()
                        .collect(Collectors.toMap(ReviewSignDO::getProjectNumber, Function.identity(), (a, b) -> a));

        // 3.1 批量取 tender_info(收入合同 U/W 列 - 项目投标主体 + 联合体投标):
        //      review_sign.onlineAttachmentLink(对 HTGL-TBXM 类型) 直接 = tender_info.project_number,
        //      其他类型(HTGL-CGXM 等)走 autoGenNumber 编号体系,与 tender_info 不重叠,这里只查 TBXM
        List<String> tenderProjectNumbers = reviewSignMap.values().stream()
                .filter(rs -> "HTGL-TBXM".equals(rs.getReviewType()))
                .map(ReviewSignDO::getOnlineAttachmentLink)
                .filter(StringUtils::isNotEmpty)
                .distinct()
                .collect(Collectors.toList());
        Map<String, TenderInfoDO> tenderInfoMap = tenderProjectNumbers.isEmpty()
                ? Collections.emptyMap()
                : tenderInfoMapper.selectList(new LambdaQueryWrapper<TenderInfoDO>()
                        .eq(TenderInfoDO::getDeleted, 0)
                        .in(TenderInfoDO::getProjectNumber, tenderProjectNumbers))
                        .stream()
                        .collect(Collectors.toMap(TenderInfoDO::getProjectNumber, Function.identity(), (a, b) -> a));

        // 4. 批量取部门(支出合同 F 列 + H/I 列查 leaderUserId 都要用)
        Set<Long> deptIds = summaries.stream()
                .map(SummaryDO::getDeptId)
                .filter(java.util.Objects::nonNull)
                .collect(Collectors.toSet());
        // 4 个常驻管理部门(支出合同 AJ/AK 列数据源)也一并查询,合并到 deptMap
        deptIds.addAll(MANAGE_DEPT_IDS.values());
        Map<Long, DeptRespDTO> deptMap = deptIds.isEmpty()
                ? Collections.emptyMap()
                : deptApi.getDeptMap(deptIds);

        // 4.1 第一遍扫: 收集所有 dept.leaderUserIds(H/I 列、AI 列和 AJ/AK 列都要回显部门负责人姓名;
        //                房屋租赁/办公设备类 H/I 是"无",但 AI/AJ/AK 仍要回显)
        Set<Long> leaderUserIds = new HashSet<>();
        for (SummaryDO s : summaries) {
            Long deptId = s.getDeptId();
            if (deptId == null) {
                continue;
            }
            DeptRespDTO dept = deptMap.get(deptId);
            if (dept == null || dept.getLeaderUserId() == null) {
                continue;
            }
            leaderUserIds.add(dept.getLeaderUserId());
        }
        // 4 个常驻管理部门的 leaderUserId 也加入,共用同一次批量查询
        for (Long manageDeptId : MANAGE_DEPT_IDS.values()) {
            DeptRespDTO d = deptMap.get(manageDeptId);
            if (d != null && d.getLeaderUserId() != null) {
                leaderUserIds.add(d.getLeaderUserId());
            }
        }

        // 4.2 批量取 leader user(取 nickname)
        Map<Long, AdminUserRespDTO> leaderUserMap = leaderUserIds.isEmpty()
                ? Collections.emptyMap()
                : adminUserApi.getUserList(leaderUserIds).stream()
                        .collect(Collectors.toMap(AdminUserRespDTO::getId, Function.identity(), (a, b) -> a));

        // 4.3 批量取 leader person_info.jobTitle(无 getInfoList 批量 API,循环查;N 通常很小)
        Map<Long, String> leaderJobTitleMap = new HashMap<>();
        for (Long leaderUserId : leaderUserIds) {
            PersonInfoRespVO info = personInfoService.getInfo(leaderUserId);
            if (info != null && StringUtils.isNotEmpty(info.getJobTitle())) {
                leaderJobTitleMap.put(leaderUserId, info.getJobTitle());
            }
        }

        // 4.4 批量取 purchase_review: 直接用 review_sign.id 作为 1:1 FK(支出 AB/AD 列数据源)
        Map<Long, ReviewSignDO> reviewSignById = reviewSignMap.values().stream()
                .filter(java.util.Objects::nonNull)
                .collect(Collectors.toMap(ReviewSignDO::getId, Function.identity(), (a, b) -> a));
        Set<Long> reviewSignIds = reviewSignById.keySet();
        Map<Long, PurchaseReviewDO> purchaseReviewMap = reviewSignIds.isEmpty()
                ? Collections.emptyMap()
                : purchaseReviewMapper.selectList(new LambdaQueryWrapper<PurchaseReviewDO>()
                        .in(PurchaseReviewDO::getReviewSignId, reviewSignIds))
                        .stream()
                        .collect(Collectors.toMap(PurchaseReviewDO::getReviewSignId, Function.identity(), (a, b) -> a));

        // 4.5 W/X 列预计算: 租车租房类按承办部门找"部门的分管领导"(走与 BPM DEPT_DIVISION_LEADER 策略同款: dept.divisionLeaderUserId → admin_user.nickname);
        //      非租车租房类用公司级党委书记、董事长(BPM POST 策略,公司仅一人)
        // 4.5a 公司级"党委书记、董事长" 查一次
        String secretaryChairName = personInfoService.getPersonInfoByPositionName("党委书记、董事长");
        // 4.5b 收集租车租房类行的 dept.divisionLeaderUserId
        Set<Long> divisionLeaderUserIds = new HashSet<>();
        for (SummaryDO s : summaries) {
            if (s.getDeptId() == null) {
                continue;
            }
            ReviewSignDO rs = s.getContractNumber() == null ? null : reviewSignMap.get(s.getContractNumber());
            if (rs != null && isRentCategory(rs.getBusinessClassify())) {
                DeptRespDTO d = deptMap.get(s.getDeptId());
                if (d != null && d.getDivisionLeaderUserId() != null) {
                    divisionLeaderUserIds.add(d.getDivisionLeaderUserId());
                }
            }
        }
        // 4.5c 批量取 divisionLeader user(取 nickname)
        Map<Long, AdminUserRespDTO> divisionLeaderUserMap = divisionLeaderUserIds.isEmpty()
                ? Collections.emptyMap()
                : adminUserApi.getUserList(divisionLeaderUserIds).stream()
                        .collect(Collectors.toMap(AdminUserRespDTO::getId, Function.identity(), (a, b) -> a));
        // 4.5d 预计算 deptId → 分管领导姓名;computeIfAbsent 避免同部门重复查
        Map<Long, String> rentDeptLeaderMap = new HashMap<>();
        for (SummaryDO s : summaries) {
            if (s.getDeptId() == null) {
                continue;
            }
            ReviewSignDO rs = s.getContractNumber() == null ? null : reviewSignMap.get(s.getContractNumber());
            if (rs != null && isRentCategory(rs.getBusinessClassify())) {
                rentDeptLeaderMap.computeIfAbsent(s.getDeptId(), deptId -> {
                    DeptRespDTO d = deptMap.get(deptId);
                    if (d == null || d.getDivisionLeaderUserId() == null) {
                        return null;
                    }
                    AdminUserRespDTO u = divisionLeaderUserMap.get(d.getDivisionLeaderUserId());
                    return u == null ? null : u.getNickname();
                });
            }
        }

        // 5. 组装 SummaryRow
        List<SummaryRow> rows = new ArrayList<>(summaries.size());
        for (SummaryDO s : summaries) {
            SummaryRow row = BeanUtils.toBean(s, SummaryRow.class);
            ReviewSignDO rs = s.getContractNumber() == null ? null : reviewSignMap.get(s.getContractNumber());
            if (rs != null) {
                row.setContractSignName(rs.getContractSignName());
                row.setContractExecStartTime(rs.getContractExecStartTime());
                row.setContractExecEndTime(rs.getContractExecEndTime());
                row.setIsPartyBLegalRepresentativeText(translateYesNo(rs.getIsPartyBLegalRepresentative()));
                row.setCapitalSource(rs.getCapitalSource());
                row.setContractType(rs.getContractType());
                row.setProjectCategory(rs.getProjectCategory());
                // 流程历史: 取 ReviewSign 对应流程的最后一个已完成任务的 assignee 需要回填最后一个审批人的姓名和岗位名称
                row.setFinalApproverName(resolveFinalApproverName(rs.getProcessInstanceId()));
                row.setFinalApproveJobTitle(resolveFinalApproveJobTitle(rs.getProcessInstanceId()));
                row.setMeetingType(translateMeetingType(rs.getMeetingType()));
                // S 列(决策方式): review_sign.is_attend_meeting 是 → 会议;否则 → 审批
                row.setDecisionMethod(translateDecisionMethod(rs.getIsAttendMeeting()));
                // AG 列(供应商确定时间): 流程最后完成任务的 endTime
                row.setSupplierConfirmTime(resolveLastApproveEndTime(rs.getProcessInstanceId()));
                //TODO 固定获取总经理岗位的姓名 managerName
                row.setManagerName(personInfoService.getPersonInfoByPositionName("总经理"));
                //TODO 回显法人姓名
                row.setLegalRepresentativeName(personInfoService.getPersonInfoByPositionName("法人"));
                // U/W 列(收入合同 - 项目投标主体 + 联合体投标):
                //   关联链 summary.contract_number = review_sign.project_number,review_sign.onlineAttachmentLink = tender_info.project_number(仅 HTGL-TBXM 类型能命中)
                //   其他类型(HTGL-CGXM/HTGL-SQD/HTGL-GCJL/HTGL-ZXXM) → 默认"无"
                fillUnionFields(row, rs, tenderInfoMap);
                //是否会议
                row.setIsAttendMeeting(translateYesNo(rs.getIsAttendMeeting()));
                // TODO 项目投标主体   (无法关联)
                //row.setIsUnion()
                // S 列(项目获取方式,收入合同): review_sign.contract_undertake_method == "直接委托" → "项目洽谈";否则 → "投标"
                row.setProjectAcquisitionWay(translateProjectAcquisitionWay(rs.getContractUndertakeMethod()));
            }

            // AB/AD 列(采购方式 + 开始实施采购时间,支出合同): 从 purchase_review 取
            if (rs != null) {
                PurchaseReviewDO pr = purchaseReviewMap.get(rs.getId());
                if (pr != null) {
                    row.setPurchaseWay(translatePurchaseWay(pr.getPurchaseWay()));
                    row.setPurchaseStartDate(pr.getDeclarationDate());
                }
            }
            DeptRespDTO dept = s.getDeptId() == null ? null : deptMap.get(s.getDeptId());
            log.info("dept: {}", dept);
            log.info("deptIsNull?: {}", s.getDeptId() == null);
            if (dept != null) {
                row.setDeptName(dept.getName());
            }

            // H/I 列(支出合同 - 甲方合同签署人): 房屋租赁/办公设备类 → "无";否则固定为 (岗位)法人 + 法人姓名
            String businessClassify = rs == null ? null : rs.getBusinessClassify();
            if (isHouseRentOrOfficeEquipment(businessClassify)) {
                row.setPartyASignerTitle("无");
                row.setPartyASignerName("无");
            } else {
                row.setPartyASignerTitle("法人");
                row.setPartyASignerName(row.getLegalRepresentativeName());
            }

            // W/X 列(支出合同 - 最终审批人身份/姓名): 租车租房类 → 承办部门的"分管领导"+姓名;否则 → "董事长"+党委书记、董事长岗位姓名
            // 注意: W/X 与 AL/AM 用的不是同一组字段 —— AL/AM 取的是流程最后审批人(动态),W/X 是公司固定岗位标签
            // 分管领导 按 deptId 在 person_info 里查(避免全公司同岗位多人命中),预计算结果在 rentDeptLeaderMap
            if (isRentCategory(businessClassify)) {
                row.setFinalApproverTitleForW("分管领导");
                row.setFinalApproverNameForX(s.getDeptId() == null ? null : rentDeptLeaderMap.get(s.getDeptId()));
            } else {
                row.setFinalApproverTitleForW("董事长");
                row.setFinalApproverNameForX(secretaryChairName);
            }

            // AI 列(承办部门审核人姓名): dept.leader 的 admin_user.nickname
            if (dept != null && dept.getLeaderUserId() != null) {
                AdminUserRespDTO leader = leaderUserMap.get(dept.getLeaderUserId());
                row.setOrganizeDeptName(leader == null ? "" : leader.getNickname());
            }

            // AJ/AK 列(支出合同 - 涉及的相关管理部门): businessClassify 一级类目 → 管理部门 + 部门负责人
            String firstLevelClassify = extractFirstLevelClassify(rs == null ? null : rs.getBusinessClassify());
            if (firstLevelClassify != null) {
                List<String> manageDeptNames = MANAGE_DEPT_BY_CLASSIFY.get(firstLevelClassify);
                if (manageDeptNames != null && !manageDeptNames.isEmpty()) {
                    List<String> deptNameList = new ArrayList<>();
                    List<String> leaderNameList = new ArrayList<>();
                    for (String dName : manageDeptNames) {
                        Long dId = MANAGE_DEPT_IDS.get(dName);
                        if (dId == null) {
                            continue;
                        }
                        DeptRespDTO d = deptMap.get(dId);
                        if (d == null) {
                            continue;
                        }
                        deptNameList.add(d.getName());
                        if (d.getLeaderUserId() != null) {
                            AdminUserRespDTO leader = leaderUserMap.get(d.getLeaderUserId());
                            if (leader != null && StringUtils.isNotEmpty(leader.getNickname())) {
                                leaderNameList.add(leader.getNickname());
                            }
                        }
                    }
                    row.setRelatedManageDeptName(String.join("、", deptNameList));
                    row.setRelatedManageDeptLeaderName(String.join("、", leaderNameList));
                }
            }
            rows.add(row);
        }

        // 6. 渲染
        SummaryTemplateRender.render(type, rows, response);
    }

    /**
     * 业务分类是否属于"房屋租赁和办公设备类"这两类之一;命中后支出合同 H/I 列填"无"
     * (用 contains 而非 equals,容许字典值带前后缀,如"工程-房屋租赁")
     */
    private static boolean isHouseRentOrOfficeEquipment(String businessClassify) {
        if (businessClassify == null) {
            return false;
        }
        return businessClassify.contains("房屋租赁") || businessClassify.contains("办公设备类");
    }

    /**
     * 业务分类是否属于"租车/租房"类型;命中后支出合同 W/X 列填"分管领导" + 分管领导姓名
     * (用 contains 而非 equals,容许字典值带前后缀,如"经营业务类-车辆租赁")
     */
    private static boolean isRentCategory(String businessClassify) {
        if (businessClassify == null) {
            return false;
        }
        return businessClassify.contains("车辆租赁")
                || businessClassify.contains("房屋租赁")
                || businessClassify.contains("租车")
                || businessClassify.contains("租房");
    }

    /**
     * 翻译"是否"字段: 数据库存 "1"/"2",导出显示 "是"/"否"
     */
    private static String translateYesNo(String code) {
        if (code == null) {
            return "";
        }
        if ("1".equals(code)) {
            return "是";
        }
        if ("2".equals(code)) {
            return "否";
        }
        return code;
    }
    private static String translateMeetingType(String code) {
        if (code == null) {
            return "";
        }
        if ("1".equals(code)) {
            return "办公会";
        }
        if ("2".equals(code)) {
            return "董事会";
        }
        return code;
    }

    /**
     * 翻译决策方式(S 列): review_sign.is_attend_meeting = 是 → "会议";否则 → "审批"
     * 兼容 "1"/"是" 两种字典写法;null/空/其他值一律视为"审批"
     */
    private static String translateDecisionMethod(String isAttendMeeting) {
        if ("1".equals(isAttendMeeting) || "是".equals(isAttendMeeting)) {
            return "会议";
        }
        return "审批";
    }

    /**
     * 流程最后完成任务的 endTime(AG 列供应商确定时间 = 合同审签表最后一个人签字的时间)
     * getFinishedTaskListByProcessInstanceIdWithoutCancel 按 startTime asc 排序,取最后一个
     * 失败/无流程/无已完成任务时返回 null
     */
    private LocalDateTime resolveLastApproveEndTime(String processInstanceId) {
        if (processInstanceId == null || processInstanceId.isEmpty()) {
            return null;
        }
        try {
            List<HistoricTaskInstance> tasks = bpmTaskService
                    .getFinishedTaskListByProcessInstanceIdWithoutCancel(processInstanceId);
            if (tasks == null || tasks.isEmpty()) {
                return null;
            }
            HistoricTaskInstance last = tasks.get(tasks.size() - 1);
            Date endTime = last.getEndTime();
            if (endTime == null) {
                return null;
            }
            return endTime.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();
        } catch (Exception ignored) {
            return null;
        }
    }

    /**
     * 流程历史回填: 取流程最后一个已完成任务的 assignee 转昵称。
     * 失败/无流程/无 assignee 时返回空字符串,不影响其他字段写入。
     */
    private String resolveFinalApproverName(String processInstanceId) {
        if (processInstanceId == null || processInstanceId.isEmpty()) {
            return "";
        }
        try {
            List<HistoricTaskInstance> tasks = bpmTaskService
                    .getFinishedTaskListByProcessInstanceIdWithoutCancel(processInstanceId);
            if (tasks == null || tasks.isEmpty()) {
                return "";
            }
            // getFinishedTaskListByProcessInstanceIdWithoutCancel 按 startTime asc 排序,取最后一个
            HistoricTaskInstance last = tasks.get(tasks.size() - 1);
            String assignee = last.getAssignee();
            if (assignee == null || assignee.isEmpty()) {
                return "";
            }
            AdminUserRespDTO user;
            try {
                user = adminUserApi.getUser(Long.parseLong(assignee));
            } catch (NumberFormatException e) {
                return "";
            }
            return user == null ? "" : user.getNickname();
        } catch (Exception ignored) {
            // 流程实例可能已被删除/未结束,不影响导出
            return "";
        }
    }

    /**
     * 流程历史回填: 取流程最后一个已完成任务的 assignee 拿到id查询岗位名称。
     * 失败/无流程/无 assignee 时返回空字符串,不影响其他字段写入。
     */
    private String resolveFinalApproveJobTitle(String processInstanceId) {
        if (processInstanceId == null || processInstanceId.isEmpty()) {
            return "";
        }
        try {
            List<HistoricTaskInstance> tasks = bpmTaskService
                    .getFinishedTaskListByProcessInstanceIdWithoutCancel(processInstanceId);
            if (tasks == null || tasks.isEmpty()) {
                return "";
            }
            // getFinishedTaskListByProcessInstanceIdWithoutCancel 按 startTime asc 排序,取最后一个
            HistoricTaskInstance last = tasks.get(tasks.size() - 1);
            String assignee = last.getAssignee();
            if (assignee == null || assignee.isEmpty()) {
                return "";
            }
            AdminUserRespDTO user;
            try {
                user = adminUserApi.getUser(Long.parseLong(assignee));
            } catch (NumberFormatException e) {
                return "";
            }
            Long id = user.getId();
            PersonInfoRespVO info = personInfoService.getInfo(id);
            return info == null ? "" : info.getJobTitle();
        } catch (Exception ignored) {
            // 流程实例可能已被删除/未结束,不影响导出
            return "";
        }
    }

    /**
     * 翻译项目获取方式(收入 S 列): review_sign.contract_undertake_method == "直接委托" → "项目洽谈";否则 → "投标"
     * 兼容 null / 空 / 其他值(比如"公开招标")一律视为"投标"
     */
    private static String translateProjectAcquisitionWay(String contractUndertakeMethod) {
        if ("直接委托".equals(contractUndertakeMethod)) {
            return "项目洽谈";
        }
        return "投标";
    }

    /**
     * 翻译采购方式(支出 AB 列): purchase_review.purchase_way → 中文标签
     * 字典:1=招标采购,2=比选采购,3=直接采购;空/null 返回空串;未知值原样返回
     */
    private static String translatePurchaseWay(String purchaseWay) {
        if (purchaseWay == null || purchaseWay.isEmpty()) {
            return "";
        }
        switch (purchaseWay) {
            case "1": return "招标采购";
            case "2": return "比选采购";
            case "3": return "直接采购";
            default: return purchaseWay;
        }
    }

    /**
     * 填充收入合同 U/W 列(项目投标主体 + 联合体投标)
     *
     * 关联链:
     *   summary.contract_number → review_sign.project_number
     *   review_sign.onlineAttachmentLink → tender_info.project_number
     *
     * 只有 HTGL-TBXM 类型的 review_sign.onlineAttachmentLink 是 projectNumber 格式(对应 tender_info),
     * 其他类型(HTGL-CGXM 采购 等)走 autoGenNumber 编号体系 → tender_info 没有 → 默认"无"
     *
     * @param row  目标行
     * @param rs   关联的 review_sign 记录
     * @param tenderInfoMap  projectNumber → TenderInfoDO
     */
    private static void fillUnionFields(SummaryRow row, ReviewSignDO rs, Map<String, TenderInfoDO> tenderInfoMap) {
        // 默认值:无联合体
        final String DEFAULT_NONE = "单一投标";
        if (rs == null) {
            row.setIsUnion(DEFAULT_NONE);
            row.setConsortiumUnits(DEFAULT_NONE);
            return;
        }
        TenderInfoDO ti = null;
        if ("HTGL-TBXM".equals(rs.getReviewType()) && StringUtils.isNotEmpty(rs.getOnlineAttachmentLink())) {
            ti = tenderInfoMap.get(rs.getOnlineAttachmentLink());
        }
        if (ti == null) {
            row.setIsUnion(DEFAULT_NONE);
            row.setConsortiumUnits(DEFAULT_NONE);
            return;
        }
        String isUnionRaw = ti.getIsUnion();
        String isUnionText = StringUtils.isNotEmpty(isUnionRaw) ? isUnionRaw : DEFAULT_NONE;
        row.setIsUnion(isUnionText);
        if ("是".equals(isUnionRaw) && StringUtils.isNotEmpty(ti.getConsortiumUnits())) {
            row.setConsortiumUnits(ti.getConsortiumUnits());
        } else {
            row.setConsortiumUnits(DEFAULT_NONE);
        }
    }

    // ========== 支出合同 AJ/AK 列: 业务分类 → 管理部门映射配置 ==========

    /** 业务分类一级类目 → 对应管理部门(部门名列表;按列表顺序、"、"拼接)
     *  一级类目来自 bpm_business_classify 字典,二级后缀(如"-资产类""-保险金")由 extractFirstLevelClassify 剥离 */
    private static final Map<String, List<String>> MANAGE_DEPT_BY_CLASSIFY = new LinkedHashMap<>();

    /** 管理部门名 → 部门 ID(对应 system_dept 表)
     *  ID 在初始化时根据 system_dept 表硬编码;后续部门改名/迁移需要同步更新 */
    private static final Map<String, Long> MANAGE_DEPT_IDS = new LinkedHashMap<>();

    static {
        MANAGE_DEPT_IDS.put("财务资产部", -3014500435219822600L);
        MANAGE_DEPT_IDS.put("综合部", 3864659583831591400L);
        MANAGE_DEPT_IDS.put("质量安全监督部", -6471393144872220000L);
        MANAGE_DEPT_IDS.put("计划经营部", -3536992352486339000L);

        MANAGE_DEPT_BY_CLASSIFY.put("管理成本类", Arrays.asList("财务资产部", "综合部"));
        MANAGE_DEPT_BY_CLASSIFY.put("投资行为类", Arrays.asList("财务资产部", "综合部"));
        MANAGE_DEPT_BY_CLASSIFY.put("科研创新类", Arrays.asList("质量安全监督部"));
        MANAGE_DEPT_BY_CLASSIFY.put("经营业务类", Arrays.asList("计划经营部", "质量安全监督部"));
    }

    /**
     * 取业务分类的一级类目(剥离"-xxx"子后缀)
     * 例:"管理成本类-保险金" → "管理成本类";"管理成本类" → "管理成本类";null → null
     */
    private static String extractFirstLevelClassify(String businessClassify) {
        if (businessClassify == null || businessClassify.isEmpty()) {
            return null;
        }
        int idx = businessClassify.indexOf('-');
        return idx < 0 ? businessClassify : businessClassify.substring(0, idx);
    }

}
