package cn.iocoder.yudao.module.person.businessHandler.resign;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.resign.ResignService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ResignHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ResignService resignService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-LZGL";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        resignService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
