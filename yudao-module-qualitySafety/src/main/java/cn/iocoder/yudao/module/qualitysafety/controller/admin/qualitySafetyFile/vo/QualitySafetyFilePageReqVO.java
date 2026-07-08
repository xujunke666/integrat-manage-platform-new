package cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 质量安全文件分页 Request VO")
@Data
public class QualitySafetyFilePageReqVO extends PageParam {

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "所属目录ID")
    private Long directoryId;

    @Schema(description = "归档单位")
    private String filingUnit;

    @Schema(description = "负责人")
    private String personInCharge;

    @Schema(description = "有无文件")
    private String hasFile;

    @Schema(description = "所属项目ID")
    private Long projectId;

    @Schema(description = "状态")
    private String status;

}
