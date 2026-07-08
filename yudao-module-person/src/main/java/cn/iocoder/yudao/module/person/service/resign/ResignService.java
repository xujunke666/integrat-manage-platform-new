package cn.iocoder.yudao.module.person.service.resign;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignRespVO;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 离职审批 Service 接口
 */
public interface ResignService {

    /**
     * 创建离职审批
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createResign(@Valid ResignSaveReqVO createReqVO);

    /**
     * 更新离职审批
     *
     * @param updateReqVO 更新信息
     */
    void updateResign(@Valid ResignSaveReqVO updateReqVO);

    /**
     * 删除离职审批
     *
     * @param id 编号
     */
    void deleteResign(Long id);

    /**
     * 批量删除离职审批
     *
     * @param ids 编号
     */
    void deleteResignListByIds(List<Long> ids);

    /**
     * 获得离职审批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 离职审批
     */
    ResignRespVO getResign(Long id, String processInstanceId);

    /**
     * 获得离职审批分页
     *
     * @param pageReqVO 分页查询
     * @return 离职审批分页
     */
    PageResult<ResignDO> getResignPage(ResignPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid ResignSaveReqVO submitReqVO);

}
