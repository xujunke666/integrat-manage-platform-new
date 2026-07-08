package cn.iocoder.yudao.module.contract.service.summary;

import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.module.contract.enums.SummaryExportTypeEnum;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.core.io.ClassPathResource;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 合同汇总按模板导出 - POI 模板渲染
 *
 * 流程:加载 classpath: 下的 .xlsx 模板 -> 复制表头样式写数据行 -> 写出到 HttpServletResponse。
 *
 * 模板里当前只有"合同主表"一个 sheet;附表 detailSheetName 留 null,以后真要加附表再扩展。
 * 模板"合同主表" sheet 的表头(第 1 行)是已经调好颜色/字体/合并/行高的,
 * 数据行从第 2 行(行索引 1)开始追加,沿用表头单元格样式,保证视觉一致。
 */
public class SummaryTemplateRender {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy/M/d");

    private SummaryTemplateRender() {
    }

    /**
     * 渲染入口
     *
     * @param type     模板类型
     * @param rows     中间数据
     * @param response HTTP 响应
     */
    public static void render(SummaryExportTypeEnum type,
                              List<SummaryRow> rows,
                              HttpServletResponse response) throws IOException {
        try (InputStream is = new ClassPathResource(type.getTemplatePath()).getInputStream();
             Workbook wb = WorkbookFactory.create(is)) {

            Sheet mainSheet = wb.getSheet(type.getMainSheetName());
            if (mainSheet == null) {
                throw new IllegalStateException("模板里找不到 sheet: " + type.getMainSheetName());
            }
            fillMainSheet(mainSheet, rows, type, wb);

            writeResponse(wb, type, response);
        }
    }

    // ========= 主表(30/51 列) =========

    private static void fillMainSheet(Sheet sheet, List<SummaryRow> rows, SummaryExportTypeEnum type, Workbook wb) {
        int headerIdx = resolveHeaderRowIdx(sheet);
        Row header = sheet.getRow(headerIdx);
        if (header == null) {
            throw new IllegalStateException("模板主表第 " + (headerIdx + 1) + " 行(表头)为空");
        }
        short headerHeight = header.getHeight();
        CellStyle plainDataStyle = getOrCreatePlainDataStyle(wb, header);

        for (int i = 0; i < rows.size(); i++) {
            Row dataRow = sheet.createRow(i + headerIdx + 1);
            dataRow.setHeight(headerHeight);
            if (type == SummaryExportTypeEnum.INCOME) {
                writeIncomeRow(dataRow, rows.get(i), plainDataStyle);
            } else {
                writeExpenseRow(dataRow, rows.get(i), plainDataStyle);
            }
            // 联动规则: 根据 trigger 列的值,清空后续关联列
            applyLinkageRules(dataRow, type.getLinkageRules());
        }
    }

    /**
     * 解析表头所在行索引。
     * 模板第 1 行(索引 0)是"板块分组"行(包含合并单元格,首格为 "合同基本信息") → 表头在 R2(索引 1);
     * 否则(老模板或单层模板)→ 表头在 R1(索引 0)。
     */
    static int resolveHeaderRowIdx(Sheet sheet) {
        Row row0 = sheet.getRow(0);
        if (row0 == null) {
            return 0;
        }
        Cell firstCell = row0.getCell(0);
        if (firstCell == null || firstCell.getCellType() != CellType.STRING) {
            return 0;
        }
        String firstValue = firstCell.getStringCellValue();
        if (firstValue == null) {
            return 0;
        }
        String trimmed = firstValue.trim();
        if (trimmed.startsWith("合同基本信息")) {
            return 1;
        }
        return 0;
    }

