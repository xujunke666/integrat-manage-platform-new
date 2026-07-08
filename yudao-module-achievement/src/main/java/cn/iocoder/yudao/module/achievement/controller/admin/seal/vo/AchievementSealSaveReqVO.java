package cn.iocoder.yudao.module.achievement.controller.admin.seal.vo;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileSaveReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementRevisedFileSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "成果技术管理 - 用印申请新增/修改 Request VO")
@Data
public class AchievementSealSaveReqVO {

    @Schema(description = "用印申请id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31317")
    private Long id;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14003")
    @NotNull(message = "项目id不能为空")
    private Long projectId;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "项目名称不能为空")
    private String projectName;

    @Schema(description = "委托单位", example = "张三")
    private String clientName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    @NotNull(message = "项目所属单位（部门）id不能为空")
    private Long projectDeptId;

    @Schema(description = "项目所属单位（部门）")
    private String projectDept;

    @Schema(description = "生产单位（部门）负责人id", example = "10551")
    @NotNull(message = "生产单位（部门）负责人id不能为空")
    private Long productionManagerId;

    @Schema(description = "生产单位（部门）负责人")
    private String productionManager;

    @Schema(description = "项目类型")
    private String projectCategory;

    @Schema(description = "是否重大项目: 0-重大, 1-一般")
    private Integer isMajorProject;

    @Schema(description = "合同名称", example = "李四")
    private String contractName;

    @Schema(description = "合同编号")
    private String contractNumber;

    @Schema(description = "合同内容")
    private String contractContent;

    @Schema(description = "项目负责人id", example = "26527")
    @NotNull(message = "项目负责人id不能为空")
    private Long projectLeaderId;

    @Schema(description = "项目负责人")
    private String projectLeader;

    @Schema(description = "技术负责人id", example = "17177")
    private Long tecnicalLeaderId;

    @Schema(description = "技术负责人")
    private String tecnicalLeader;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "用印文件id列表")
    @NotEmpty(message = "用印文件不能为空")
    private List<Long> relativeFileIds;
}
