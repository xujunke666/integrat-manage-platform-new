package cn.iocoder.yudao.module.contract.businessHandler;

import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class ContractAbstractBpmBusinessHandler implements ContractBpmBusinessHandler {

    @Override
    public void updateStatusAndFormData(String status, String processInstanceId) {
        log.info("更新业务状态和表单数据：processInstanceId={}, status={}, handler={}",
                processInstanceId, status, getProcessDefinitionKey());
        doUpdateStatusAndFormData(status, processInstanceId);
    }

    protected abstract void doUpdateStatusAndFormData(String status, String processInstanceId);
}