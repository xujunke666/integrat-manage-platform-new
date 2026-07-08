package cn.iocoder.yudao.module.person.controller.admin.retirement.vo;

import cn.iocoder.yudao.module.bpm.api.task.vo.BpmBaseSubmitReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "管理后台 - 退休员工审核新增/修改 Request VO")
@Data
public class RetirementSaveReqVO extends BpmBaseSubmitReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3022")
    private Long id;

    @Schema(description = "申报日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime declareDate;

    @Schema(description = "部门单位", example = "李四")
    private String deptUnitName;

    @Schema(description = "员工姓名", example = "张三")
    private String applicantName;

    @Schema(description = "身份证")
    private String idCard;

    @Schema(description = "退休时间")
    private String retireTime;

    @Schema(description = "交接时间")
    private String handTime;

    @Schema(description = "情况1-附件ids")
    private List<FileRespVO> attachmentOneList;
    private Set<Long> attachmentOneIds;

    @Schema(description = "情况1-附件ids")
    private List<FileRespVO> attachmentTwoList;
    private Set<Long> attachmentTwoIds;

    @Schema(description = "情况2-附件ids")
    private List<FileRespVO> attachmentThreeList;
    private Set<Long> attachmentThreeIds;

    @Schema(description = "经办人")
    private String operator;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "流程实例的编号", example = "14652")
    private String processInstanceId;

    @Schema(description = "审批状态", example = "2")
    private String processStatus;

    @Schema(description = "用户id", example = "16089")
    private Long userId;

    @Schema(description = "部门id", example = "20622")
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
    public Set<Long> getAttachmentOneIds() {
        return extractIds(attachmentOneList);
    }

    public Set<Long> getAttachmentTwoIds() {
        return extractIds(attachmentTwoList);
    }

    public Set<Long> getAttachmentThreeIds() {
        return extractIds(attachmentThreeList);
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
