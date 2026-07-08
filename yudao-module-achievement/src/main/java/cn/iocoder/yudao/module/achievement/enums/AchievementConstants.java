package cn.iocoder.yudao.module.achievement.enums;

/**
 * 技术成果模块常量
 */
public class AchievementConstants {
    /** 技术成果审查流程定义 */
    public static final String PDK_REVIEW = "CGSC-JSCGSC";

    /** 技术成果咨询流程 */
    public static final String PDK_CONSULT = "CGSC-CONSULT";

    /** 技术成果交付流程 */
    public static final String PDK_DELIVERY = "CGSC-DELIVERY";

    /** 用印申请流程 */
    public static final String PDK_SEAL = "CGSC-SEAL";

    /** 技术成果审查修订状态 - 待提交 */
    public static final Integer REVISE_WAIT_SUBMIT = 1;

    /** 技术成果审查修订状态 - 已提交 */
    public static final Integer REVISE_SUBMITTED = 2;

    /** 技术成果审查修订状态 - 待失效 */
    public static final Integer REVISE_WAIT_INVALID = 3;

    /** 技术成果审查修订状态 - 已失效 */
    public static final Integer REVISE_INVALID = 4;
}
