package cn.iocoder.yudao.module.person.controller.admin.hire.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 招聘条件新增/修改 Request VO")
@Data
public class HireConditionSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23945")
    private Long id;

    @Schema(description = "关联招聘管理ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14455")
    private Long hireId;

    @Schema(description = "招聘类型", example = "1")
    private String recruitmentType;

    @Schema(description = "用工类型")
    private String employmentTypes;

    @Schema(description = "年龄")
    private String age;

    @Schema(description = "性别")
    private String gender;

    @Schema(description = "学历")
    private String education;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "工作经历")
    private String workExperience;

    @Schema(description = "职称")
    private String title;

    @Schema(description = "执业资格")
    private String professionalQualification;

    @Schema(description = "身体状况")
    private String healthCondition;

    @Schema(description = "招聘人数")
    private String recruitmentNumber;

}
