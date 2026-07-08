package cn.iocoder.yudao.module.contract.businessHandler;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ContractBpmBusinessDispatcher {

    private final Map<String, ContractBpmBusinessHandler> handlerMap = new HashMap<>();

    //项目启动，spring自动会收集BpmBusinessHandler bean
    public ContractBpmBusinessDispatcher(List<ContractBpmBusinessHandler> handlers) {
        for (ContractBpmBusinessHandler handler : handlers) {
            handlerMap.put(handler.getProcessDefinitionKey(), handler);
        }
    }

    public ContractBpmBusinessHandler getHandler(String businessKey) {
        return handlerMap.get(businessKey);
    }
}