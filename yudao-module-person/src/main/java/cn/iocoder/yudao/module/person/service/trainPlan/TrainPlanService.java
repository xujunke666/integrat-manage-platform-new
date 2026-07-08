package cn.iocoder.yudao.module.person.service.trainPlan;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanRespVO;
import cn.iocoder.yudao.module.person.controller.admin.trainPlan.vo.TrainPlanSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.trainPlan.TrainPlanDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 人员培训计划审批 Service 接口
 */
public interface TrainPlanService {

    /**
     * 创建人员培训计划审批
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainPlan(@Valid TrainPlanSaveReqVO createReqVO);

    /**
     * 更新人员培训计划审批
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainPlan(@Valid TrainPlanSaveReqVO updateReqVO);

    /**
     * 删除人员培训计划审批
     *
     * @param id 编号
     */
    void deleteTrainPlan(Long id);

    /**
     * 批量删除人员培训计划审批
     *
     * @param ids 编号
     */
    void deleteTrainPlanListByIds(List<Long> ids);

    /**
     * 获得人员培训计划审批
     *
     * @param id                编号
     * @param processInstanceId
     * @return 人员培训计划审批
     */
    TrainPlanRespVO getTrainPlan(Long id, String processInstanceId);

    /**
     * 获得人员培训计划审批分页
     *
     * @param pageReqVO 分页查询
     * @return 人员培训计划审批分页
     */
    PageResult<TrainPlanDO> getTrainPlanPage(TrainPlanPageReqVO pageReqVO);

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
    CommonResult<String> submitForApproval(LoginUser loginUser, @Valid TrainPlanSaveReqVO submitReqVO);

}
