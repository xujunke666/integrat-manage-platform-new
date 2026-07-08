package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 人员合同信息新增/修改 Request VO")
@Data
public class PersonInfoContractSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "8086")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26688")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "劳动合同类型", example = "2")
    private String contractType;

    @Schema(description = "合同起始时间")
    private LocalDate contractStartDate;

    @Schema(description = "合同终止时间")
    private LocalDate contractEndDate;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}
