package cn.iocoder.yudao.module.person.service.leaveReport;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportRespVO;
import cn.iocoder.yudao.module.person.controller.admin.leaveReport.vo.LeaveReportSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 请假报告 Service 接口
 *
 * @author 超级管理员
 */
public interface LeaveReportService {

    /**
     * 创建请假报告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLeaveReport(@Valid LeaveReportSaveReqVO createReqVO);

    /**
     * 更新请假报告
     *
     * @param updateReqVO 更新信息
     */
    void updateLeaveReport(@Valid LeaveReportSaveReqVO updateReqVO);

    /**
     * 删除请假报告
     *
     * @param id 编号
     */
    void deleteLeaveReport(Integer id);

    /**
    * 批量删除请假报告
    *
    * @param ids 编号
    */
    void deleteLeaveReportListByIds(List<Integer> ids);

    /**
     * 获得请假报告
     *
     * @param id                编号
     * @param processInstanceId
     * @return 请假报告
     */
    LeaveReportRespVO getLeaveReport(Integer id, String processInstanceId);

    /**
     * 获得请假报告分页
     *
     * @param pageReqVO 分页查询
     * @return 请假报告分页
     */
    PageResult<LeaveReportDO> getLeaveReportPage(LeaveReportPageReqVO pageReqVO);

    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid LeaveReportSaveReqVO submitReqVO);

    void updateStatusAndFormData(String status, FormData formData, String processInstanceId);
}
