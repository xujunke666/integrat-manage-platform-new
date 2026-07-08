package cn.iocoder.yudao.module.person.businessHandler.hire;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.hire.HireService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class HireHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private HireService hireService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-RYZP";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        hireService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
