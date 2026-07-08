package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 人员职业证书 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoCertificateRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "24542")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10457")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "证书名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("证书名称")
    private String certificateName;

    @Schema(description = "证书类型", example = "1")
    @ExcelProperty("证书类型")
    private String certificateType;

    @Schema(description = "证书文件ID，关联infra_file.id")
    private List<FileRespVO> certificateFileList;
    private JSONArray certificateFileIds;

    @Schema(description = "获得时间")
    @ExcelProperty("获得时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate obtainTime;

    @Schema(description = "证书截止日期")
    @ExcelProperty("证书截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate certificateExpiryDate;

    @Schema(description = "证书编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @ExcelProperty("证书编号")
    private String certificateNumber;
    @Schema(description = "注册证书专业", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    private String registrationCertificateMajor;

    @Schema(description = "注册编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @ExcelProperty("注册编号")
    private String registrationNumber;

    @Schema(description = "注册时间-开始时间")
    @ExcelProperty("注册时间-开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationStartTime;

    @Schema(description = "注册时间-结束时间")
    @ExcelProperty("注册时间-结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationEndTime;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
