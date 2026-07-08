package cn.iocoder.yudao.module.person.controller.admin.resign.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 离职审批新增/修改 Request VO")
@Data
public class ResignSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18783")
    private Long id;

    @Schema(description = "流程编号", example = "12181")
    private String bpmId;

    @Schema(description = "申请人-姓名", example = "王五")
    private String applicantName;

    @Schema(description = "申请人-离职日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate applicantResignDate;

    @Schema(description = "申请人-部门")
    private String applicantDept;

    @Schema(description = "离职类型", example = "1")
    private String resignType;

    @Schema(description = "离职报告--前端传递参数，用于接受附件List")
    private List<FileRespVO> resignReportList;
    private Set<Long> resignReportIds;

    @Schema(description = "流程实例的编号", example = "18608")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "3465")
    private Long userId;

    @Schema(description = "用户id", example = "6584")
    private Long deptId;

    @Schema(description = "存储审批节点动态数据")
    private String formDatas;

    /**
     * 流程结束时间
     */
    @Schema(description = "流程结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate processEndTime;

    /**
     * 离职报告附件ID集合（从文件列表提取）
     */
    public Set<Long> getResignReportIds() {
        return extractIds(resignReportList);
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
