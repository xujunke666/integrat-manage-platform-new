package cn.iocoder.yudao.module.contract.service.summary;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

/**
 * 联动规则: 当模板某一列的值命中 triggerValues,自动清空 clearColumns 指定的列。
 *
 * 用例: 支出合同的 K 列(资金来源)选 "其他" 时,清空 M/N/O 列;
 *       选 "财政-项目支出" 或 "收入合同" 时,清空 L 列。
 */
@Data
@AllArgsConstructor
public class LinkageRule {

    /** 触发列(0-based) */
    private int triggerColumn;

    /** 触发值集合;任一命中即触发 */
    private Set<String> triggerValues;

    /** 受影响的列(0-based);命中后清空 */
    private int[] clearColumns;

}