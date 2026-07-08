package cn.iocoder.yudao.module.person.businessHandler.change;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.change.ChangeService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ChangeHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ChangeService changeService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-RYZJ";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        changeService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
