package cn.iocoder.yudao.module.person.dal.dataobject.trainPlan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

/**
 * 人员培训计划审批 DO
 *
 * @author 超级管理员
 */
@TableName("person_train_plan")
@KeySequence("person_train_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainPlanDO extends BaseDO {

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
     * 培训名称
     */
    private String trainName;
    /**
     * 培训人员-选项内容
     */
    private String trainPersonContent;
    /**
     * 培训人员-填写内容
     */
    private String trainPersonWriteContent;
    /**
     * 培训人员-相关附件-id
     */
    private String trainPersonLinkIds;
    /**
     * 培训时间-开始时间
     */
    private Date trainStartDate;
    /**
     * 培训时间-截止时间
     */
    private Date trainEndDate;
    /**
     * 培训地点
     */
    private String trainLocation;
    /**
     * 培训费用
     */
    private String trainCost;
    /**
     * 培训内容
     */
    private String trainContent;
    /**
     * 经办人
     */
    private String handler;
    /**
     * 申请部门
     */
    private String applicantDept;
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

    private LocalDate handlerDateTime;
}
