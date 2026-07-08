package cn.iocoder.yudao.module.person.controller.admin.change.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 人员增减分页 Request VO")
@Data
public class ChangePageReqVO extends PageParam {

    @Schema(description = "年月")
    private String yearMonth;

    @Schema(description = "部门单位名称", example = "李四")
    private String deptUnitName;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "标签类型", example = "6454")
    private String labelType;
}
