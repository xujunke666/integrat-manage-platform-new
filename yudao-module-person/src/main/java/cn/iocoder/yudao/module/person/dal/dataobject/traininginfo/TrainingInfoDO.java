package cn.iocoder.yudao.module.person.dal.dataobject.traininginfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 培训信息汇总 DO
 *
 * @author shiyi
 */
@TableName("person_training_info")
@KeySequence("person_training_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainingInfoDO extends BaseDO {

    /**
     * 序号（主键）
     */
    @TableId
    private Long id;
    /**
     * 培训班名称
     */
    private String trainingName;
    /**
     * 培训内容
     */
    private String trainingContent;
    /**
     * 培训形式
     */
    private String trainingFormat;
    /**
     * 培训开始时间
     */
    private LocalDateTime startTime;
    /**
     * 培训结束时间
     */
    private LocalDateTime endTime;
    /**
     * 主办单位
     */
    private String sponsorUnit;
    /**
     * 承办单位
     */
    private String organizerUnit;
    /**
     * 培训学时
     */
    private BigDecimal trainingHours;
    /**
     * 备注
     */
    private String remark;
    /**
     * 学习附件
     */
    private String studyAttachment;


}