package cn.iocoder.yudao.module.person.dal.dataobject.info;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 人员职业证书 DO
 *
 * @author xu
 */
@TableName("person_info_certificate")
@KeySequence("person_info_certificate_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoCertificateDO extends BaseDO {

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
     * 证书名称
     */
    private String certificateName;
    /**
     * 证书类型
     */
    private String certificateType;
    /**
     * 证书文件ID，关联infra_file.id
     */
    private String certificateFileIds;
    /**
     * 获得时间
     */
    private LocalDate obtainTime;
    /**
     * 证书截止日期
     */
    private LocalDate certificateExpiryDate;
    /**
     * 证书编号
     */
    private String certificateNumber;
    /**
     * 注册编号
     */
    private String registrationNumber;
    /**
     * 注册证书专业
     */
    private String registrationCertificateMajor;
    /**
     * 注册时间-开始时间
     */
    private LocalDate registrationStartTime;
    /**
     * 注册时间-结束时间
     */
    private LocalDate registrationEndTime;
    /**
     * 备注
     */
    private String remark;


}
