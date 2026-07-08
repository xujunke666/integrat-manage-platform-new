package cn.iocoder.yudao.module.person.dal.dataobject.check;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 试用期考核 DO
 *
 * @author xu
 */
@TableName("person_check")
@KeySequence("person_check_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckDO extends BaseDO {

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
     * 姓名
     */
    private String name;
    /**
     * 所在单位
     */
    private String employOrgan;
    /**
     * 试用期开始时间
     */
    private LocalDate trialPeriodStartTime;
    /**
     * 试用期结束时间
     */
    private LocalDate trialPeriodEndTime;
    /**
     * 工作绩效
     */
    private String workPerformance;
    /**
     * 工作能力
     */
    private String workAbility;
    /**
     * 工作态度
     */
    private String workAttitude;
    /**
     * 综合素质
     */
    private String compreQuality;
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
