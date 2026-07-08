package cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 招标/采购项目信息新增/修改 Request VO")
@Data
public class TenderInfoSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3517")
    private Long id;

    @Schema(description = "项目名称", example = "赵六")
    private String projectName;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "招标编号")
    private String tenderNumber;

    @Schema(description = "是否重大项目（0否 1是）")
    private String isMajor;

    @Schema(description = "工程等级")
    private String engineeringGrade;

    @Schema(description = "项目规模")
    private String projectScale;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "招标人")
    private String tenderer;

    @Schema(description = "招标人级别")
    private String bidderLevel;

    @Schema(description = "招标形式")
    private String tenderForm;

    @Schema(description = "招标代理机构")
    private String agency;

    @Schema(description = "开标方式")
    private String openingMethod;

    @Schema(description = "交易平台及网址")
    private String tradingPlatform;

    @Schema(description = "投标保证金额（万元）")
    private BigDecimal bidBondAmountWan;

    @Schema(description = "招标控制价（万元）")
    private BigDecimal controlPriceWan;

    @Schema(description = "投标截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date bidDeadline;

    @Schema(description = "开标时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date bidOpeningTime;

    @Schema(description = "生产部门或单位")
    private String productionUnit;

    @Schema(description = "项目负责人id")
    private String projectLeaderId;

    @Schema(description = "项目负责人名称")
    private String projectLeaderName;

    @Schema(description = "项目负责人电话")
    private String projectLeaderMobile;

    @Schema(description = "是否联合体")
    private String isUnion;

    @Schema(description = "联合体单位")
    private String consortiumUnits;

    @Schema(description = "标书格式")
    private String proposalFormat;

    @Schema(description = "标书编制截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date proposalDeadline;

    @Schema(description = "标书配合人员")
    private String proposalSupportStaff;

    @Schema(description = "招标公告、招标文件（概要/附件），关联infra_file.id")
    private List<FileRespVO> tenderDocumentsList;
    private Set<Long> tenderDocuments;

    @Schema(description = "项目概况与招标范围")
    private String projectOverview;

    @Schema(description = "投标人资格要求")
    private String bidderQualificationRequirements;

    @Schema(description = "拟投入资源")
    private String plannedResources;

    @Schema(description = "投标文件安排到场人员")
    private String biddersScheduledPersonnel;

    @Schema(description = "投标文件未安排/未实到场人员")
    private String biddersNoShowPersonnel;

    @Schema(description = "风险分析")
    private String riskAnalysis;

    @Schema(description = "申报单位")
    private String declaringUnit;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String createTime;

    @Schema(description = "最后修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String updateTime;

    @Schema(description = "流程实例的编号", example = "23940")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "19459")
    private Long userId;

    /**
     * 离职报告附件ID集合（从文件列表提取）
     */
    public Set<Long> getTenderDocuments() {
        return extractIds(tenderDocumentsList);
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
