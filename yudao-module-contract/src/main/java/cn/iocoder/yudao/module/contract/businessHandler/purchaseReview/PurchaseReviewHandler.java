package cn.iocoder.yudao.module.contract.businessHandler.purchaseReview;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.purchaseReview.PurchaseReviewService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.CGXM;

@Component
public class PurchaseReviewHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private PurchaseReviewService vehiclePurchaseReviewService;

    @Override
    public String getProcessDefinitionKey() {
        return CGXM.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        vehiclePurchaseReviewService.updateStatusAndFormData(status, processInstanceId);
    }
}