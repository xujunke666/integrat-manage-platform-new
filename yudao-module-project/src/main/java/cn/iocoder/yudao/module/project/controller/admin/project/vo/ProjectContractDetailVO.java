package cn.iocoder.yudao.module.project.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Schema(description = "项目管理 - 项目详情合同列表 Response VO")
@Data
public class ProjectContractDetailVO {
    private Long id;
    private String contractName;
    private String contractNumber;
    private String projectName;
    private String projectNumber;
    private String projectCategory;
    private String contractAmount;
    private String contractSignTime;
    private String contractExecEndTime;
    private String contractExirp;
    private String contractType;
    private BigDecimal amount;
    @com.fasterxml.jackson.annotation.JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date signDate;
    @com.fasterxml.jackson.annotation.JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date expireDate;
    private Boolean isOverdue;
    private String status;
    private String undertaker;
    private String isOtherContract;
    private String mainContractInformation;
    private Boolean hasChildren;
    private List<ProjectContractDetailVO> children;
}
