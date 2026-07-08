package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "技术成果管理 - 项目信息分页 Request VO")
@Data
@ToString(callSuper = true)
public class ProjectInfoRespVO {
    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14003")
    private Long projectId;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String projectName;

    @Schema(description = "委托单位", example = "张三")
    private String clientName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    private Long projectDeptId;

    @Schema(description = "项目所属单位（部门）")
    private String projectDept;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "是否重大项目: 0-重大, 1-一般")
    private Integer isMajorProject;

    @Schema(description = "项目开始日期")
    private LocalDateTime projectStartTime;

    @Schema(description = "合同名称", example = "李四")
    private String contractName;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同签订日期")
    private LocalDateTime contractSignTime;

    @Schema(description = "项目状态", hidden = true)
    private String projectStatus;
}
