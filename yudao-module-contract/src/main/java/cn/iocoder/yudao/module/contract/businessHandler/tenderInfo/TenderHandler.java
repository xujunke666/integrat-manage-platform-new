package cn.iocoder.yudao.module.contract.businessHandler.tenderInfo;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.tenderInfo.TenderInfoService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.TBXM;

@Component
public class TenderHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private TenderInfoService vehicleTenderInfoService;

    @Override
    public String getProcessDefinitionKey() {
        return TBXM.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        vehicleTenderInfoService.updateStatusAndFormData(status, processInstanceId);
    }
}