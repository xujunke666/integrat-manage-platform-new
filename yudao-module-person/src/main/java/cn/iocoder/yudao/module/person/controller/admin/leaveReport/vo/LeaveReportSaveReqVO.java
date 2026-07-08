package cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "管理后台 - 请假报告新增/修改 Request VO")
@Data
public class LeaveReportSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28785")
    private Integer id;

    @Schema(description = "请假类型", example = "1")
    private String leaveReportType;

    @Schema(description = "单位", example = "")
    private String deptUnitName;

    @Schema(description = "姓名", example = "赵六")
    private String applicantName;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "流程实例的编号", example = "27513")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "用户id", example = "10438")
    private Long userId;

    @Schema(description = "用户id", example = "24250")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "填表日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fillTableDate;

    @Schema(description = "表格数据")
    private List<LeaveReportDataSaveReqVO> reportDataList;

}
