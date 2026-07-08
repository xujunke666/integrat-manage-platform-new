package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 人员奖项新增/修改 Request VO")
@Data
public class PersonInfoAwardSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "17711")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14705")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "奖项名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "奖项名称不能为空")
    private String awardName;

    @Schema(description = "奖项类型", example = "1")
    private String awardType;

    @Schema(description = "奖项文件ID，关联infra_file.id")
    private List<FileRespVO> awardFileList;
    private Set<Long> awardFileIds;

    @Schema(description = "获得时间")
    private LocalDate awardTime;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    public Set<Long> getAwardFileIds() {
        if (CollectionUtils.isEmpty(awardFileList)) {
            return Collections.emptySet();
        }
        return awardFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
