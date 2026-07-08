package cn.iocoder.yudao.module.person.dal.dataobject.contractChange;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 劳动合同续订变更 DO
 *
 * @author xu
 */
@TableName("person_contract_change")
@KeySequence("person_contract_change_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractChangeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 流程编号
     */
    private String bpmId;
    /**
     * 年月
     */
    @TableField(value = "`year_month`")
    private String yearMonth;
    /**
     * 部门单位名称
     */
    private String deptUnitName;
    /**
     * 综合部经办人
     */
    private String generalDeptHandler;
    /**
     * 申请单位
     */
    private String applicantUnit;
    /**
     * 申请时间
     */
    private LocalDateTime applicantDate;
    /**
     * 部门经办人
     */
    @TableField(value = "`handler`")
    private String handler;
    /**
     * 填表日期
     */
    private LocalDateTime fillTableDate;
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
     * 用户id
     */
    private Long deptId;
    /**
     * 存储审批节点动态数据
     */
    private String formDatas;


}
