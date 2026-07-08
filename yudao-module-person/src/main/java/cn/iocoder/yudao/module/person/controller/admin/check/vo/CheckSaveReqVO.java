package cn.iocoder.yudao.module.person.controller.admin.check.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - 试用期考核新增/修改 Request VO")
@Data
public class CheckSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18015")
    private Long id;

    @Schema(description = "流程编号", example = "21228")
    private String bpmId;

    @Schema(description = "姓名", example = "赵六")
    private String name;

    @Schema(description = "所在单位")
    private String employOrgan;

    @Schema(description = "试用期开始时间")
    private LocalDate trialPeriodStartTime;

    @Schema(description = "试用期结束时间")
    private LocalDate trialPeriodEndTime;

    @Schema(description = "工作绩效")
    private String workPerformance;

    @Schema(description = "工作能力")
    private String workAbility;

    @Schema(description = "工作态度")
    private String workAttitude;

    @Schema(description = "综合素质")
    private String compreQuality;

    @Schema(description = "流程实例的编号", example = "26710")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "19437")
    private Long userId;

    @Schema(description = "用户id", example = "19633")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

}
