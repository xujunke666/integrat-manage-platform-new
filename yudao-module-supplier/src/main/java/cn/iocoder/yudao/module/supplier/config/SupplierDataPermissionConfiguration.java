package cn.iocoder.yudao.module.supplier.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.supplier.dal.dataobject.supplier.SupplierBasicInfoDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 供应商模块的数据权限 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class SupplierDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer SupplierDataPermissionConfiguration() {
        return rule -> {
            // dept
            rule.addDeptColumn(SupplierBasicInfoDO.class);

            // user
            rule.addUserColumn(SupplierBasicInfoDO.class);
        };
    }

}