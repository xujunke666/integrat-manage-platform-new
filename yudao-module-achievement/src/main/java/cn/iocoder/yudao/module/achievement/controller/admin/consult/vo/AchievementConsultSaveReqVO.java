package cn.iocoder.yudao.module.achievement.controller.admin.consult.vo;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "成果技术审查 - 技术咨询新增/修改 Request VO")
@Data
public class AchievementConsultSaveReqVO {

    @Schema(description = "成果审查id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31317")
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

    @Schema(description = "项目级别")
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

    @Schema(description = "咨询类型，参见数据字典achv_consult_type", example = "1")
    private Integer consultType;

    @Schema(description = "咨询方向")
    private String consultDirection;

    @Schema(description = "咨询时间")
    private LocalDateTime consultTime;

    @Schema(description = "咨询形式，参见数据字典achv_consult_form")
    private Integer consultForm;

    @Schema(description = "意向专家")
    private String intendedExpert;

    @Schema(description = "其他要求")
    private String otherRequirement;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "成果名称及附件列表")
    @Valid
    private List<AchievementFileSaveReqVO> files;
}
