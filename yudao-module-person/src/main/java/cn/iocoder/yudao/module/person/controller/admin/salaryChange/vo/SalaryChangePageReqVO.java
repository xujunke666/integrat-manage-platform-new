package cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 在职职工工资变更分页 Request VO")
@Data
public class SalaryChangePageReqVO extends PageParam {

    @Schema(description = "年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "")
    private String deptUnitName;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

}
