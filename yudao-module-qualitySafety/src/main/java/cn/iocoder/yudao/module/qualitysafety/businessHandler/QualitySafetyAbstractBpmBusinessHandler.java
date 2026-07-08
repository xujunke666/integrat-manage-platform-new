package cn.iocoder.yudao.module.qualitysafety.businessHandler;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class QualitySafetyAbstractBpmBusinessHandler implements QualitySafetyBpmBusinessHandler {

    @Override
    public void updateStatusAndFormData(String status, String processInstanceId, String reason) {
        log.info("更新业务状态和表单数据：processInstanceId={}, status={}, handler={}",
                processInstanceId, status, getProcessDefinitionKey());
        doUpdateStatusAndFormData(status, processInstanceId, reason);
    }

    protected abstract void doUpdateStatusAndFormData(String status, String processInstanceId, String reason);
}
