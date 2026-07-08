package cn.iocoder.yudao.module.person.service.salaryChange;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryChange.vo.SalaryChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 在职职工工资变更 Service 接口
 */
public interface SalaryChangeService {

    /**
     * 创建在职职工工资变更
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSalaryChange(@Valid SalaryChangeSaveReqVO createReqVO);

    /**
     * 更新在职职工工资变更
     *
     * @param updateReqVO 更新信息
     */
    void updateSalaryChange(@Valid SalaryChangeSaveReqVO updateReqVO);

    /**
     * 删除在职职工工资变更
     *
     * @param id 编号
     */
    void deleteSalaryChange(Long id);

    /**
     * 批量删除在职职工工资变更
     *
     * @param ids 编号
     */
    void deleteSalaryChangeListByIds(List<Long> ids);

    /**
     * 获得在职职工工资变更
     *
     * @param id                编号
     * @param processInstanceId
     * @return 在职职工工资变更
     */
    SalaryChangeRespVO getSalaryChange(Long id, String processInstanceId);

    /**
     * 获得在职职工工资变更分页
     *
     * @param pageReqVO 分页查询
     * @return 在职职工工资变更分页
     */
    PageResult<SalaryChangeDO> getSalaryChangePage(SalaryChangePageReqVO pageReqVO);

    /**
     * 更新状态和表单数据
     *
     * @param status 状态
     * @param formData 表单数据
     * @param processInstanceId 流程实例ID
     */
    void updateStatusAndFormData(String status, FormData formData, String processInstanceId);

    /**
     * 提交审批
     *
     * @param loginUser 登录用户
     * @param submitReqVO 提交信息
     * @return 流程实例ID
     */
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid SalaryChangeSaveReqVO submitReqVO);

}
