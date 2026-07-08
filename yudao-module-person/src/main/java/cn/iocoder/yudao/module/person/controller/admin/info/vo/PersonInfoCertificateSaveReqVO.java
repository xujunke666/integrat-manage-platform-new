package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 人员职业证书新增/修改 Request VO")
@Data
public class PersonInfoCertificateSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "24542")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10457")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "证书名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "证书名称不能为空")
    private String certificateName;

    @Schema(description = "证书类型", example = "1")
    private String certificateType;

    @Schema(description = "证书文件ID，关联infra_file.id")
    private List<FileRespVO> certificateFileList;
    private Set<Long> certificateFileIds;


    @Schema(description = "证书编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    private String certificateNumber;

    @Schema(description = "注册编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    private String registrationNumber;
    @Schema(description = "注册证书专业", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    private String registrationCertificateMajor;

    @Schema(description = "注册时间-开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationStartTime;

    @Schema(description = "注册时间-结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationEndTime;

    @Schema(description = "获得时间")
    private LocalDate obtainTime;

    @Schema(description = "证书截止日期")
    private LocalDate certificateExpiryDate;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    public Set<Long> getCertificateFileIds() {
        if (CollectionUtils.isEmpty(certificateFileList)) {
            return Collections.emptySet();
        }
        return certificateFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
