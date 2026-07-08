package cn.iocoder.yudao.module.contract.businessHandler;

import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;

public interface ContractBpmBusinessHandler {

    String getProcessDefinitionKey();

    void updateStatusAndFormData(String status, String processInstanceId);
}