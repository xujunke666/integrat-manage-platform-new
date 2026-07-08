package cn.iocoder.yudao.module.person.businessHandler.trainPlan;

import cn.iocoder.yudao.module.person.businessHandler.PersonAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.person.service.trainPlan.TrainPlanService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class TrainPlanHandler extends PersonAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private TrainPlanService trainPlanService;

    @Override
    public String getProcessDefinitionKey() {
        return "RYGL-RYPX";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        trainPlanService.updateStatusAndFormData(status, formData, processInstanceId);
    }
}
