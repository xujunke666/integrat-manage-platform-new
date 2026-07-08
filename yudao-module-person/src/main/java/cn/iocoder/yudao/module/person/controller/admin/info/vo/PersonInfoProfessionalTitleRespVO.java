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

@Schema(description = "管理后台 - 人员职称 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoProfessionalTitleRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "7040")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11843")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "职称等级")
    @ExcelProperty("职称等级")
    private String titleLevel;

    @Schema(description = "职称")
    @ExcelProperty("职称")
    private String title;

    @Schema(description = "职称专业")
    @ExcelProperty("职称专业")
    private String titleMajor;

    @Schema(description = "职称文件ID，关联infra_file.id")
    private List<FileRespVO> titleFileList;
    private JSONArray titleFileIds;

    @Schema(description = "取得时间")
    @ExcelProperty("取得时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate titleTime;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
