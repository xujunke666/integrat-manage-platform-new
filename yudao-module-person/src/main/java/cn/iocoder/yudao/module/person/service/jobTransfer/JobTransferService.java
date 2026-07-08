package cn.iocoder.yudao.module.person.service.jobTransfer;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 调岗管理 Service 接口
 */
public interface JobTransferService {

    /**
     * 创建调岗管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createJobTransfer(@Valid JobTransferSaveReqVO createReqVO);

    /**
     * 更新调岗管理
     *
     * @param updateReqVO 更新信息
     */
    void updateJobTransfer(@Valid JobTransferSaveReqVO updateReqVO);

    /**
     * 删除调岗管理
     *
     * @param id 编号
     */
    void deleteJobTransfer(Long id);

    /**
     * 批量删除调岗管理
     *
     * @param ids 编号
     */
    void deleteJobTransferListByIds(List<Long> ids);

    /**
     * 获得调岗管理
     *
     * @param id                编号
     * @param processInstanceId
     * @return 调岗管理
     */
    JobTransferDO getJobTransfer(Long id, String processInstanceId);

    /**
     * 获得调岗管理分页
     *
     * @param pageReqVO 分页查询
     * @return 调岗管理分页
     */
    PageResult<JobTransferDO> getJobTransferPage(JobTransferPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid JobTransferSaveReqVO submitReqVO);

}
