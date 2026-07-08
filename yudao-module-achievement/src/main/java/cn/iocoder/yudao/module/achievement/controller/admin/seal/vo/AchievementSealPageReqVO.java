package cn.iocoder.yudao.module.achievement.controller.admin.seal.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "成果技术管理 - 用印申请分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AchievementSealPageReqVO extends PageParam {
    @Schema(description = "项目名称", example = "李四")
    private String projectName;

    @Schema(description = "委托单位", example = "张三")
    private String clientName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    private Long projectDeptId;

    @Schema(description = "生产单位（部门）id", example = "28543")
    private Long productionDeptId;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "是否重大项目: 0-重大, 1-一般")
    private Integer isMajorProject;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同名称")
    private String contractName;

    @Schema(description = "用印申请流程状态，参见数据字典achv_seal_status", example = "1")
    private Integer processStatus;

}
