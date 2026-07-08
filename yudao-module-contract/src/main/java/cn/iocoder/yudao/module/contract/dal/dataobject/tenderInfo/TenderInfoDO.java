package cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 招标/采购项目信息 DO
 */
@TableName(value = "contract_tender_info",autoResultMap = true)
@KeySequence("contract_vehicle_tender_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TenderInfoDO extends BaseDO {

    /**
     * 主键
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
     * 招标编号
     */
    private String tenderNumber;
    /**
     * 是否重大项目（0否 1是）
     */
    private String isMajor;
    /**
     * 工程等级
     */
    private String engineeringGrade;
    /**
     * 项目规模
     */
    private String projectScale;
    /**
     * 项目类别
     */
    private String projectCategory;
    /**
     * 招标人
     */
    private String tenderer;
    /**
     * 招标人级别
     */
    private String bidderLevel;
    /**
     * 招标形式
     */
    private String tenderForm;
    /**
     * 招标代理机构
     */
    private String agency;
    /**
     * 开标方式
     */
    private String openingMethod;
    /**
     * 交易平台及网址
     */
    private String tradingPlatform;
    /**
     * 投标保证金额（万元）
     */
    private BigDecimal bidBondAmountWan;
    /**
     * 招标控制价（万元）
     */
    private BigDecimal controlPriceWan;
    /**
     * 投标截止时间
     */
    private LocalDateTime bidDeadline;
    /**
     * 开标时间
     */
    private LocalDateTime bidOpeningTime;
    /**
     * 生产部门或单位
     */
    private String productionUnit;
    /**
     * 项目负责人id
     */
    private String projectLeaderId;
    /**
     * 项目负责人名称
     */
    private String projectLeaderName;
    /**
     * 项目负责人电话
     */
    private String projectLeaderMobile;
    /**
     * 是否联合体
     */
    private String isUnion;
    /**
     * 联合体单位
     */
    private String consortiumUnits;
    /**
     * 标书格式
     */
    private String proposalFormat;
    /**
     * 标书编制截止时间
     */
    private LocalDateTime proposalDeadline;
    /**
     * 标书配合人员
     */
    private String proposalSupportStaff;
    /**
     * 招标公告、招标文件（概要/附件）
     */
    private String tenderDocuments;
    /**
     * 项目概况与招标范围
     */
    private String projectOverview;
    /**
     * 投标人资格要求
     */
    private String bidderQualificationRequirements;
    /**
     * 拟投入资源
     */
    private String plannedResources;
    /**
     * 投标文件安排到场人员
     */
    private String biddersScheduledPersonnel;
    /**
     * 投标文件未安排/未实到场人员
     */
    private String biddersNoShowPersonnel;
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
