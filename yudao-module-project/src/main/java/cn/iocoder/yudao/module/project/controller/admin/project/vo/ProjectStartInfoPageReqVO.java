package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "项目管理 - 项目启动信息分页查询 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectStartInfoPageReqVO {

    @Schema(description = "页码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "页码不能为空")
    private Integer pageNo;

    @Schema(description = "每页条数", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "每页条数不能为空")
    private Integer pageSize;

    @Schema(description = "项目名称", example = "项目名称")
    private String projectName;

    @Schema(description = "项目编号", example = "PRJ2025001")
    private String projectNumber;

    @Schema(description = "项目类型", example = "移民监督评估")
    private String projectCategory;

    @Schema(description = "工程类型", example = "施工")
    private String engineeringType;

    @Schema(description = "审批状态", example = "待提交")
    private String processStatus;

    @Schema(description = "合同编号", example = "HT2025001")
    private String contractNumber;

    @Schema(description = "合同名称", example = "测试合同")
    private String contractName;

    @Schema(description = "预算金额（最小值，万元）", example = "1")
    private BigDecimal minBudgetAmount;

    @Schema(description = "预算金额（最大值，万元）", example = "100")
    private BigDecimal maxBudgetAmount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] createTime;

}
