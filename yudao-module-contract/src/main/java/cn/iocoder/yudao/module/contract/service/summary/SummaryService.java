package cn.iocoder.yudao.module.contract.service.summary;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryExportReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummaryPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.summary.vo.SummarySaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

/**
 * 合同汇总 Service 接口
 *
 * @author xu
 */
public interface SummaryService {

    /**
     * 创建合同汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSummary(@Valid SummarySaveReqVO createReqVO);

    /**
     * 更新合同汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateSummary(@Valid SummarySaveReqVO updateReqVO);

    /**
     * 删除合同汇总
     *
     * @param id 编号
     */
    void deleteSummary(Long id);

    /**
     * 批量删除合同汇总
     *
     * @param ids 编号
     */
    void deleteSummaryListByIds(List<Long> ids);

    /**
     * 获得合同汇总
     *
     * @param id 编号
     * @return 合同汇总
     */
    CommonResult<?> getSummary(Long id);

    /**
     * 获得合同汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 合同汇总分页
     */
    PageResult<SummaryDO> getSummaryPage(SummaryPageReqVO pageReqVO);

    /**
     * 按模板导出合同汇总 Excel
     *
     * @param reqVO    导出参数(模板类型 + 可选 ids/筛选条件)
     * @param response HTTP 响应,直接写 xlsx 二进制流
     */
    void exportSummaryByTemplate(SummaryExportReqVO reqVO, HttpServletResponse response) throws IOException;

}
