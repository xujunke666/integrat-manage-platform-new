package cn.iocoder.yudao.module.person.dal.dataobject.change;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 人员增减 DO
 *
 * @author 超级管理员
 */
@TableName("person_change")
@KeySequence("person_change_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Integer id;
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
     * 经办人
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

    /**
     * 流程结束时间
     */
    private LocalDate processEndTime;

    private String labelType;
}
