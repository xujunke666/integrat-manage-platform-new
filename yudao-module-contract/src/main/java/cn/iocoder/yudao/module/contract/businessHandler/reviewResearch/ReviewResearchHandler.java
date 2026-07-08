package cn.iocoder.yudao.module.contract.businessHandler.reviewResearch;

import cn.iocoder.yudao.module.contract.businessHandler.ContractAbstractBpmBusinessHandler;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.service.reviewResearch.ReviewResearchService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.contract.enums.ProjectNumPrefixConstants.KYXM;

@Component
public class ReviewResearchHandler extends ContractAbstractBpmBusinessHandler {

    @Resource
    @Lazy
    private ReviewResearchService reviewResearchService;

    @Override
    public String getProcessDefinitionKey() {
        return KYXM.getDesc();
    }

    @Override
    protected void doUpdateStatusAndFormData(String status, String processInstanceId) {
        reviewResearchService.updateStatusAndFormData(status, processInstanceId);
    }
}
