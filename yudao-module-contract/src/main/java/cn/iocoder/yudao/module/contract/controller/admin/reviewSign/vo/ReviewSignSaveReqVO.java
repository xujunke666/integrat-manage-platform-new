package cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import liquibase.pro.packaged.S;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 合同审签单新增/修改 Request VO")
@Data
public class ReviewSignSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11498")
    private Long id;

    @Schema(description = "合同名称", example = "")
    private String projectName;

    @Schema(description = "合同编号")
    private String projectNumber;

    @Schema(description = "合同签约方资质 1：个人 ， 2：单位")
    private String contractSignQualification;

    @Schema(description = "合同签约方名称", example = "赵六")
    private String contractSignName;

    @Schema(description = "合同分级 1：一般合同 2：重要合同")
    private String contractLevel;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "合同金额(元)")
    private String contractAmount;

    @Schema(description = "业务分类")
    private String businessClassify;

    @Schema(description = "项目等级")
    private String projectLevel;

    @Schema(description = "合同签订日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractSignTime;

    @Schema(description = "合同执行起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractExecStartTime;

    @Schema(description = "合同执行完成日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractExecEndTime;

    @Schema(description = "合同承接方式")
    private String contractUndertakeMethod;

    @Schema(description = "是否外协/采购/对外支付合同 1：是 ，2：否")
    private String isOtherContract;

    @Schema(description = "承办单位 1：集团 ，2：公司")
    private String organizer;

    @Schema(description = "承办部门")
    private String organizeDept;

    @Schema(description = "承办人")
    private String organizePerson;

    @Schema(description = "是否需要法人签字 1：是 ，2：否")
    private String isCorporationSign;

    @Schema(description = "法律顾问意见")
    private String opinionLegalCounsel;

    @Schema(description = "法律顾问意见附件")
    private List<FileRespVO> opinionLegalCounselAttachmentList;
    private Set<Long> opinionLegalCounselAttachmentIds;

    @Schema(description = "评审表")
    private String onlineAttachmentLink;

    @Schema(description = "评审表id")
    private String onlineContractId;

    @Schema(description = "评审表-线下附件链接")
    private List<FileRespVO> offlineAttachmentLinkList;
    private Set<Long> offlineAttachmentLinkIds;

    @Schema(description = "合同审签稿")
    private List<FileRespVO> contractReviewApprovalDraftList;
    private Set<Long> contractReviewApprovalDraftIds;

    @Schema(description = "待审签合同相关附件")
    private List<FileRespVO> contractPendingReviewAttachmentList;
    private Set<Long> contractPendingReviewAttachmentIds;

    @Schema(description = "盖章合同原件")
    private List<FileRespVO> stampedOriginalContractList;
    private Set<Long> stampedOriginalContractIds;

    @Schema(description = "合同主要内容及要求、办理依据")
    private String mainContent;

    @Schema(description = "费用付款方式")
    private String payMethod;

    @Schema(description = "情况说明", example = "随便")
    private String situationDescription;

    @Schema(description = "承办人")
    private String undertaker;

    @Schema(description = "流程状态：未发起,审批中,审批通过", example = "1")
    private String processStatus;

    @Schema(description = "主合同信息JSON对象")
    private String mainContractInformation;

    @Schema(description = "用户ID", example = "5056")
    private Long userId;

    @Schema(description = "部门ID", example = "14725")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "7188")
    private String processInstanceId;

    @Schema(description = "评审表类型", example = "HTGL-CGYJ")
    private String reviewType;

    @Schema(description = "合同类型", example = "HTGL-CGYJ")
    private String contractType;

    @Schema(description = "资金来源")
    private String capitalSource;

    @Schema(description = "是否参加会议")
    private String isAttendMeeting;

    @Schema(description = "会议类型")
    private String meetingType;

    @Schema(description = "乙方是否为法定代表人（是/否）")
    private String isPartyBLegalRepresentative;

    @Schema(description = "授权委托书列表")
    private List<FileRespVO> authorizationLetterList;
    private Set<Long> authorizationLetterIds;

    @Schema(description = "进度计划")
    private String progressPlan;
    /**
     * 法律顾问意见附件 ID集合（从文件列表提取）
     */
    public Set<Long> getOpinionLegalCounselAttachmentIds() {
        return extractIds(opinionLegalCounselAttachmentList);
    }

    /**
     * 评审表-线下附件链接 ID集合（从文件列表提取）
     */
    public Set<Long> getOfflineAttachmentLinkIds() {
        return extractIds(offlineAttachmentLinkList);
    }

    /**
     * 合同审签稿附件链接 ID集合（从文件列表提取）
     */
    public Set<Long> getContractReviewApprovalDraftIds() {
        return extractIds(contractReviewApprovalDraftList);
    }

    /**
     * 待审签合同相关附件链接 ID集合（从文件列表提取）
     */
    public Set<Long> getContractPendingReviewAttachmentIds() {
        return extractIds(contractPendingReviewAttachmentList);
    }

    /**
     * 盖章合同原件链接 ID集合（从文件列表提取）
     */
    public Set<Long> getStampedOriginalContractIds() {
        return extractIds(stampedOriginalContractList);
    }

    /**
     * 授权委托书 ID集合（从文件列表提取）
     */
    public Set<Long> getAuthorizationLetterIds() {
        return extractIds(authorizationLetterList);
    }

    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

}
