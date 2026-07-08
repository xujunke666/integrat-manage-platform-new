package cn.iocoder.yudao.module.contract.businessHandler.reviewSign;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewSign.ReviewSignService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.SIGN_PREFIX;

@Component
public class ReviewSignHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewSignService reviewSignService;

    @Override
    public String getProcessDefinitionKey() {
        return "HTGL-SQD";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewSignService.updateStatusAndFormData(status, processInstanceId);
    }
}