package cn.iocoder.yudao.module.contract.enums;

import lombok.Getter;

@Getter
public enum ProjectNumPrefixConstants {

    TBXM("投标项目", "HTGL-TBXM"),
    TBXM_PREFIX("投标项目", "TB-"),

    CGXM("采购项目", "HTGL-CGXM"),
    CGXM_PREFIX("采购项目", "CG-"),

    GCJL("工程监理", "HTGL-GCJL"),
    GCJL_PREFIX("工程监理", "GCJL-"),

    JDPG("监督评估", "HTGL-JDPG"),
    JDPG_PREFIX("监督评估", "JDPG-"),

    KYXM("科研项目", "HTGL-KYXM"),
    KYXM_PREFIX("科研项目", "KY-"),

    XMGL("项目管理", "HTGL-XMGL"),
    XMGL_PREFIX("项目管理", "XMGL-"),

    ZXXM("咨询项目", "HTGL-ZXXM"),
    ZXXM_PREFIX("咨询项目", "ZX-"),



    SIGN_PREFIX("合同审签", "CJJL-"),
    SPLIT_LINE("分割线", "-");


    private final String name;
    private final String desc;

    ProjectNumPrefixConstants(String name, String desc) {
        this.desc = desc;
        this.name = name;
    }
}
