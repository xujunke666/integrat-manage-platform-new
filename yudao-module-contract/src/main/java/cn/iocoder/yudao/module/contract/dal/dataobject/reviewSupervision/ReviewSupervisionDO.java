package cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 项目要求确定与评审表（监督评估） DO
 *
 * @author xu
 */
@TableName(value = "contract_review_supervision", autoResultMap = true)
@KeySequence("contract_review_supervision_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewSupervisionDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目编号
     */
    private String projectNumber;
    /**
     * 委托单位
     */
    private String clientOrganization;
    /**
     * 联系人id
     */
    private String contactPersonId;
    /**
     * 联系人名字
     */
    private String contactPersonName;
    /**
     * 联系人（电话）
     */
    private String contactPersonPhone;
    /**
     * 项目金额（万元）
     */
    private String projectAmount;
    /**
     * 项目负责人id
     */
    private String projectLeaderId;
    /**
     * 项目负责人名称
     */
    private String projectLeaderName;
    /**
     * 项目负责人部门
     */
    private String projectLeaderDept;
    /**
     * 工作内容
     */
    private String workContent;
    /**
     * 工作要求
     */
    private String jobRequirements;
    /**
     * 拟投入资源
     */
    private String proposedInvestmentResources;
    /**
     * 计划服务期限
     */
    private String planServiceDuration;
    /**
     * 风险分析
     */
    private String riskAnalysis;
    /**
     * 申报单位
     */
    private String declaringUnit;
    /**
     * 经办人
     */
    private String handler;
    /**
     * 申报日期
     */
    private LocalDate declarationDate;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 审批状态
     */
    private String processStatus;
    /**
     * 用户id
     */
    private Long userId;


}