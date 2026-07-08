package cn.iocoder.yudao.module.person.controller.admin.hire.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireConditionDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 招聘管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class HireRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1978")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "流程编号", example = "21663")
    @ExcelProperty("流程编号")
    private String bpmId;

    @Schema(description = "申请单位及项目")
    @ExcelProperty("申请单位及项目")
    private String applyUnit;

    @Schema(description = "招聘理由", example = "不好")
    @ExcelProperty("招聘理由")
    private String hireReason;

    @Schema(description = "招聘明细")
    @ExcelProperty("招聘明细")
    private String hireDetail;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String handler;

    @Schema(description = "分管总工")
    private String chiefEngineerAuditor;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程实例的编号", example = "8062")
    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    @ExcelProperty("审批状态")
    private String processStatus;

    @Schema(description = "用户id", example = "272")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "部门id", example = "6414")
    @ExcelProperty("部门id")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    @ExcelProperty("存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "招聘条件")
    private List<HireConditionRespVO> hireConditionList;

}
