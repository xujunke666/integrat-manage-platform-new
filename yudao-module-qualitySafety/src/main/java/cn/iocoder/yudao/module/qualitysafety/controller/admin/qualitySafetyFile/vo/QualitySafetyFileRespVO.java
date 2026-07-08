package cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 质量安全文件 Response VO")
@Data
public class QualitySafetyFileRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件URL")
    private String filePath;

    @Schema(description = "文件URL")
    private String fileUrl;

    @Schema(description = "文件路径列表")
    private List<JSONObject> filePathList;

    @Schema(description = "所属目录ID")
    private Long directoryId;

    @Schema(description = "保管期限至")
    private String retentionPeriodEnd;

    @Schema(description = "归档单位")
    private String filingUnit;

    @Schema(description = "负责人")
    private String personInCharge;

    @Schema(description = "上传时间")
    private String uploadTime;

    @Schema(description = "有无文件")
    private String hasFile;

    @Schema(description = "所属项目ID")
    private Long projectId;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "状态")
    private String status;

    @Schema(description = "流程实例编号")
    private String processInstanceId;

    @Schema(description = "是否需要申请用印 0-否 1-是")
    private String needSeal;

}
