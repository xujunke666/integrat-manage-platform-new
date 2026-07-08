package cn.iocoder.yudao.module.person.businessHandler;

import cn.iocoder.yudao.module.person.controller.admin.bpm.FormData;

public interface PersonBpmBusinessHandler {

    String getProcessDefinitionKey();

    void updateStatusAndFormData(String status, FormData formData, String processInstanceId, String reason);
}
