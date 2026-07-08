package cn.iocoder.yudao.module.person.dal.dataobject.leaveReport;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 请假报告 DO
 *
 * @author 超级管理员
 */
@TableName("person_leave_report")
@KeySequence("person_leave_report_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveReportDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 请假类型
     */
    private String leaveReportType;
    /**
     * 单位
     */
    private String deptUnitName;
    /**
     * 姓名
     */
    private String applicantName;
    /**
     * 备注
     */
    private String remark;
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
     * 经办人
     */
    private String handler;
    /**
     * 填表日期
     */
    private LocalDate fillTableDate;

}
