package cn.iocoder.yudao.module.person.service.retirement;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementRespVO;
import cn.iocoder.yudao.module.person.controller.admin.retirement.vo.RetirementSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 退休员工审核 Service 接口
 *
 * @author 超级管理员
 */
public interface RetirementService {

    /**
     * 创建退休员工审核
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRetirement(@Valid RetirementSaveReqVO createReqVO);

    /**
     * 更新退休员工审核
     *
     * @param updateReqVO 更新信息
     */
    void updateRetirement(@Valid RetirementSaveReqVO updateReqVO);

    /**
     * 删除退休员工审核
     *
     * @param id 编号
     */
    void deleteRetirement(Long id);

    /**
    * 批量删除退休员工审核
    *
    * @param ids 编号
    */
    void deleteRetirementListByIds(List<Long> ids);

    /**
     * 获得退休员工审核
     *
     * @param id                编号
     * @param processInstanceId
     * @return 退休员工审核
     */
    RetirementRespVO getRetirement(Long id, String processInstanceId);

    /**
     * 获得退休员工审核分页
     *
     * @param pageReqVO 分页查询
     * @return 退休员工审核分页
     */
    PageResult<RetirementDO> getRetirementPage(RetirementPageReqVO pageReqVO);

    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid RetirementSaveReqVO submitReqVO);

    void updateStatusAndFormData(String status, FormData formData, String processInstanceId);
}
