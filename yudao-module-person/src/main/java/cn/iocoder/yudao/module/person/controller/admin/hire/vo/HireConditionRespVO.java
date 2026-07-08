package cn.iocoder.yudao.module.person.controller.admin.hire.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 招聘条件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class HireConditionRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23945")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "关联招聘管理ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14455")
    @ExcelProperty("关联招聘管理ID")
    private Long hireId;

    @Schema(description = "招聘类型", example = "1")
    @ExcelProperty("招聘类型")
    private String recruitmentType;

    @Schema(description = "用工类型")
    @ExcelProperty("用工类型")
    private String employmentTypes;

    @Schema(description = "年龄")
    @ExcelProperty("年龄")
    private String age;

    @Schema(description = "性别")
    @ExcelProperty("性别")
    private String gender;

    @Schema(description = "学历")
    @ExcelProperty("学历")
    private String education;

    @Schema(description = "专业")
    @ExcelProperty("专业")
    private String major;

    @Schema(description = "工作经历")
    @ExcelProperty("工作经历")
    private String workExperience;

    @Schema(description = "职称")
    @ExcelProperty("职称")
    private String title;

    @Schema(description = "执业资格")
    @ExcelProperty("执业资格")
    private String professionalQualification;

    @Schema(description = "身体状况")
    @ExcelProperty("身体状况")
    private String healthCondition;

    @Schema(description = "招聘人数")
    @ExcelProperty("招聘人数")
    private String recruitmentNumber;

}
