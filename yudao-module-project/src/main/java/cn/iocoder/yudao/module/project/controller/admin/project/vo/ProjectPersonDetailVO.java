package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Set;

@Schema(description = "项目管理 - 项目详情人员列表 Response VO")
@Data
public class ProjectPersonDetailVO {

    @Schema(description = "人员管理表中的用户ID")
    private Long userId;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "职责")
    private String duty;

    @Schema(description = "项目负责人")
    private String projectDirector;

    @Schema(description = "专业工程师")
    private String professionalEngineer;

    @Schema(description = "监理员")
    private String supervisor;

    private String companyName;

    private String companyNature;

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "部门ID")
    private Long deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "岗位编号数组")
    private Set<Long> postIds;

    @Schema(description = "岗位名称")
    private String postNames;

    @Schema(description = "用户邮箱")
    private String email;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "用户性别")
    private Integer sex;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "工作站点")
    private String workStation;

    @Schema(description = "职务名称")
    private String jobTitle;

    @Schema(description = "职务级别")
    private String jobLevel;

    @Schema(description = "籍贯")
    private String nativePlace;

    @Schema(description = "民族")
    private String ethnicity;

    @Schema(description = "政治面貌")
    private String politicalStatus;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "出生日期")
    private String birthDate;

    @Schema(description = "年龄")
    private String age;
}
