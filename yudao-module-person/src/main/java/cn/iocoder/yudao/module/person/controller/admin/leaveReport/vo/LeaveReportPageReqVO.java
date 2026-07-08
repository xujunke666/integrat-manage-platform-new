package cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 请假报告分页 Request VO")
@Data
public class LeaveReportPageReqVO extends PageParam {

    @Schema(description = "请假类型", example = "1")
    private String leaveReportType;

    @Schema(description = "单位", example = "")
    private String deptUnitName;

    @Schema(description = "姓名", example = "赵六")
    private String applicantName;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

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

}
