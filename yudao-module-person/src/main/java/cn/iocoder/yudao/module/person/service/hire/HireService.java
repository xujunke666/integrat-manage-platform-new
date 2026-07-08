package cn.iocoder.yudao.module.person.service.hire;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HirePageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireRespVO;
import cn.iocoder.yudao.module.person.controller.admin.hire.vo.HireSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 招聘管理 Service 接口
 */
public interface HireService {

    /**
     * 创建招聘管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createHire(@Valid HireSaveReqVO createReqVO);

    /**
     * 更新招聘管理
     *
     * @param updateReqVO 更新信息
     */
    void updateHire(@Valid HireSaveReqVO updateReqVO);

    /**
     * 删除招聘管理
     *
     * @param id 编号
     */
    void deleteHire(Long id);

    /**
     * 批量删除招聘管理
     *
     * @param ids 编号
     */
    void deleteHireListByIds(List<Long> ids);

    /**
     * 获得招聘管理
     *
     * @param id 编号
     * @return 招聘管理
     */
    HireRespVO getHire(Long id,String processInstanceId,String taskId);

    /**
     * 获得招聘管理分页
     *
     * @param pageReqVO 分页查询
     * @return 招聘管理分页
     */
    PageResult<HireDO> getHirePage(HirePageReqVO pageReqVO);

    CommonResult<String> submitProjectForApproval(LoginUser loginUser, @Valid HireSaveReqVO submitReqVO);

    PageResult<HireDO> findPassHirePlanList(HirePageReqVO pageReqVO);

    /**
     * 更新状态和表单数据
     *
     * @param status 状态
     * @param formData 表单数据
     * @param processInstanceId 流程实例ID
     */
    void updateStatusAndFormData(String status, FormData formData, String processInstanceId);
}
