package cn.iocoder.yudao.module.contract.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;
import cn.iocoder.yudao.module.contract.dal.dataobject.summary.SummaryDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 合同模块的数据权限 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class ContractDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer ContractDataPermissionConfiguration() {
        return rule -> {
            // dept
            rule.addDeptColumn(ProjectPurchaseDO.class);
            rule.addDeptColumn(ReviewSignDO.class);
            rule.addDeptColumn(SummaryDO.class);

            // user
            rule.addUserColumn(ProjectPurchaseDO.class);
            rule.addUserColumn(ReviewSignDO.class);
            rule.addUserColumn(SummaryDO.class);
        };
    }

}
