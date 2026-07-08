package cn.iocoder.yudao.module.qualitysafety.dal.dataobject.sealApplication;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 用印申请 DO
 *
 * @author xu
 */
@TableName("quality_safety_seal_application")
@KeySequence("quality_safety_seal_application_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SealApplicationDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目管理ID
     */
    private Long projectManageId;
    /**
     * 质量安全文件id
     */
    private Long qualitySafetyFileId;
    /**
     * 类别
     */
    private String category;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目类别
     */
    private String projectCategory;
    /**
     * 报送单位
     */
    private String submittingUnit;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 报审资料类别
     */
    private String reviewMaterialCategory;
    /**
     * 工程概况
     */
    private String projectOverview;
    /**
     * 报审内容简介
     */
    private String reviewContentBrief;
    /**
     * 附件
     */
    private String attachment;
    /**
     * 填报人
     */
    private String filler;
    /**
     * 填表日期
     */
    private LocalDate fillDate;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 审批状态
     */
    private String processStatus;
    /**
     * 存储审批节点动态数据
     */
    private String formDatas;

}
