package cn.iocoder.yudao.module.person.businessHandler.salaryLevel;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.salaryLevel.SalaryLevelService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class SalaryLevelHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private SalaryLevelService salaryLevelService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-RYGZ";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        salaryLevelService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
