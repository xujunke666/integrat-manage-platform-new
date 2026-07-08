package cn.iocoder.yudao.module.achievement.controller.admin.info.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "技术成果管理 - 项目信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProjectInfoPageReqVO extends PageParam {
    @Schema(description = "项目名称", example = "项目名称")
    private String projectName;

    @Schema(description = "合同编号", example = "HT2025001")
    private String contractNumber;

    @Schema(description = "合同名称", example = "测试合同")
    private String contractName;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "是否重大项目: 0-重大, 1-一般")
    private String isMajorProject;

    @Schema(description = "是否成果技术概况列表查询，默认: false", example = "测试合同")
    private Boolean listQuery = false;
}
