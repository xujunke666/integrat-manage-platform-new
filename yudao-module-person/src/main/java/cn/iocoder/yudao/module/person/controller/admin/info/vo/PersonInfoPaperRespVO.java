package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 人员-论文信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoPaperRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "9339")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26975")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "论文名称", example = "李四")
    @ExcelProperty("论文名称")
    private String paperName;

    @Schema(description = "期刊名称", example = "张三")
    @ExcelProperty("期刊名称")
    private String journalName;

    @Schema(description = "期刊类别", example = "1")
    @ExcelProperty("期刊类别")
    private String journalType;

    @Schema(description = "论文期刊编号")
    @ExcelProperty("论文期刊编号")
    private String journalNo;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
