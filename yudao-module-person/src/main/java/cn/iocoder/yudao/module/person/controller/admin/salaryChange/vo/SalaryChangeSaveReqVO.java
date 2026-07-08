package cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.PersonOnJobSalaryChangeDetail;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 在职职工工资变更新增/修改 Request VO")
@Data
public class SalaryChangeSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7286")
    private Long id;

    @Schema(description = "流程编号", example = "16618")
    private String bpmId;

    @Schema(description = "年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "")
    private String deptUnitName;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "填表日期")
    private LocalDateTime fillTableDate;

    @Schema(description = "流程实例的编号", example = "30115")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "用户id", example = "12996")
    private Long userId;

    @Schema(description = "用户id", example = "382")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "表格数据")
    private List<PersonOnJobSalaryChangeDetail> tableData;

}
