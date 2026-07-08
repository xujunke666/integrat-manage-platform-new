package cn.iocoder.yudao.module.person.businessHandler.retirement;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.retirement.RetirementService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class RetirementHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private RetirementService retirementService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-TXGL";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        retirementService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
