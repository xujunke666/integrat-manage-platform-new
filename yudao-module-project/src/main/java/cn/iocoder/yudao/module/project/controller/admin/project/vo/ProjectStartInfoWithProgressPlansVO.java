package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "项目管理 - 创建项目启动信息并包含进度计划 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectStartInfoWithProgressPlansVO {

    @Schema(description = "项目启动信息", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "项目启动信息不能为空")
    @Valid
    private ProjectStartInfoVo projectStartInfo;

    @Schema(description = "项目进度计划列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    private List<ProjectProgressPlanVo> progressPlans;

    @Schema(description = "合同列表")
    private List<ProjectContractDetailVO> contractList;

    @Schema(description = "供应商列表")
    private List<ProjectSupplierDetailVO> supplierList;

    @Schema(description = "人员列表")
    private List<ProjectPersonDetailVO> personList;

}
