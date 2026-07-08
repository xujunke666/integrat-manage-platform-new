package cn.iocoder.yudao.module.contract.businessHandler.reviewConsultation;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewconSultation.ReviewConsultationService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.ZXXM;

@Component
public class ReviewConsultationHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewConsultationService reviewConsultationService;

    @Override
    public String getProcessDefinitionKey() {
        return ZXXM.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewConsultationService.updateStatusAndFormData(status, processInstanceId);
    }
}
