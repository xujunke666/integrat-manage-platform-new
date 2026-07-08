package cn.iocoder.yudao.module.person.dal.dataobject.hire;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 招聘管理 DO
 *
 * @author xu
 */
@TableName("person_hire")
@KeySequence("person_hire_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class HireDO extends BaseDO {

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
     * 申请单位及项目
     */
    private String applyUnit;
    /**
     * 招聘理由
     */
    private String hireReason;
    /**
     * 招聘明细
     */
    private String hireDetail;
    /**
     * 经办人
     */
    private String handler;
    /**
     * 分管总工
     */
    private String chiefEngineerAuditor;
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


}
