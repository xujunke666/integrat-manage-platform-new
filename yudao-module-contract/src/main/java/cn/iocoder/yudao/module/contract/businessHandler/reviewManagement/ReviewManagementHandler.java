package cn.iocoder.yudao.module.contract.businessHandler.reviewManagement;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewManagement.ReviewManagementService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.XMGL;

@Component
public class ReviewManagementHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewManagementService reviewManagementService;

    @Override
    public String getProcessDefinitionKey() {
        return XMGL.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewManagementService.updateStatusAndFormData(status, processInstanceId);
    }
}
