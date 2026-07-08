package cn.iocoder.yudao.module.person.businessHandler.leaveReport;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.leaveReport.LeaveReportService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class LeaveReportHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private LeaveReportService leaveReportService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-QJGL";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        leaveReportService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
