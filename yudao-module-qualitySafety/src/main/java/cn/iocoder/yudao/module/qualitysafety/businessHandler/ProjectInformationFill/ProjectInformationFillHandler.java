package cn.iocoder.yudao.module.qualitysafety.businessHandler.ProjectInformationFill;

import cn.iocoder.yudao.module.qualitysafety.businessHandler.QualitySafetyAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.qualitysafety.service.projectInformationFill.ProjectInformationFillService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ProjectInformationFillHandler extends QualitySafetyAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ProjectInformationFillService projectInformationFillService;

    @Override
    public String getProcessDefinitionKey() {
        return "XMBGL-ZLAQGL-XMXXTB";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId, String reason) {
        projectInformationFillService.updateStatusAndFormData(status, processInstanceId);
    }
}
