package cn.iocoder.yudao.module.person.businessHandler.contractChange;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.contractChange.ContractChangeService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ContractChangeHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ContractChangeService contractChangeService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-LGHT";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        contractChangeService.updateStatusAndFormData(status, formData, processInstanceId,reason);
    }
}
