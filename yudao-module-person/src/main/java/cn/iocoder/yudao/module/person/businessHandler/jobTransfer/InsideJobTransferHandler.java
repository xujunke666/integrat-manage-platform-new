package cn.iocoder.yudao.module.person.businessHandler.jobTransfer;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.jobTransfer.JobTransferService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class InsideJobTransferHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private JobTransferService jobTransferService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-GWGL-ND";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        jobTransferService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
