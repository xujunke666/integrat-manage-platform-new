package cn.iocoder.yudao.module.person.dal.dataobject.info;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 人员-个人业绩 DO
 *
 * @author 张喆
 */
@TableName("person_info_performance")
@KeySequence("person_info_performance_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoPerformanceDO extends BaseDO {

    /**
     * 唯一标识符
     */
    @TableId
    private Long id;
    /**
     * 人员ID，关联person_info.id
     */
    private Long personId;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目类型
     */
    private String projectType;
    /**
     * 项目等级
     */
    private String projectLevel;
    /**
     * 担任岗位
     */
    private String jobPosition;
    /**
     * 服务期限
     */
    private String servicePeriod;
    /**
     * 上传相关资料文件ID，关联infra_file.id
     */
    private String performanceFileIds;


}
