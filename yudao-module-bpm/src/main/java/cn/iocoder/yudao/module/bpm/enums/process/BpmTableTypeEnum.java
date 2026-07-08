package cn.iocoder.yudao.module.bpm.enums.process;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public enum BpmTableTypeEnum {

    TBXM("HTGL-TBXM", "投标项目"),
    CGXM("HTGL-CGXM", "采购项目"),
    GCJL("HTGL-GCJL", "工程监理"),
    JDPG("HTGL-JDPG", "监督评估"),
    KYXM("HTGL-KYXM", "科研项目"),
    XMGL("HTGL-XMGL", "项目管理"),
    ZXXM("HTGL-ZXXM", "咨询项目"),
    SQDGLCBTZXW("HTGL-SQD-GLCB-TZXW", "合同审签单-管理成本类合同或投资行为类合同"),
    SQDKYCX("HTGL-SQD-KYCX", "合同审签单-管理成本类合同或投资行为类合同"),
    SQDJYYW("HTGL-SQD-JYYW", "合同审签单-管理成本类合同或投资行为类合同"),
    RYZP("RYGL-RYZP", "招聘管理"),
    RYPX("RYGL-RYPX", "培训计划"),
    PYPB("RYGL-PYPB", "聘用报批"),
    SYQKH("RYGL-SYQKH", "试用期考核"),
    GWGLND("RYGL-GWGL-ND", "调岗管理-内调"),
    GWGLWD("RYGL-GWGL-WD", "调岗管理-外调"),
    LZGL("RYGL-LZGL", "离职管理"),
    RYZJ("RYGL-RYZJ", "人员增减情况"),
    RYGZ("RYGL-RYGZ", "新增人员工资定级"),
    LGHT("RYGL-LGHT", "劳动合同续订变更"),
    ZGGZ("RYGL-ZGGZ", "在职职工工资变更"),
    TXGL("RYGL-TXGL", "退休管理"),
    QJGL("RYGL-QJGL", "请假管理"),
    XMBGL_XMQD("XMBGL-XMQD", "项目启动"),
    XMBGL_ZLAQGL_SQYY("XMBGL-ZLAQGL-SQYY", "质量安全管理-申请用印"),
    XMBGL_ZLAQGL_XMXXTB("XMBGL-ZLAQGL-XMXXTB", "质量安全管理-项目信息填报");


    /**
     * 操作类型
     *
     */
    private final String type;
    /**
     * 操作名字
     */
    private final String name;


}
