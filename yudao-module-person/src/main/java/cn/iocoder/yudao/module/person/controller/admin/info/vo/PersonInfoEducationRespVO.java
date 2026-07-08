package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 人员学历 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoEducationRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "24386")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19881")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "学历")
    @ExcelProperty("学历")
    private String educationLevel;

    @Schema(description = "是否全日制")
    @ExcelProperty("是否全日制")
    private String isFullTime;

    @Schema(description = "毕业院校")
    @ExcelProperty("毕业院校")
    private String graduationSchool;

    @Schema(description = "专业")
    @ExcelProperty("专业")
    private String major;

    @Schema(description = "学位")
    @ExcelProperty("学位")
    private String degree;

    @Schema(description = "学位文件ID，关联infra_file.id")
    @ExcelProperty("学位文件ID，关联infra_file.id")
    private List<FileRespVO> degreeFileList;
    private JSONArray degreeFileIds;

    @Schema(description = "学历文件ID，关联infra_file.id")
    @ExcelProperty("学历文件ID，关联infra_file.id")
    private List<FileRespVO> educationFileList;
    private JSONArray educationFileIds;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginTime;

    @Schema(description = "毕业时间")
    @ExcelProperty("毕业时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate graduationDate;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
