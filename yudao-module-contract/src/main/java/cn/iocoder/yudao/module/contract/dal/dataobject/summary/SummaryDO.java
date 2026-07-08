package cn.iocoder.yudao.module.contract.dal.dataobject.summary;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 合同汇总 DO
 *
 * @author xu
 */
@TableName("contract_summary")
@KeySequence("contract_summary_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SummaryDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目类型
     */
    private String projectType;
    /**
     * 合同编号
     */
    private String contractNumber;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 项目名
     */
    private String projectName;
    /**
     * 项目当前进度
     */
    private String projectNowProgress;
    /**
     * 项目类别
     */
    private String projectCategory;
    /**
     * 合同金额（万元）
     */
    private BigDecimal contractAmount;
    /**
     * 委托单位
     */
    private String clientOrganization;
    /**
     * 合同主要内容
     */
    private String contractMainContent;
    /**
     * 履约期限
     */
    private String performanceDeadline;
    /**
     * 费用及付款方式
     */
    private String feesPaymentTerms;
    /**
     * 合同签订日期
     */
    private LocalDateTime contractSignDate;
    /**
     * 生产单位
     */
    private String productionUnit;
    /**
     * 合同承办人
     */
    private String organizePerson;
    /**
     * 移交人
     */
    private String transferor;
    /**
     * 移交日期
     */
    private LocalDateTime transferDate;
    /**
     * 存档情况
     */
    private String archiveStatus;
    /**
     * 备注
     */
    private String remark;
    /**
     * 到款实时情况
     */
    private String paymentNowSituation;
    /**
     * 付款实时情况
     */
    private String disburseNowSituation;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 部门ID
     */
    private Long deptId;


}
