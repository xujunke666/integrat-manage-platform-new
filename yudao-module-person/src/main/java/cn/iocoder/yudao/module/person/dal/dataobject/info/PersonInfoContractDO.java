package cn.iocoder.yudao.module.person.dal.dataobject.info;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

import java.time.LocalDate;

/**
 * 人员合同信息 DO
 *
 * @author xu
 */
@TableName("person_info_contract")
@KeySequence("person_info_contract_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonInfoContractDO extends BaseDO {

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
     * 劳动合同类型
     */
    private String contractType;
    /**
     * 合同起始时间
     */
    private LocalDate contractStartDate;
    /**
     * 合同终止时间
     */
    private LocalDate contractEndDate;
    /**
     * 备注
     */
    private String remark;


}