    /**
     * 数据行样式:无填充、黑字、不加粗,保留表头的字体名/字号(宋体/10pt)。
     * 一次渲染只生成一次,所有数据行共用。
     */
    static CellStyle getOrCreatePlainDataStyle(Workbook wb, Row header) {
        CellStyle plain = wb.createCellStyle();
        Font plainFont = wb.createFont();
        if (header != null) {
            Cell firstHeader = header.getCell(0);
            if (firstHeader != null && firstHeader.getCellStyle() != null) {
                short fontIdx = (short) firstHeader.getCellStyle().getFontIndexAsInt();
                if (fontIdx >= 0) {
                    Font headerFont = wb.getFontAt(fontIdx);
                    if (headerFont != null) {
                        plainFont.setFontName(headerFont.getFontName());
                        plainFont.setFontHeightInPoints(headerFont.getFontHeightInPoints());
                    }
                }
            }
        }
        if (plainFont.getFontName() == null || plainFont.getFontName().isEmpty()) {
            plainFont.setFontName("宋体");
        }
        if (plainFont.getFontHeightInPoints() == 0) {
            plainFont.setFontHeightInPoints((short) 10);
        }
        // 黑字、不加粗
        plainFont.setColor(IndexedColors.AUTOMATIC.getIndex());
        plain.setFont(plainFont);
        // 无填充
        plain.setFillPattern(FillPatternType.NO_FILL);
        plain.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
        plain.setFillBackgroundColor(IndexedColors.AUTOMATIC.getIndex());
        return plain;
    }

