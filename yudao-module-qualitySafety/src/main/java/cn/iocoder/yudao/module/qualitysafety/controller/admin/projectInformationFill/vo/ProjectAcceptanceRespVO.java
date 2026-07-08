package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 项目成果验收 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectAcceptanceRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15846")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "关联项目信息填报ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12513")
    @ExcelProperty("关联项目信息填报ID")
    private Long projectInformationFillId;

    @Schema(description = "合同约定成果及附件名称", example = "张三")
    @ExcelProperty("合同约定成果及附件名称")
    private List<FileRespVO> contractResultAttachmentNameList;
    private JSONArray contractResultAttachmentNameIds;


    @Schema(description = "成果验收方式")
    @ExcelProperty("成果验收方式")
    private String resultAcceptanceMethod;

    @Schema(description = "验收情况")
    @ExcelProperty("验收情况")
    private String acceptanceSituation;

    @Schema(description = "验收文件")
    @ExcelProperty("验收文件")
    private List<FileRespVO> acceptanceDocumentList;
    private JSONArray acceptanceDocumentIds;

    @Schema(description = "送审稿提交时间")
    @ExcelProperty("送审稿提交时间")
    private String draftSubmissionTime;

    @Schema(description = "是否存档")
    @ExcelProperty("是否存档")
    private String isArchived1;

    @Schema(description = "审定稿提交时间")
    @ExcelProperty("审定稿提交时间")
    private String finalizedDraftSubmissionTime;

    @Schema(description = "提交份数")
    @ExcelProperty("提交份数")
    private String submissionCopies;

    @Schema(description = "是否存档")
    @ExcelProperty("是否存档")
    private String isArchived2;

    @Schema(description = "成果是否通过公司审查")
    @ExcelProperty("成果是否通过公司审查")
    private String isPassCompanyReview;

}
