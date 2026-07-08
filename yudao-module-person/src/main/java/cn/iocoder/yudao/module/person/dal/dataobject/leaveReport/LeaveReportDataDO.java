package cn.iocoder.yudao.module.person.dal.dataobject.leaveReport;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 请假报告关联 DO
 *
 * @author 超级管理员
 */
@TableName("person_leave_report_data")
@KeySequence("person_leave_report_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveReportDataDO extends BaseDO {

    /**
     * 唯一标识符
     */
    @TableId
    private Long id;
    /**
     * 请假报告ID，关联person_leave_report.id
     */
    private Long personLeaveReportId;
    /**
     * 起止时间
     */
    private String startEndTime;
    /**
     * 地点
     */
    private String location;
    /**
     * 事由
     */
    private String reason;


}
