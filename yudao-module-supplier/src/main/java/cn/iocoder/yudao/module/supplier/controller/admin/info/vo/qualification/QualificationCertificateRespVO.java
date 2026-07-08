package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.qualification;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 资质证书信息 Response VO")
@Data
public class QualificationCertificateRespVO {

    @Schema(description = "")
    private Long id;

    @Schema(description = "关联供应商ID")
    private Long supplierId;

    @Schema(description = "资料类别")
    private String materialCategory;

    @Schema(description = "是否提供")
    private String isProvided;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "期限开始日期")
    private String startDate;

    @Schema(description = "期限结束日期")
    private String endDate;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "附件上传文件名")
    private List<FileRespVO> attachmentNameList;
    private Set<Long> attachmentNameIds;

    /**
     * 相关附件ID集合（从文件列表提取）
     */
    public Set<Long> getAttachmentNameIds() {
        return extractIds(attachmentNameList);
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