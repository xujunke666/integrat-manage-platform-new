package cn.iocoder.yudao.module.person.dal.dataobject.retirement;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 退休员工审核 DO
 *
 * @author 超级管理员
 */
@TableName("person_retirement_review")
@KeySequence("person_retirement_review_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetirementDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 申报日期
     */
    private LocalDateTime declareDate;
    /**
     * 部门单位
     */
    private String deptUnitName;
    /**
     * 员工姓名
     */
    private String applicantName;
    /**
     * 身份证
     */
    private String idCard;
    /**
     * 退休时间
     */
    private String retireTime;
    /**
     * 交接时间
     */
    private String handTime;
    /**
     * 情况1-附件ids
     */
    private String attachmentOneIds;
    /**
     * 情况1-附件ids
     */
    private String attachmentTwoIds;
    /**
     * 情况2-附件ids
     */
    private String attachmentThreeIds;
    /**
     * 经办人
     */
    private String operator;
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
