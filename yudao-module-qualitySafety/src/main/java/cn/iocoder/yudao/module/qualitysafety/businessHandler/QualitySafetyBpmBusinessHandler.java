package cn.iocoder.yudao.module.qualitysafety.businessHandler;


public interface QualitySafetyBpmBusinessHandler {

    String getProcessDefinitionKey();

    void updateStatusAndFormData(String status, String processInstanceId, String reason);
}
