package cn.iocoder.yudao.module.person.controller.admin.change.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.PersonEmployeeChanges;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 人员增减新增/修改 Request VO")
@Data
public class ChangeSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32004")
    private Integer id;

    @Schema(description = "流程编号", example = "17247")
    private String bpmId;

    @Schema(description = "年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "李四")
    private String deptUnitName;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "填表日期")
    private LocalDateTime fillTableDate;

    @Schema(description = "流程实例的编号", example = "1347")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "22490")
    private Long userId;

    @Schema(description = "部门id", example = "6454")
    private Long deptId;

    @Schema(description = "标签类型", example = "6454")
    private String labelType;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "表格数据JSON")
    private List<PersonEmployeeChanges> tableData;

    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;

}
