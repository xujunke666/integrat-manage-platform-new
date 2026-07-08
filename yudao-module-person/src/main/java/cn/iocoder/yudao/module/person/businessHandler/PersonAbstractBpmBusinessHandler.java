package cn.iocoder.yudao.module.person.businessHandler;

import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class PersonAbstractBpmBusinessHandler implements PersonBpmBusinessHandler {

    @Override
    public void updateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason) {
        log.info("更新业务状态和表单数据：processInstanceId={}, status={}, handler={}",
                processInstanceId, status, getProcessDefinitionKey());
        doUpdateStatusAndFormData(status, formData, processInstanceId,reason);
    }

    protected abstract void doUpdateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason);
}
