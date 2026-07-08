package cn.iocoder.yudao.module.person.controller.admin.contractChange.vo;

import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableOne;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.PersonContractRenewalChangeTableTwo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 劳动合同续订变更新增/修改 Request VO")
@Data
public class ContractChangeSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32135")
    private Long id;

    @Schema(description = "流程编号", example = "15364")
    private String bpmId;

    @Schema(description = "年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "李四")
    private String deptUnitName;

    @Schema(description = "综合部经办人")
    private String generalDeptHandler;

    @Schema(description = "申请单位")
    private String applicantUnit;

    @Schema(description = "申请时间")
    private LocalDateTime applicantDate;

    @Schema(description = "部门经办人")
    private String handler;

    @Schema(description = "填表日期")
    private LocalDateTime fillTableDate;

    @Schema(description = "流程实例的编号", example = "2567")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

    @Schema(description = "用户id", example = "22844")
    private Long userId;

    @Schema(description = "用户id", example = "7695")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    @Schema(description = "旧表格数据JSON-进行前后对比")
    private List<PersonContractRenewalChangeTableOne> oldTableData;

    @Schema(description = "新表格数据JSON-进行前后对比")
    private List<PersonContractRenewalChangeTableTwo> newTableData;

}
