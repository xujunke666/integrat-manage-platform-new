package cn.iocoder.yudao.module.achievement.controller.admin.consult.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "成果技术审查 - 技术咨询分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementConsultPageReqVO extends PageParam {
    @Schema(description = "项目名称", example = "李四")
    private String projectName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    private Long projectDeptId;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "项目级别，参见数据字典achv_project_level")
    private Integer isMajorProject;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "审批状态，参见数据字典achv_consult_status", example = "1")
    private Integer processStatus;

    @Schema(description = "咨询类型，参见数据字典achv_consult_type", example = "1")
    private Integer consultType;

    @Schema(description = "咨询形式，参见数据字典achv_consult_form")
    private Integer consultForm;
}
