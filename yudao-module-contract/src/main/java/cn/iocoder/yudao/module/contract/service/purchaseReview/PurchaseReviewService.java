package cn.iocoder.yudao.module.contract.service.purchaseReview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.purchaseReview.vo.PurchaseReviewSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.purchaseReview.PurchaseReviewDO;

import javax.validation.Valid;
import java.util.List;

public interface PurchaseReviewService {

    Long createVehiclePurchaseReview(@Valid PurchaseReviewSaveReqVO createReqVO);

    void updateVehiclePurchaseReview(@Valid PurchaseReviewSaveReqVO updateReqVO);

    void deleteVehiclePurchaseReview(Long id);

    void deleteVehiclePurchaseReviewListByIds(List<Long> ids);

    PurchaseReviewDO getVehiclePurchaseReview(Long id);

    PageResult<PurchaseReviewDO> getVehiclePurchaseReviewPage(PurchaseReviewPageReqVO pageReqVO);

    CommonResult<String> submitVehiclePurchaseReviewForApproval(LoginUser loginUser, @Valid PurchaseReviewSaveReqVO vehiclePurchaseReviewVo);

    void updateStatusAndFormData(String status, String processInstanceId);

}