    /**
     * 应用联动规则: 遍历每条规则,读取触发列的值,命中即清空 clearColumns。
     */
    private static void applyLinkageRules(Row dataRow, java.util.List<LinkageRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return;
        }
        for (LinkageRule rule : rules) {
            Cell trigger = dataRow.getCell(rule.getTriggerColumn());
            if (trigger == null || trigger.getCellType() != CellType.STRING) {
                continue;
            }
            String val = trigger.getStringCellValue();
            if (val != null && rule.getTriggerValues().contains(val)) {
                for (int col : rule.getClearColumns()) {
                    Cell c = dataRow.getCell(col);
                    if (c != null) {
                        c.setBlank();
                    }
                }
            }
        }
    }

    /**
     * 收入合同
     * @param dataRow
     * @param r
     * @param plainDataStyle
     */
    private static void writeIncomeRow(Row dataRow, SummaryRow r, CellStyle plainDataStyle) {
        // A 合同编号
        setString(dataRow, 0, r.getContractNumber(), plainDataStyle);
        // B 合同名称
        setString(dataRow, 1, r.getContractName(), plainDataStyle);
        // C 合同币种(固定)
        setString(dataRow, 2, "人民币", plainDataStyle);
        // D 合同金额(元): 万元 × 10000
        setNumber(dataRow, 3, r.getContractAmount(), plainDataStyle);
        // E 合同甲方名称
        setString(dataRow, 4, r.getClientOrganization(), plainDataStyle);
        // F 合同乙方名称
        setString(dataRow, 5, "长江水利水电开发集团（湖北）有限公司/长江工程监理咨询有限公司（湖北）", plainDataStyle);
        //TODO G/H 乙方签署人身份 (固定法人)
        setString(dataRow, 6, "法人", plainDataStyle);
        //TODO G/H 乙方签署人姓名  查询法人岗位回显姓名
        setString(dataRow, 7, r.getLegalRepresentativeName(), plainDataStyle);
        // I 合同主要内容
        setString(dataRow, 8, r.getContractMainContent(), plainDataStyle);
        // J 备注
        setString(dataRow, 9, r.getRemark(), plainDataStyle);
        // K 是否进行业主资信调查(固定:是)
        setString(dataRow, 10, "是", plainDataStyle);
        // L 达到'三重一大'决策限额(固定:否)
        setString(dataRow, 11, "否", plainDataStyle);
        // M  决策方式
        setString(dataRow, 12, "", plainDataStyle);
        // N  会议形式
        setString(dataRow, 13, "", plainDataStyle);
        // O 其他决策方式
        setString(dataRow, 14, "", plainDataStyle);
        // P 其他会议形式
        setString(dataRow, 15, "", plainDataStyle);
        //TODO Q 最终审批人身份(默认:总经理)
        setStringWithDefault(dataRow, 16, r.getFinalApproveJobTitle(), "总经理",plainDataStyle);
        //TODO R 最终审批人姓名  总经理姓名
        setString(dataRow, 17, r.getManagerName(), plainDataStyle);
        // S 项目获取方式: review_sign.contract_undertake_method == "直接委托" → "项目洽谈";否则 → "投标"
        setString(dataRow, 18, r.getProjectAcquisitionWay(), plainDataStyle);
        // T 其他项目获取方式
        setString(dataRow, 19, "", plainDataStyle);
        // U 项目投标主体: review_sign.review_type=HTGL-TBXM 时取 contract_tender_info.is_union(是/否);
        //                其他类型 review_sign 不关联 tender_info,默认"无"
        setString(dataRow, 20, r.getIsUnion(), plainDataStyle);
        // V 其他投标主体
        setString(dataRow, 21, "", plainDataStyle);
        // W 联合体投标: review_sign.review_type=HTGL-TBXM 且 is_union=是 时取 contract_tender_info.consortium_units;
        //              否则默认"无"
        setString(dataRow, 22, r.getConsortiumUnits(), plainDataStyle);
        // X 合同签署日期
        setString(dataRow, 23, formatDate(r.getContractSignDate()), plainDataStyle);
        // Y 履约期限
        setString(dataRow, 24, "已约定", plainDataStyle);
        // Z 履约开始日期
        setString(dataRow, 25, formatDate(r.getContractExecStartTime()), plainDataStyle);
        // AA 履约结束日期
        setString(dataRow, 26, formatDate(r.getContractExecEndTime()), plainDataStyle);
        // AB 乙方合同签署人是否是单位法定代表人
        setString(dataRow, 27, "是", plainDataStyle);
        // AC 合同执行状态
        setString(dataRow, 28, "执行中", plainDataStyle);
        // AD 是否验收(固定:否)
        setString(dataRow, 29, "否", plainDataStyle);
    }

    private static void writeExpenseRow(Row dataRow, SummaryRow r, CellStyle plainDataStyle) {
        // A 合同编号
        setString(dataRow, 0, r.getContractNumber(), plainDataStyle);
        // B 合同名称
        setString(dataRow, 1, r.getContractName(), plainDataStyle);
        // C 合同币种(固定)
        setString(dataRow, 2, "人民币", plainDataStyle);
        // D 合同金额(元)
        setNumber(dataRow, 3, r.getContractAmount(), plainDataStyle);
        // E 合同甲方名称(固定:水电集团-监理公司)
        setString(dataRow, 4, "长江水利水电开发集团（湖北）有限公司/长江工程监理咨询有限公司（湖北）", plainDataStyle);
        // F 承办部门
        setString(dataRow, 5, r.getDeptName(), plainDataStyle);
        // G 合同乙方名称 (支出合同"委托单位"实际是乙方)
        setString(dataRow, 6, r.getClientOrganization(), plainDataStyle);
        // H 甲方合同签署人身份(房屋租赁/办公设备类 → "无";否则 = dept.leader 的 person_info.jobTitle)
        setString(dataRow, 7, r.getPartyASignerTitle(), plainDataStyle);
        // I 甲方合同签署人姓名(同上;否则 = dept.leader 的 admin_user.nickname)
        setString(dataRow, 8, r.getPartyASignerName(), plainDataStyle);
        // J 合同主要内容
        setString(dataRow, 9, r.getContractMainContent(), plainDataStyle);
        // K 资金来源
        setString(dataRow, 10, r.getCapitalSource(), plainDataStyle);
        // L TODO 其他来源(条件判断:如果该列填写有值且为其他，则清空后面三列)
        setString(dataRow, 11, "", plainDataStyle);
        // M TODO 财政项目/收入合同名称(条件判断处理是否被清空)
        setString(dataRow, 12, "", plainDataStyle);
        // N TODO 财政项目/收入合同金额币种 (条件判断处理是否被清空)
        setString(dataRow, 13, "人民币", plainDataStyle);
        // O TODO 财政项目/收入合同金额(元)(条件判断处理是否被清空)
        setString(dataRow, 14, "", plainDataStyle);
        // P 备注 （固定空）
        setString(dataRow, 15, "", plainDataStyle);
        // Q 委托理由(原模板要求复用主要内容)
        setString(dataRow, 16, r.getContractMainContent(), plainDataStyle);
        //TODO R 是否达到"三重一大"决策限额(固定:否 还是根据是否上会这个字段来决定该字段的值)
        setString(dataRow, 17, r.getIsAttendMeeting(), plainDataStyle);
        // S 决策方式(review_sign.is_attend_meeting 是 → 会议;否则 → 审批)
        setString(dataRow, 18, r.getDecisionMethod(), plainDataStyle);
        // T 其他决策方式 （默认无）
        setStringWithDefault(dataRow, 19, "","无", plainDataStyle);
        // U  TODO 会议形式 默认总经理办公会 (实际值应该去合同审签里面拿)
        setStringWithDefault(dataRow, 20, r.getMeetingType(),"总经理办公会", plainDataStyle);
        // V 其他会议形式 （默认为空）
        setStringWithDefault(dataRow, 21, "","", plainDataStyle);
        // W 最终审批人身份: 租车租房 → 分管领导;否则 → 董事长 (按业务分类静态判定,与 AL 列流程最后审批人无关)
        setString(dataRow, 22, r.getFinalApproverTitleForW(), plainDataStyle);
        // X 最终审批人姓名: W 列对应岗位的人员姓名
        setString(dataRow, 23, r.getFinalApproverNameForX(), plainDataStyle);
        // Y 项目采购类型
        setString(dataRow, 24, "其他", plainDataStyle);
        // Z 其他项目采购类型
        setString(dataRow, 25, "非政府采购", plainDataStyle);
        // AA 采购计划
        setString(dataRow, 26, "按项目情况，根据单位管理要求进行", plainDataStyle);
        // AB 采购方式: contract_purchase_review.purchase_way (1=招标采购/2=比选采购/3=直接采购)
        setString(dataRow, 27, r.getPurchaseWay(), plainDataStyle);
        // AC 其他采购方式: 联动派生 —— AB 含"其他"时填"比选";否则空
        setString(dataRow, 28, containsOther(r.getPurchaseWay()) ? "比选" : "", plainDataStyle);
        // AD 开始实施采购时间: contract_purchase_review.declaration_date (申报日期)
        setString(dataRow, 29, formatDate(r.getPurchaseStartDate()), plainDataStyle);
        // AE 响应文件是否完整(固定:是)
        setString(dataRow, 30, "是", plainDataStyle);
        // AF 是否展开资信调查(固定:是)
        setString(dataRow, 31, "是", plainDataStyle);
        // AG 供应商确定时间(合同审签表最后一个人签字的时间,即流程最后一个已完成任务的 endTime)
        setString(dataRow, 32, formatDate(r.getSupplierConfirmTime()), plainDataStyle);
        // AH 承办人姓名
        setString(dataRow, 33, r.getOrganizePerson(), plainDataStyle);
        // AI 承办部门审核人姓名(dept.leader 的 admin_user.nickname)
        setString(dataRow, 34, r.getOrganizeDeptName(), plainDataStyle);
        // AJ 涉及的相关管理部门名称: 字段来源 contract_review_sign.business_classify
        // 一级类目 → 管理部门(财务资产部/综合部/质量安全监督部/计划经营部)映射在 SummaryServiceImpl 中实现
        setString(dataRow, 35, r.getRelatedManageDeptName(), plainDataStyle);
        // AK 涉及的相关管理部门审核人姓名: 上述管理部门的 dept.leader 的 admin_user.nickname
        setString(dataRow, 36, r.getRelatedManageDeptLeaderName(), plainDataStyle);
        // AL 单位审批人身份
        setString(dataRow, 37, r.getFinalApproveJobTitle(), plainDataStyle);
        // AM 单位审批人姓名
        setString(dataRow, 38, r.getFinalApproverName(), plainDataStyle);
        // AN 合同类型
        setString(dataRow, 39, r.getContractType(), plainDataStyle);
        // AO 其他合同类型
        setStringWithDefault(dataRow, 40, "", "",plainDataStyle);
        // AP 合同签署日期
        setString(dataRow, 41, formatDate(r.getContractSignDate()), plainDataStyle);
        // AQ 履约期限
        setString(dataRow, 42, r.getPerformanceDeadline(), plainDataStyle);
        // AR 履约开始日期
        setString(dataRow, 43, formatDate(r.getContractExecStartTime()), plainDataStyle);
        // AS 履约结束日期
        setString(dataRow, 44, formatDate(r.getContractExecEndTime()), plainDataStyle);
        // AT 甲方合同签署人是否是单位法定代表人
        setString(dataRow, 45, "", plainDataStyle);
        // AU 乙方合同签署人是否是单位法定代表人
        setString(dataRow, 46, r.getIsPartyBLegalRepresentativeText(), plainDataStyle);
        // AV 合同执行状态
        setString(dataRow, 47, "执行中", plainDataStyle);
        // AW 是否按照约定提交成果
        setString(dataRow, 48, "是", plainDataStyle);
        // AX 是否最终验收
        setString(dataRow, 49, "否", plainDataStyle);
        // AY 备注
        setString(dataRow, 50, "", plainDataStyle);
    }

    // ========= 单元格写入 + 样式继承 =========

    private static void setString(Row dataRow, int colIndex, String value, CellStyle plainDataStyle) {
        Cell cell = dataRow.createCell(colIndex);
        cell.setCellValue(value == null ? "" : value);
        cell.setCellStyle(plainDataStyle);
    }

    /**
     * 默认值 + DB 字段覆盖:
     * actualValue 非空时使用 actualValue;否则使用 defaultValue。
     * 用于"硬编码默认值的列",等业务方扩展 SummaryRow 字段后,只需传 actualValue,即可覆盖默认值。
     */
    private static void setStringWithDefault(Row dataRow, int colIndex,
                                             String actualValue, String defaultValue, CellStyle plainDataStyle) {
        String toWrite = (actualValue == null || actualValue.isEmpty()) ? defaultValue : actualValue;
        setString(dataRow, colIndex, toWrite, plainDataStyle);
    }

    private static void setNumber(Row dataRow, int colIndex, BigDecimal value, CellStyle plainDataStyle) {
        Cell cell = dataRow.createCell(colIndex);
        if (value != null) {
            cell.setCellValue(value.doubleValue());
        }
        cell.setCellStyle(plainDataStyle);
    }

    // ========= 响应输出 =========

    private static void writeResponse(Workbook wb, SummaryExportTypeEnum type, HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition",
                "attachment;filename=" + HttpUtils.encodeUtf8(type.getFileName()) + ";filename*=UTF-8''" + HttpUtils.encodeUtf8(type.getFileName()));
        wb.write(response.getOutputStream());
    }

    // ========= 数据转换 =========

/*    private static BigDecimal toYuan(BigDecimal wan) {
        if (wan == null) {
            return null;
        }
        return wan.multiply(BigDecimal.valueOf(10000)).setScale(2, RoundingMode.HALF_UP);
    }*/

    private static String formatDate(LocalDateTime dt) {
        if (dt == null) {
            return "";
        }
        return dt.format(DATE_FMT);
    }

    /** AC 列联动派生: AB(purchaseWay) 是否含"其他" */
    private static boolean containsOther(String purchaseWay) {
        return purchaseWay != null && purchaseWay.contains("其他");
    }

}
