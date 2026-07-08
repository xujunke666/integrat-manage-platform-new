package cn.iocoder.yudao.module.qualitysafety.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill.ProjectInformationFillDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile.ProjectMediaFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile.QualitySafetyFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.sealApplication.SealApplicationDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * QualitySafety 模块的数据权限 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class QualitySafetyDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer QualitySafetyDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
            rule.addDeptColumn(ProjectInformationFillDO.class);
            rule.addDeptColumn(ProjectMediaFileDO.class);
            rule.addDeptColumn(QualitySafetyFileDO.class);
            rule.addDeptColumn(SealApplicationDO.class);

            // user
            rule.addUserColumn(ProjectInformationFillDO.class);
            rule.addUserColumn(ProjectMediaFileDO.class);
            rule.addUserColumn(SealApplicationDO.class);
        };
    }

}
