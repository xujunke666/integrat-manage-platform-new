package cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Schema(description = "用印申请表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SealApplicationVo extends BpmBaseSubmitReqVO {
    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "项目管理表ID")
    private Long projectManageId;

    @Schema(description = "质量安全文件id")
    private Long qualitySafetyFileId;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "项目名称")
    private String projectName;

    @Schema(description = "项目类别")
    private String projectCategory;

    @Schema(description = "报送单位")
    private String submittingUnit;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "报审资料类别")
    private String reviewMaterialCategory;

    @Schema(description = "工程概况")
    private String projectOverview;

    @Schema(description = "报审内容简介")
    private String reviewContentBrief;

    @Schema(description = "附件")
    private String attachment;

    @Schema(description = "附件（对应传参 附件字段）")
    private List<Map<String, Object>> attachmentList;
    private List<Long> attachmentIdsList;

    @Schema(description = "填报人")
    private String filler;

    @Schema(description = "填表日期")
    private Date fillDate;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态")
    private String processStatus;
}
