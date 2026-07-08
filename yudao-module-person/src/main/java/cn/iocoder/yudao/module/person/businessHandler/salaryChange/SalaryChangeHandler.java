package cn.iocoder.yudao.module.person.businessHandler.salaryChange;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.salaryChange.SalaryChangeService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class SalaryChangeHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private SalaryChangeService salaryChangeService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-ZGGZ";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        salaryChangeService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
