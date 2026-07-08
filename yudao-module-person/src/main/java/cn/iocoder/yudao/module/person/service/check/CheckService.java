package cn.iocoder.yudao.module.person.service.check;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.check.vo.CheckSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.check.CheckDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 试用期考核 Service 接口
 */
public interface CheckService {

    /**
     * 创建试用期考核
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheck(@Valid CheckSaveReqVO createReqVO);

    /**
     * 更新试用期考核
     *
     * @param updateReqVO 更新信息
     */
    void updateCheck(@Valid CheckSaveReqVO updateReqVO);

    /**
     * 删除试用期考核
     *
     * @param id 编号
     */
    void deleteCheck(Long id);

    /**
     * 批量删除试用期考核
     *
     * @param ids 编号
     */
    void deleteCheckListByIds(List<Long> ids);

    /**
     * 获得试用期考核
     *
     * @param id                编号
     * @param processInstanceId
     * @return 试用期考核
     */
    CheckDO getCheck(Long id, String processInstanceId);

    /**
     * 获得试用期考核分页
     *
     * @param pageReqVO 分页查询
     * @return 试用期考核分页
     */
    PageResult<CheckDO> getCheckPage(CheckPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid CheckSaveReqVO submitReqVO);

}
