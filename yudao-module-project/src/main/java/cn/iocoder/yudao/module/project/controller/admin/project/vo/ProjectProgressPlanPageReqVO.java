package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "项目管理 - 项目进度计划分页查询 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectProgressPlanPageReqVO {

    @Schema(description = "页码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "页码不能为空")
    private Integer pageNo;

    @Schema(description = "每页条数", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "每页条数不能为空")
    private Integer pageSize;

    @Schema(description = "项目ID", example = "1024")
    private Long projectId;

    @Schema(description = "节点层级", example = "1")
    private Integer nodeLevel;

    @Schema(description = "进度状态", example = "未开始")
    private String status;

    @Schema(description = "任务分类", example = "施工准备阶段监理")
    private String label;

    @Schema(description = "详细任务", example = "现场勘查")
    private String detailTask;

    @Schema(description = "执行人", example = "张三")
    private String executor;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] createTime;

}
