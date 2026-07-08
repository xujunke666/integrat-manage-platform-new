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

@Schema(description = "管理后台 - 人员学历新增/修改 Request VO")
@Data
public class PersonInfoEducationSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "24386")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19881")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "学历")
    private String educationLevel;

    @Schema(description = "是否全日制")
    private String isFullTime;

    @Schema(description = "毕业院校")
    private String graduationSchool;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "学位")
    private String degree;

    @Schema(description = "学位文件ID，关联infra_file.id")
    private List<FileRespVO> degreeFileList;
    private Set<Long> degreeFileIds;

    @Schema(description = "学历文件ID，关联infra_file.id")
    private List<FileRespVO> educationFileList;
    private Set<Long> educationFileIds;

    @Schema(description = "开始时间")
    private LocalDate beginTime;

    @Schema(description = "毕业时间")
    private LocalDate graduationDate;

    public Set<Long> getDegreeFileIds() {
        if (CollectionUtils.isEmpty(degreeFileList)) {
            return Collections.emptySet();
        }
        return degreeFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }

    public Set<Long> getEducationFileIds() {
        if (CollectionUtils.isEmpty(educationFileList)) {
            return Collections.emptySet();
        }
        return educationFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
