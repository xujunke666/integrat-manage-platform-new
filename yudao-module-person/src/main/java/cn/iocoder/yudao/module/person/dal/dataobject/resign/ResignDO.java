package cn.iocoder.yudao.module.person.dal.dataobject.resign;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 离职审批 DO
 *
 * @author xu
 */
@TableName("person_resign")
@KeySequence("person_resign_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResignDO extends BaseDO {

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
     * 申请人-姓名
     */
    private String applicantName;
    /**
     * 申请人-离职日期
     */
    private LocalDate applicantResignDate;
    /**
     * 申请人-部门
     */
    private String applicantDept;
    /**
     * 离职类型
     */
    private String resignType;
    /**
     * 离职报告
     */
    private String resignReportIds;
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
     * 部门id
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
