package cn.iocoder.yudao.module.person.service.approval;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalRespVO;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalSaveReqVO;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 聘用报批 Service 接口
 */
public interface ApprovalService {

    /**
     * 创建聘用报批
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createApproval(@Valid ApprovalSaveReqVO createReqVO);

    /**
     * 更新聘用报批
     *
     * @param updateReqVO 更新信息
     */
    void updateApproval(@Valid ApprovalSaveReqVO updateReqVO);

    /**
     * 删除聘用报批
     *
     * @param id 编号
     */
    void deleteApproval(Long id);

    /**
     * 批量删除聘用报批
     *
     * @param ids 编号
     */
    void deleteApprovalListByIds(List<Long> ids);

    /**
     * 获得聘用报批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 聘用报批
     */
    ApprovalRespVO getApproval(Long id, String processInstanceId);

    /**
     * 获得聘用报批分页
     *
     * @param pageReqVO 分页查询
     * @return 聘用报批分页
     */
    PageResult<ApprovalDO> getApprovalPage(ApprovalPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid ApprovalSaveReqVO submitReqVO);

}
