package cn.iocoder.yudao.module.person.businessHandler.check;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.check.CheckService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class CheckHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private CheckService checkService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-SYQKH";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        checkService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
