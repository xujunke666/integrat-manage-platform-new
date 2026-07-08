package cn.iocoder.yudao.module.person.businessHandler;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PersonBpmBusinessDispatcher {

    private final Map<String, PersonBpmBusinessHandler> handlerMap = new HashMap<>();

    public PersonBpmBusinessDispatcher(List<PersonBpmBusinessHandler> handlers) {
        for (PersonBpmBusinessHandler handler : handlers) {
            handlerMap.put(handler.getProcessDefinitionKey(), handler);
        }
    }

    public PersonBpmBusinessHandler getHandler(String businessKey) {
        return handlerMap.get(businessKey);
    }
}
