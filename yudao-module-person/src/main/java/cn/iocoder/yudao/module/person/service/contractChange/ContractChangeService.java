package cn.iocoder.yudao.module.person.service.contractChange;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.ContractChangeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 劳动合同续订变更 Service 接口
 */
public interface ContractChangeService {

    /**
     * 创建劳动合同续订变更
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createContractChange(@Valid ContractChangeSaveReqVO createReqVO);

    /**
     * 更新劳动合同续订变更
     *
     * @param updateReqVO 更新信息
     */
    void updateContractChange(@Valid ContractChangeSaveReqVO updateReqVO);

    /**
     * 删除劳动合同续订变更
     *
     * @param id 编号
     */
    void deleteContractChange(Long id);

    /**
     * 批量删除劳动合同续订变更
     *
     * @param ids 编号
     */
    void deleteContractChangeListByIds(List<Long> ids);

    /**
     * 获得劳动合同续订变更
     *
     * @param id 编号
     * @return 劳动合同续订变更
     */
    ContractChangeRespVO getContractChange(Long id);

    /**
     * 获得劳动合同续订变更分页
     *
     * @param pageReqVO 分页查询
     * @return 劳动合同续订变更分页
     */
    PageResult<ContractChangeDO> getContractChangePage(ContractChangePageReqVO pageReqVO);

    /**
     * 更新状态和表单数据
     *
     * @param status            状态
     * @param formData          表单数据
     * @param processInstanceId 流程实例ID
     * @param reason
     */
    void updateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason);

    /**
     * 提交审批
     *
     * @param loginUser 登录用户
     * @param submitReqVO 提交信息
     * @return 流程实例ID
     */
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid ContractChangeSaveReqVO submitReqVO);

    CommonResult<?> findContractChangeList(ChangeSaveReqVO changeSaveReqVO);

    CommonResult<?> findApproveContractChangeList(ChangeSaveReqVO changeSaveReqVO);
}
