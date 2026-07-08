package cn.iocoder.yudao.module.achievement.controller.admin.consult.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "成果技术审查 - 技术咨询 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AchievementConsultRespVO {

    @Schema(description = "技术咨询id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31317")
    @ExcelProperty("技术咨询id")
    private Long id;

    @Schema(description = "项目id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14003")
    private Long projectId;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("项目名称")
    private String projectName;

    @Schema(description = "委托单位", example = "张三")
    @ExcelProperty("委托单位")
    private String clientName;

    @Schema(description = "项目所属单位（部门）id", example = "6786")
    private Long projectDeptId;

    @Schema(description = "项目所属单位（部门）")
    @ExcelProperty("项目所属单位（部门）")
    private String projectDept;

    @Schema(description = "生产单位（部门）负责人id", example = "10551")
    private Long productionManagerId;

    @Schema(description = "生产单位（部门）负责人")
    @ExcelProperty("生产单位（部门）负责人")
    private String productionManager;

    @Schema(description = "项目类型")
    @ExcelProperty(value = "项目类型", converter = DictConvert.class)
    @DictFormat("achv_project_category")
    private String projectCategory;

    @Schema(description = "项目级别，参见数据字典achv_project_level")
    @ExcelProperty(value = "项目级别", converter = DictConvert.class)
    @DictFormat("achv_project_level")
    private Integer isMajorProject;

    @Schema(description = "合同名称", example = "李四")
    @ExcelProperty("合同名称")
    private String contractName;

    @Schema(description = "合同编号")
    @ExcelProperty("合同编号")
    private String contractNumber;

    @Schema(description = "合同内容")
    @ExcelProperty("合同内容")
    private String contractContent;

    @Schema(description = "项目负责人id", example = "26527")
    private Long projectLeaderId;

    @Schema(description = "项目负责人")
    @ExcelProperty("项目负责人")
    private String projectLeader;

    @Schema(description = "技术负责人id", example = "17177")
    private Long tecnicalLeaderId;

    @Schema(description = "技术负责人")
    @ExcelProperty("技术负责人")
    private String tecnicalLeader;

    @Schema(description = "咨询类型，参见数据字典achv_consult_type", example = "1")
    @ExcelProperty(value = "咨询类型", converter = DictConvert.class)
    @DictFormat("achv_consult_type")
    private Integer consultType;

    @Schema(description = "咨询方向")
    @ExcelProperty(value = "咨询方向")
    private String consultDirection;

    @Schema(description = "咨询时间")
    @ExcelProperty(value = "咨询时间")
    private LocalDateTime consultTime;

    @Schema(description = "咨询形式，参见数据字典achv_consult_form")
    @ExcelProperty(value = "咨询形式", converter = DictConvert.class)
    @DictFormat("achv_consult_form")
    private Integer consultForm;

    @Schema(description = "意向专家")
    private String intendedExpert;

    @Schema(description = "其他要求")
    private String otherRequirement;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "流程实例的编号", example = "15484")
    private String processInstanceId;

    @Schema(description = "审批状态，参见数据字典achv_consult_status", example = "1")
    @ExcelProperty(value = "审批状态", converter = DictConvert.class)
    @DictFormat("achv_consult_status")
    private Integer processStatus;

    @Schema(description = "流程定义KEY")
    private String processDefinitionKey;

    @Schema(description = "流程发起人姓名")
    private String processStarter;

    @Schema(description = "流程开始时间")
    private LocalDateTime processStartTime;

    @Schema(description = "流程结束时间")
    private LocalDateTime processEndTime;

    @Schema(description = "流程表单数据")
    private List<FormData> formDatas;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15564")
    private Long userId;

    @Schema(description = "部门id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8775")
    private Long deptId;

    @Schema(description = "创建者")
    @ExcelProperty("创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "成果名称及附件列表")
    private List<ConsultFileRespVO> files;

    @Schema(description = "项目状态", hidden = true)
    private String projectStatus;
}
