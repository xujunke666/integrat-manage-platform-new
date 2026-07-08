package cn.iocoder.yudao.module.person.service.salaryLevel;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelRespVO;
import cn.iocoder.yudao.module.person.controller.admin.salaryLevel.vo.SalaryLevelSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.SalaryLevelDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 新增人员工资定级 Service 接口
 */
public interface SalaryLevelService {

    /**
     * 创建新增人员工资定级
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSalaryLevel(@Valid SalaryLevelSaveReqVO createReqVO);

    /**
     * 更新新增人员工资定级
     *
     * @param updateReqVO 更新信息
     */
    void updateSalaryLevel(@Valid SalaryLevelSaveReqVO updateReqVO);

    /**
     * 删除新增人员工资定级
     *
     * @param id 编号
     */
    void deleteSalaryLevel(Long id);

    /**
     * 批量删除新增人员工资定级
     *
     * @param ids 编号
     */
    void deleteSalaryLevelListByIds(List<Long> ids);

    /**
     * 获得新增人员工资定级
     *
     * @param id                编号
     * @param processInstanceId
     * @return 新增人员工资定级
     */
    SalaryLevelRespVO getSalaryLevel(Long id, String processInstanceId);

    /**
     * 获得新增人员工资定级分页
     *
     * @param pageReqVO 分页查询
     * @return 新增人员工资定级分页
     */
    PageResult<SalaryLevelDO> getSalaryLevelPage(SalaryLevelPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid SalaryLevelSaveReqVO submitReqVO);

    CommonResult<SalaryLevelRespVO> findAllSalaryLevelList(LoginUser loginUser, SalaryLevelSaveReqVO createReqVO);

}
