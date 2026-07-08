package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 项目成果验收表
 */
@Schema(description = "项目成果验收表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "quality_safety_project_acceptance")
public class ProjectAcceptanceDO {
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "")
    private Long id;

    /**
     * 关联项目信息填报ID
     */
    @TableField(value = "project_information_fill_id")
    @Schema(description = "关联项目信息填报ID")
    private Long projectInformationFillId;

    /**
     * 合同约定成果及附件名称
     */
    @TableField(value = "contract_result_attachment_name_ids")
    @Schema(description = "合同约定成果及附件名称")
    private String contractResultAttachmentNameIds;

    /**
     * 成果验收方式
     */
    @TableField(value = "result_acceptance_method")
    @Schema(description = "成果验收方式")
    private String resultAcceptanceMethod;

    /**
     * 验收情况
     */
    @TableField(value = "acceptance_situation")
    @Schema(description = "验收情况")
    private String acceptanceSituation;

    /**
     * 验收文件
     */
    @TableField(value = "acceptance_document_ids")
    @Schema(description = "验收文件")
    private String acceptanceDocumentIds;

    /**
     * 送审稿提交时间
     */
    @TableField(value = "draft_submission_time")
    @Schema(description = "送审稿提交时间")
    private String draftSubmissionTime;

    /**
     * 是否存档
     */
    @TableField(value = "is_archived_1")
    @Schema(description = "是否存档")
    private String isArchived1;

    /**
     * 审定稿提交时间
     */
    @TableField(value = "finalized_draft_submission_time")
    @Schema(description = "审定稿提交时间")
    private String finalizedDraftSubmissionTime;

    /**
     * 提交份数
     */
    @TableField(value = "submission_copies")
    @Schema(description = "提交份数")
    private String submissionCopies;

    /**
     * 是否存档
     */
    @TableField(value = "is_archived_2")
    @Schema(description = "是否存档")
    private String isArchived2;

    /**
     * 成果是否通过公司审查
     */
    @TableField(value = "is_pass_company_review")
    @Schema(description = "成果是否通过公司审查")
    private String isPassCompanyReview;
}
