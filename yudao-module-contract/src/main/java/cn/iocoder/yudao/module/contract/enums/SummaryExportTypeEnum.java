package cn.iocoder.yudao.module.contract.enums;

import cn.iocoder.yudao.module.contract.service.summary.LinkageRule;
import lombok.Getter;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 合同汇总按模板导出 - 模板类型枚举
 *
 * 当前模板里只有"合同主表"一个 sheet,不再有附表;
 * detailSheetName 保留为可空,留接口以后真有附表时再加。
 */
@Getter
public enum SummaryExportTypeEnum {

    INCOME("income", "收入合同",
            "template/收入合同结构化信息-模板.xlsx",
            "合同主表",
            null,
            "合同汇总-收入合同.xlsx",
            Collections.emptyList()),

    EXPENSE("expense", "支出合同",
            "template/支出合同结构化信息-模板.xlsx",
            "合同主表",
            null,
            "合同汇总-支出合同.xlsx",
            Arrays.asList(
                    // 资金来源(索引 10)="其他" → 清空 M/N/O (索引 12/13/14),L 留给"其他来源"填值
                    new LinkageRule(10, new HashSet<>(Arrays.asList("其他")), new int[]{12, 13, 14}),
                    // 资金来源(索引 10)="财政-项目支出" 或 "收入合同" → 清空 L (索引 11),M/N/O 留给对应项目信息填值
                    new LinkageRule(10, new HashSet<>(Arrays.asList("财政-项目支出", "收入合同")), new int[]{11})
            ));

    private final String code;
    private final String desc;
    private final String templatePath;
    private final String mainSheetName;
    /**
     * 附表 sheet 名;null 表示模板里没有附表,render 时直接跳过附表渲染
     */
    private final String detailSheetName;
    private final String fileName;
    /**
     * 联动规则列表;渲染数据行后按规则清列
     */
    private final List<LinkageRule> linkageRules;

    SummaryExportTypeEnum(String code, String desc, String templatePath,
                          String mainSheetName, String detailSheetName, String fileName,
                          List<LinkageRule> linkageRules) {
        this.code = code;
        this.desc = desc;
        this.templatePath = templatePath;
        this.mainSheetName = mainSheetName;
        this.detailSheetName = detailSheetName;
        this.fileName = fileName;
        this.linkageRules = linkageRules;
    }

    public static SummaryExportTypeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (SummaryExportTypeEnum e : values()) {
            if (e.code.equalsIgnoreCase(code)) {
                return e;
            }
        }
        return null;
    }
}
