package cn.iocoder.yudao.module.person.businessHandler.approval;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.approval.ApprovalService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ApprovalHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ApprovalService approvalService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-PYPB";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        approvalService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
