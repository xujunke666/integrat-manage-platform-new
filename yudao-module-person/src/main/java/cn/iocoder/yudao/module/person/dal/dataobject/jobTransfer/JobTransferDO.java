package cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 调岗管理 DO
 *
 * @author xu
 */
@TableName("person_job_transfer")
@KeySequence("person_job_transfer_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobTransferDO extends BaseDO {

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
     * 类型  1:内调 2:外调
     */
    private String transferType;
    /**
     * 申报日期
     */
    private LocalDateTime declareDate;
    /**
     * 调入项目部（站、室）
     */
    private String transferInProjectDepartment;
    /**
     * 调出项目部（站、室）
     */
    private String transferOutProjectDepartment;
    /**
     * 调入单位
     */
    private String transferInUnit;
    /**
     * 调出单位
     */
    private String transferOutUnit;
    /**
     * 调入部门
     */
    private String transferInDepartment;
    /**
     * 调出部门
     */
    private String transferOutDepartment;
    /**
     * 调动员工姓名
     */
    private String employeeName;
    /**
     * 身份证号
     */
    private String idCard;
    /**
     * 调动类别
     */
    private String transferCategory;
    /**
     * 拟到新岗位日期
     */
    private LocalDateTime transferInTime;
    /**
     * 调出时间
     */
    private LocalDateTime transferOutTime;
    /**
     * 借调期限开始时间
     */
    private LocalDateTime secondmentStartTime;
    /**
     * 借调期限结束时间
     */
    private LocalDateTime secondmentEndTime;
    /**
     * 调动原因
     */
    private String transferReason;
    /**
     * 经办人
     */
    private String operator;
    /**
     * 调入项目部负责人
     */
    private String transferInProjectLeader;
    /**
     * 调出项目部负责人
     */
    private String transferOutProjectLeader;
    /**
     * 部门（单位负责人）负责人
     */
    private String unitLeader;
    /**
     * 调入部门负责人
     */
    private String transferInDepartmentLeader;
    /**
     * 调出部门负责人
     */
    private String transferOutDepartmentLeader;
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
}
