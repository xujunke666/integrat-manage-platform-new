package cn.iocoder.yudao.module.achievement.enums;

import java.time.LocalDate;

/**
 * 公用常量
 *
 * @author wang
 * @since 2025-06-15
 */
public class CommonConstants {
    public static final short EXCEL_HEAD_FONT_SIZE = 12;

    public static final Integer NULL_VALUE = -1;

    public static final LocalDate NULL_DATE = LocalDate.of(1900,1,1);

    /** diffList返回的新增列表下标 */
    public static final Integer DIFF_CREATE = 0;
    /** diffList返回的更新列表下标 */
    public static final Integer DIFF_UPDATE = 1;
    /** diffList返回的删除列表下标 */
    public static final Integer DIFF_DELETE = 2;

    /**
     * 如果指定值是默认值，返回null；否则，返回其本身
     * 主要用于respVO
     *
     * @param value 指定值
     * @return 如果指定值是默认值，返回null；否则，返回其本身
     */
    public static Integer default2Null(Integer value) {
        return NULL_VALUE.equals(value) ? null : value;
    }

    /**
     * 如果指定值是null，返回默认值；否则，返回其本身
     * 主要用于saveReqVO
     *
     * @param value 指定值
     * @return 如果指定值是null，返回默认值；否则，返回其本身
     */
    public static Integer null2Default(Integer value) {
        return value == null ? NULL_VALUE : value;
    }

    /**
     * 如果指定值是null，返回0；否则，返回其本身
     * 主要用于saveReqVO
     *
     * @param value 指定值
     * @return 如果指定值是null，返回默认值；否则，返回其本身
     */
    public static Integer null2Zero(Integer value) {
        return value == null ? 0 : value;
    }

    /**
     * 如果指定值是null，返回默认值；否则，返回其本身
     * 主要用于saveReqVO
     *
     * @param value 指定值
     * @return 如果指定值是null，返回默认值；否则，返回其本身
     */
    public static String null2Default(String value) {
        return value == null ? "" : value;
    }

    /**
     * 如果指定值是null，返回默认值；否则，返回其本身
     * 主要用于saveReqVO
     *
     * @param value 指定值
     * @return 如果指定值是null，返回默认值；否则，返回其本身
     */
    public static LocalDate null2Default(LocalDate value) {
        return value == null ? NULL_DATE : value;
    }

    /**
     * 如果指定值是默认值，返回null；否则，返回其本身
     * 主要用于respVO
     *
     * @param value 指定值
     * @return 如果指定值是默认值，返回null；否则，返回其本身
     */
    public static LocalDate default2Null(LocalDate value) {
        return NULL_DATE.equals(value) ? null : value;
    }
}
