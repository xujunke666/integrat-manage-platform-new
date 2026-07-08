package cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 采购评审 DO
 */
@TableName(value = "contract_purchase_review", autoResultMap = true)
@KeySequence("contract_vehicle_purchase_review_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseReviewDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 采购评审单据编号
     */
    private String purchaseDocNum;
    /**
     * 项目类型
     */
    private String projectType;
    /**
     * 项目类别
     */
    private String projectCategory;
    /**
     * 总工/副工
     */
    private String engineer;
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
     * 承接项目名称
     */
    private String projectName;
    /**
     * 承接项目合同编号
     */
    private String projectNumber;
    /**
     * 合同额（元）
     */
    private String contractAmount;
    /**
     * 供应商名称
     */
    private String supplierName;
    /**
     * 预算总额（元）
     */
    private String totalBudget;
    /**
     * 承接项目基本情况-合同签订时间
     */
    private LocalDateTime contractSignDate;
    /**
     * 承接项目基本情况-项目业主
     */
    private String projectOwner;
    /**
     * 承接项目基本情况-服务期限
     */
    private String servicePeriodProject;
    /**
     * 承接项目基本情况-工作内容
     */
    private String workContent;
    /**
     * 承接项目基本情况-采购理由
     */
    private String purchaseReason;
    /**
     * 供应商基本情况
     */
    private String suppliersInformation;
    /**
     * 采购内容标的物-工程
     */
    private String purchaseProject;
    /**
     * 采购内容标的物-货物
     */
    private String cargo;
    /**
     * 采购内容标的物-服务（项）
     */
    private String purchaseServiceItem;
    /**
     * 采购内容-服务期限
     */
    private String purchaseServicePeriod;
    /**
     * 采购内容-技术、质量及相关要求
     */
    private String otherRelatedRequirements;
    /**
     * 采购方式。1：招标采购，2：比选采购（询价/竞争性谈判/磋商等），3：直接采购
     */
    private String purchaseWay;
    /**
     * 相关附件
     */
    private String relevantAttachmentsIds;
    /**
     * 补充附件
     */
    private String supplementaryAttachmentsIds;
    /**
     * 申请单位
     */
    private String applyUnit;
    /**
     * 责任人
     */
    private String responsiblePerson;
    /**
     * 经办人
     */
    private String handler;
    /**
     * 申报日期
     */
    private LocalDateTime declarationDate;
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
    /**
     * 自动生成的合同编号
     */
    private String autoGenNumber;

    /**
     * 审签单ID
     */
    private Long reviewSignId;

    /**
     * 工程开关 (1:true,0:false)
     */
    private Boolean purchaseProjectSwitch;

    /**
     * 货物开关
     */
    private Boolean cargoSwitch;

    /**
     * 服务开关
     */
    private Boolean purchaseServiceSwitch;
}