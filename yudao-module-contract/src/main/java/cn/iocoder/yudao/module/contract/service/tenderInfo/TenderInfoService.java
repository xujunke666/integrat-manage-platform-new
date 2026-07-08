package cn.iocoder.yudao.module.contract.service.tenderInfo;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.tenderInfo.vo.TenderInfoSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.tenderInfo.TenderInfoDO;

import javax.validation.Valid;
import java.util.List;

public interface TenderInfoService {

    Long createVehicleTenderInfo(@Valid TenderInfoSaveReqVO createReqVO);

    void updateVehicleTenderInfo(@Valid TenderInfoSaveReqVO updateReqVO);

    void deleteVehicleTenderInfo(Long id);

    void deleteVehicleTenderInfoListByIds(List<Long> ids);

    TenderInfoDO getVehicleTenderInfo(Long id);

    PageResult<TenderInfoDO> getVehicleTenderInfoPage(TenderInfoPageReqVO pageReqVO);

    CommonResult<String> submitVehicleTenderInfoForApproval(LoginUser loginUser, @Valid TenderInfoSaveReqVO vehicleTenderInfoVo);

    /**
     * 统一的状态和表单数据更新方法
     * 
     * @param status 审批状态（审批中、审批通过、审批不通过、已取消等）
     * @param processInstanceId 流程实例ID
     */
    void updateStatusAndFormData(String status, String processInstanceId);

}