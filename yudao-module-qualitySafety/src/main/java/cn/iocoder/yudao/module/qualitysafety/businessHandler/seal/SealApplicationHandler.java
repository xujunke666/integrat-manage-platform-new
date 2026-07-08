package cn.iocoder.yudao.module.qualitysafety.businessHandler.seal;

import cn.iocoder.yudao.module.qualitysafety.businessHandler.QualitySafetyAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.qualitysafety.service.sealApplication.SealApplicationService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class SealApplicationHandler extends QualitySafetyAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private SealApplicationService sealApplicationService;

    @Override
    public String getProcessDefinitionKey() {
        return "XMBGL-ZLAQGL-SQYY";
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId, String reason) {
        sealApplicationService.updateStatusAndFormData(status, processInstanceId);
    }
}
