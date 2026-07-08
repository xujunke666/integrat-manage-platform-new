package cn.iocoder.yudao.module.contract.businessHandler.reviewEngineeringSupervision;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewEngineeringSupervision.ReviewEngineeringSupervisionService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.GCJL;

@Component
public class ReviewEngineeringSupervisionHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewEngineeringSupervisionService reviewEngineeringSupervisionService;

    @Override
    public String getProcessDefinitionKey() {
        return GCJL.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewEngineeringSupervisionService.updateStatusAndFormData(status, processInstanceId);
    }
}