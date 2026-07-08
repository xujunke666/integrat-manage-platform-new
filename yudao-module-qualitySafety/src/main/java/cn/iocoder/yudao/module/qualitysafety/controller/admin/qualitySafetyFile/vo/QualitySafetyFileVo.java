package cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Schema(description = "质量安全文件表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QualitySafetyFileVo extends PageParam {
    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件URL")
    private String filePath;
    private String fileUrl;

    private List<Map> filePathList;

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

    @Schema(description = "所属项目ID，关联projects.id")
    private Long projectId;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "状态（0-正常，1-删除）")
    private Boolean deleted;

    @Schema(description = "状态")
    private String status;

    private String processInstanceId;
}
