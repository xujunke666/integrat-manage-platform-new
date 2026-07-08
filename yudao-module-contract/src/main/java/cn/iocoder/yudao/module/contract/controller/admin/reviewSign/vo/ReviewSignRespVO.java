package cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 合同审签单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ReviewSignRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11498")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "合同名称", example = "")
    @ExcelProperty("合同名称")
    private String projectName;

    @Schema(description = "合同编号")
    @ExcelProperty("合同编号")
    private String projectNumber;

    @Schema(description = "合同签约方资质 1：个人 ， 2：单位")
    @ExcelProperty("合同签约方资质 1：个人 ， 2：单位")
    private String contractSignQualification;

    @Schema(description = "合同签约方名称", example = "赵六")
    @ExcelProperty("合同签约方名称")
    private String contractSignName;

    @Schema(description = "合同分级 1：一般合同 2：重要合同")
    @ExcelProperty("合同分级 1：一般合同 2：重要合同")
    private String contractLevel;

    @Schema(description = "项目类别")
    @ExcelProperty("项目类别")
    private String projectCategory;

    @Schema(description = "合同金额(元)")
    @ExcelProperty("合同金额(元)")
    private String contractAmount;

    @Schema(description = "业务分类")
    @ExcelProperty("业务分类")
    private String businessClassify;

    @Schema(description = "项目等级")
    @ExcelProperty("项目等级")
    private String projectLevel;

    @Schema(description = "合同签订日期")
    @ExcelProperty("合同签订日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDateTime contractSignTime;

    @Schema(description = "合同执行起始日期")
    @ExcelProperty("合同执行起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDateTime contractExecStartTime;

    @Schema(description = "合同执行完成日期")
    @ExcelProperty("合同执行完成日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDateTime contractExecEndTime;

    @Schema(description = "合同承接方式")
    @ExcelProperty("合同承接方式")
    private String contractUndertakeMethod;

    @Schema(description = "是否外协/采购/对外支付合同 1：是 ，2：否")
    @ExcelProperty("是否外协/采购/对外支付合同 1：是 ，2：否")
    private String isOtherContract;

    @Schema(description = "承办单位 1：集团 ，2：公司")
    @ExcelProperty("承办单位 1：集团 ，2：公司")
    private String organizer;

    @Schema(description = "承办部门")
    @ExcelProperty("承办部门")
    private String organizeDept;

    @Schema(description = "承办人")
    @ExcelProperty("承办人")
    private String organizePerson;

    @Schema(description = "是否需要法人签字 1：是 ，2：否")
    @ExcelProperty("是否需要法人签字 1：是 ，2：否")
    private String isCorporationSign;

    @Schema(description = "法律顾问意见")
    @ExcelProperty("法律顾问意见")
    private String opinionLegalCounsel;

    @Schema(description = "法律顾问意见附件")
    @ExcelProperty("法律顾问意见附件")
    private List<FileRespVO> opinionLegalCounselAttachmentList;
    private Set<Long> opinionLegalCounselAttachmentIds;

    @Schema(description = "评审表")
    @ExcelProperty("评审表-线上附件链接")
    private String onlineAttachmentLink;

    @Schema(description = "评审表id")
    private String onlineContractId;

    @Schema(description = "评审表-线下附件链接")
    @ExcelProperty("评审表-线下附件链接")
    private List<FileRespVO> offlineAttachmentLinkList;
    private Set<Long> offlineAttachmentLinkIds;

    @Schema(description = "合同审签稿")
    @ExcelProperty("合同审签稿")
    private List<FileRespVO> contractReviewApprovalDraftList;
    private Set<Long> contractReviewApprovalDraftIds;

    @Schema(description = "待审签合同相关附件")
    @ExcelProperty("待审签合同相关附件")
    private List<FileRespVO> contractPendingReviewAttachmentList;
    private Set<Long> contractPendingReviewAttachmentIds;

    @Schema(description = "盖章合同原件")
    @ExcelProperty("盖章合同原件")
    private List<FileRespVO> stampedOriginalContractList;
    private Set<Long> stampedOriginalContractIds;

    @Schema(description = "授权委托书列表")
    @ExcelProperty("授权委托书列表")
    private List<FileRespVO> authorizationLetterList;
    private Set<Long> authorizationLetterIds;

    @Schema(description = "合同主要内容及要求、办理依据")
    @ExcelProperty("合同主要内容及要求、办理依据")
    private String mainContent;

    @Schema(description = "费用付款方式")
    @ExcelProperty("费用付款方式")
    private String payMethod;

    @Schema(description = "情况说明", example = "随便")
    @ExcelProperty("情况说明")
    private String situationDescription;

    @Schema(description = "承办人")
    @ExcelProperty("承办人")
    private String undertaker;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程状态：未发起,审批中,审批通过", example = "1")
    @ExcelProperty("流程状态：未发起,审批中,审批通过")
    private String processStatus;

    @Schema(description = "主合同信息JSON对象")
    @ExcelProperty("主合同信息JSON对象")
    private String mainContractInformation;

    @Schema(description = "用户ID", example = "5056")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "部门ID", example = "14725")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "流程实例的编号", example = "7188")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "评审表类型", example = "HTGL-CGYJ")
    private String reviewType;

    @Schema(description = "合同类型", example = "HTGL-CGYJ")
    @ExcelProperty("合同类型")
    private String contractType;

    @Schema(description = "资金来源")
    @ExcelProperty("资金来源")
    private String capitalSource;

    @Schema(description = "是否参加会议")
    @ExcelProperty("是否参加会议")
    private String isAttendMeeting;

    @Schema(description = "会议类型")
    @ExcelProperty("会议类型")
    private String meetingType;

    @Schema(description = "乙方是否为法定代表人（是/否）")
    @ExcelProperty("乙方是否为法定代表人（是/否）")
    private String isPartyBLegalRepresentative;

    @Schema(description = "进度计划")
    @ExcelProperty("进度计划")
    private String progressPlan;

}
