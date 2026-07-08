package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 项目成果验收新增/修改 Request VO")
@Data
public class ProjectAcceptanceSaveReqVO {

    @Schema(description = "主键ID", example = "1")
    private Long id;

    @Schema(description = "关联项目信息填报ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19471")
    private Long projectInformationFillId;

    @Schema(description = "合同约定成果及附件名称")
    private List<FileRespVO> contractResultAttachmentNameList;


    @Schema(description = "合同约定成果及附件名称 文件ID集合（从文件列表提取）")
    private Set<Long> contractResultAttachmentNameIds;

    @Schema(description = "成果验收方式")
    private String resultAcceptanceMethod;

    @Schema(description = "验收情况")
    private String acceptanceSituation;

    @Schema(description = "验收文件")
    private List<FileRespVO> acceptanceDocumentList;
    private Set<Long> acceptanceDocumentIds;

    @Schema(description = "送审稿提交时间")
    private String draftSubmissionTime;

    @Schema(description = "是否存档")
    private String isArchived1;

    @Schema(description = "审定稿提交时间")
    private String finalizedDraftSubmissionTime;

    @Schema(description = "提交份数")
    private String submissionCopies;

    @Schema(description = "是否存档")
    private String isArchived2;

    @Schema(description = "成果是否通过公司审查")
    private String isPassCompanyReview;

    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    public Set<Long> getContractResultAttachmentNameIds() {
        return extractIds(contractResultAttachmentNameList);
    }

    public Set<Long> getAcceptanceDocumentIds() {
        return extractIds(acceptanceDocumentList);
    }

    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
