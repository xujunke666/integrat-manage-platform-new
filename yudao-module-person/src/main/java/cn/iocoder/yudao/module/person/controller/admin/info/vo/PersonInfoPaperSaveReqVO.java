package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 人员-论文信息新增/修改 Request VO")
@Data
public class PersonInfoPaperSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "9339")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26975")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "论文名称", example = "李四")
    private String paperName;

    @Schema(description = "期刊名称", example = "张三")
    private String journalName;

    @Schema(description = "期刊类别", example = "1")
    private String journalType;

    @Schema(description = "论文期刊编号")
    private String journalNo;

}
