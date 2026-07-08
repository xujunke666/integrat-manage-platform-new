package cn.iocoder.yudao.module.contract.businessHandler.reviewSupervision;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewSupervision.ReviewSupervisionService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.JDPG;

@Component
public class ReviewSupervisionHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewSupervisionService reviewSupervisionService;

    @Override
    public String getProcessDefinitionKey() {
        return JDPG.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewSupervisionService.updateStatusAndFormData(status, processInstanceId);
    }
}