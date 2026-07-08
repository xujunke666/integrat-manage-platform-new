package cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 项目技术体系文件新增/修改 Request VO")
@Data
public class ProjectTechSystemFileSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23100")
    private Long id;

    @Schema(description = "关联项目信息填报ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19471")
    private Long projectInformationFillId;

    @Schema(description = "年度（如果适用）")
    private String year;

    @Schema(description = "季度（如果适用）")
    private String quarter;

    @Schema(description = "文件名称", example = "张三")
    private List<FileRespVO> fileList;
    private Set<Long> fileIds;

    @Schema(description = "编制、审查情况", example = "2")
    private String preparationReviewStatus;

    @Schema(description = "审查类型", example = "2")
    private String reviewType;

    @Schema(description = "内部审查单位")
    private String internalReviewUnit;

    @Schema(description = "外部审查单位")
    private String externalReviewUnit;

    @Schema(description = "审查负责人")
    private String reviewLeader;


    /**
     * 文件名称 ID集合（从文件列表提取）
     */
    public Set<Long> getFileIds() {
        return extractIds(fileList);
    }

    /**
     * 通用方法：从 FileRespVO 列表提取 ID 集合
     */
    private Set<Long> extractIds(List<FileRespVO> fileList) {
        if (CollectionUtils.isEmpty(fileList)) {
            return Collections.emptySet();
        }
        return fileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
