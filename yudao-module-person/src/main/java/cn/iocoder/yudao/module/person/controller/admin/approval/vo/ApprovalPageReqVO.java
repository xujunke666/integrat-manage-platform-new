package cn.iocoder.yudao.module.person.controller.admin.approval.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 聘用报批分页 Request VO")
@Data
public class ApprovalPageReqVO extends PageParam {

    @Schema(description = "申请单位")
    private String applicantUnit;

    @Schema(description = "招聘岗位说明", example = "你猜")
    private String jobDescription;

    @Schema(description = "审批状态", example = "1")
    private String processStatus;

}
