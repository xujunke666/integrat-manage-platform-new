package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 人员合同信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoContractRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "8086")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26688")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "劳动合同类型", example = "2")
    @ExcelProperty("劳动合同类型")
    private String contractType;

    @Schema(description = "合同起始时间")
    @ExcelProperty("合同起始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractStartDate;

    @Schema(description = "合同终止时间")
    @ExcelProperty("合同终止时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractEndDate;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
