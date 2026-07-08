package cn.iocoder.yudao.module.person.service.change;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeRespVO;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangeSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 人员增减 Service 接口
 */
public interface ChangeService {

    /**
     * 创建人员增减
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createChange(@Valid ChangeSaveReqVO createReqVO);

    /**
     * 更新人员增减
     *
     * @param updateReqVO 更新信息
     */
    void updateChange(@Valid ChangeSaveReqVO updateReqVO);

    /**
     * 删除人员增减
     *
     * @param id 编号
     */
    void deleteChange(Integer id);

    /**
     * 批量删除人员增减
     *
     * @param ids 编号
     */
    void deleteChangeListByIds(List<Integer> ids);

    /**
     * 获得人员增减
     *
     * @param id                编号
     * @param processInstanceId
     * @return 人员增减
     */
    ChangeRespVO getChange(Integer id, String processInstanceId);

    /**
     * 获得人员增减分页
     *
     * @param pageReqVO 分页查询
     * @return 人员增减分页
     */
    PageResult<ChangeDO> getChangePage(ChangePageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid ChangeSaveReqVO submitReqVO);

    CommonResult<?> findDeptChangeList(ChangeSaveReqVO changeSaveReqVO);
}
