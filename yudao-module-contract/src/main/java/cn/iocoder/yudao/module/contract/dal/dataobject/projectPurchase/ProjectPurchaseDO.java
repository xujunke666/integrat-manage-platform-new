package cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 合同管理-项目/采购评审 DO
 *
 * @author xu
 */
@TableName(value = "contract_project_purchase")
@KeySequence("contract_project_purchase_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectPurchaseDO extends BaseDO {
    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目类型：BID-投标, DIRECT-直接委托, PROCUREMENT-采购
     */
    private String projectType;
    /**
     * 项目编号
     */
    private String projectNumber;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目负责人id
     */
    private String projectLeaderId;
    /**
     * 项目负责人名称
     */
    private String projectLeaderName;
    /**
     * 项目负责人部门
     */
    private String projectLeaderDept;
    /**
     * 项目金额
     */
    private String projectAmount;
    /**
     * 流程发起时间
     */
    private Long processStartTime;
    /**
     * 流程结束时间
     */
    private Long processEndTime;
    /**
     * 当前节点名称
     */
    private String currentNode;
    /**
     * 当前节点编码
     */
    private String currentNodeCode;
    /**
     * 流程状态：NOT_STARTED-未发起, APPROVING-审批中, ARCHIVED-已归档, TERMINATED-流程终止
     */
    private String processStatus;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 招标编号
     */
    private String tenderNumber;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 针对采购评审表设置的项目编号
     */
    private String autoGenNumber;


}
