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

@Schema(description = "管理后台 - 人员奖项 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoAwardRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "17711")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14705")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "奖项名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("奖项名称")
    private String awardName;

    @Schema(description = "奖项类型", example = "1")
    @ExcelProperty("奖项类型")
    private String awardType;

    @Schema(description = "奖项文件ID，关联infra_file.id")
    private List<FileRespVO> awardFileList;
    private JSONArray awardFileIds;

    @Schema(description = "获得时间")
    @ExcelProperty("获得时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate awardTime;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
