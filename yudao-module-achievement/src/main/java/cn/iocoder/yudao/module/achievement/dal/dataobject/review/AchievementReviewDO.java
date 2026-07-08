package cn.iocoder.yudao.module.achievement.dal.dataobject.review;

import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.FormData;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 成果审查 DO
 *
 * @author wang
 */
@TableName(value = "achievement_review", autoResultMap = true)
@KeySequence("achievement_review_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementReviewDO extends BaseDO {

    /**
     * 成果审查id
     */
    @TableId
    private Long id;
    /**
     * 审查类型: 1-成果审查, 2-咨询,3-交付, 4-用印申请
     */
    private Integer reviewType;
    /**
     * 项目id
     */
    private Long projectId;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 委托单位
     */
    private String clientName;
    /**
     * 项目所属单位（部门）id
     */
    private Long projectDeptId;
    /**
     * 项目所属单位（部门）
     */
    private String projectDept;
    /**
     * 生产单位（部门）id
     */
    private Long productionDeptId;
    /**
     * 生产单位（部门）
     */
    private String productionDept;
    /**
     * 生产单位（部门）负责人id
     */
    private Long productionManagerId;
    /**
     * 生产单位（部门）负责人
     */
    private String productionManager;
    /**
     * 项目类型
     *
     * 枚举 {@link TODO achv_project_category 对应的类}
     */
    private String projectCategory;
    /**
     * 是否重大项目: 0-重大, 1-一般
     *
     * 枚举 {@link TODO achv_project_level 对应的类}
     */
    private Integer isMajorProject;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 合同编号
     */
    private String contractNumber;
    /**
     * 合同内容
     */
    @TableField(select = false)
    private String contractContent;
    /**
     * 项目负责人id
     */
    private Long projectLeaderId;
    /**
     * 项目负责人
     */
    private String projectLeader;
    /**
     * 技术负责人id
     */
    private Long tecnicalLeaderId;
    /**
     * 技术负责人
     */
    private String tecnicalLeader;
    /**
     * 成果分类
     *
     * 枚举 {@link TODO achv_category 对应的类}
     */
    private String achievementCategory;
    /**
     * 成果类型
     *
     * 枚举 {@link TODO achv_type1_project 对应的类}
     */
    private String achievementType;
    /**
     * 成果级别
     *
     * 枚举 {@link TODO achv_level 对应的类}
     */
    private String achievementLevel;
    /**
     * 成果默认级别
     */
    private String defaultLevel;
    /**
     * 咨询类型
     */
    private Integer consultType;
    /**
     * 咨询方向
     */
    private String consultDirection;
    /**
     * 咨询时间
     */
    private LocalDateTime consultTime;
    /**
     * 咨询形式
     */
    private Integer consultForm;
    /**
     * 意向专家
     */
    private String intendedExpert;
    /**
     * 其他要求
     */
    @TableField(select = false)
    private String otherRequirement;
    /**
     * 备注
     */
    @TableField(select = false)
    private String remark;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 审批状态
     */
    private Integer processStatus;
    /**
     * 流程定义KEY
     */
    private String processDefinitionKey;
    /**
     * 流程发起人姓名
     */
    private String processStarter;
    /**
     * 流程开始时间
     */
    private LocalDateTime processStartTime;
    /**
     * 流程结束时间
     */
    private LocalDateTime processEndTime;
    /**
     * 流程审批数据
     */
    @TableField(typeHandler = JacksonTypeHandler.class, select = false)
    private List<FormData> formDatas;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 部门id
     */
    private Long deptId;

}
