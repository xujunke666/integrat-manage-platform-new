package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 人员职称新增/修改 Request VO")
@Data
public class PersonInfoProfessionalTitleSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "7040")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11843")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "职称等级")
    private String titleLevel;

    @Schema(description = "职称")
    private String title;

    @Schema(description = "职称专业")
    private String titleMajor;

    @Schema(description = "职称文件ID，关联infra_file.id")
    private List<FileRespVO> titleFileList;
    private Set<Long> titleFileIds;

    @Schema(description = "取得时间")
    private LocalDate titleTime;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    public Set<Long> getTitleFileIds() {
        if (CollectionUtils.isEmpty(titleFileList)) {
            return Collections.emptySet();
        }
        return titleFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
