package cn.iocoder.yudao.module.person.controller.admin.hire.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Schema(description = "管理后台 - 招聘管理新增/修改 Request VO")
@Data
@EqualsAndHashCode(callSuper = true) // 防止lombok生成的方法忽略父类属性
public class HireSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1978")
    private Long id;

    @Schema(description = "流程编号", example = "21663")
    private String bpmId;

    @Schema(description = "申请单位及项目")
    private String applyUnit;

    @Schema(description = "招聘理由", example = "不好")
    private String hireReason;

    @Schema(description = "招聘明细")
    private String hireDetail;

    @Schema(description = "经办人")
    private String handler;

    @Schema(description = "分管总工")
    private String chiefEngineerAuditor;

    @Schema(description = "流程实例的编号", example = "8062")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "272")
    private Long userId;

    @Schema(description = "部门id", example = "6414")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "招聘条件")
    private List<HireConditionSaveReqVO> hireConditionList;


}
