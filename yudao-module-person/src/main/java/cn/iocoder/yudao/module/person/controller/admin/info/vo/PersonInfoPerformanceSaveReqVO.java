package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import javax.validation.constraints.NotNull;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 人员-个人业绩新增/修改 Request VO")
@Data
public class PersonInfoPerformanceSaveReqVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "14011")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11509")
    @NotNull(message = "人员ID，关联person_info.id不能为空")
    private Long personId;

    @Schema(description = "项目名称", example = "赵六")
    private String projectName;

    @Schema(description = "项目类型", example = "1")
    private String projectType;

    @Schema(description = "项目等级")
    private String projectLevel;

    @Schema(description = "担任岗位")
    private String jobPosition;

    @Schema(description = "服务期限")
    private String servicePeriod;

    @Schema(description = "上传相关资料文件ID，关联infra_file.id")
    private List<FileRespVO> performanceFileList;
    private Set<Long> performanceFileIds;


    /**
     * 从身份证文件列表提取文件ID集合
     */
    public Set<Long> getPerformanceFileIds() {
        if (CollectionUtils.isEmpty(performanceFileList)) {
            return Collections.emptySet();
        }
        return performanceFileList.stream()
                .map(FileRespVO::getId)
                .collect(Collectors.toSet());
    }
}
