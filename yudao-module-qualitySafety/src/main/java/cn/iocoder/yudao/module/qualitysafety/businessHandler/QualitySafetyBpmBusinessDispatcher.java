package cn.iocoder.yudao.module.qualitysafety.businessHandler;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class QualitySafetyBpmBusinessDispatcher {

    private final Map<String, QualitySafetyBpmBusinessHandler> handlerMap = new HashMap<>();

    public QualitySafetyBpmBusinessDispatcher(List<QualitySafetyBpmBusinessHandler> handlers) {
        for (QualitySafetyBpmBusinessHandler handler : handlers) {
            handlerMap.put(handler.getProcessDefinitionKey(), handler);
        }
    }

    public QualitySafetyBpmBusinessHandler getHandler(String businessKey) {
        return handlerMap.get(businessKey);
    }
}
