package cn.iocoder.yudao.module.achievement.framework.datapermission.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementReviewDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * project 模块的数据权限 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class AchievementDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer achievementDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
            // rule.addDeptColumn(SupplierBasicInfoDo.class, "dept_id");
            rule.addDeptColumn(AchievementReviewDO.class, "project_dept_id");

            // user
            // rule.addUserColumn(SupplierBasicInfoDo.class, "user_id");
            rule.addUserColumn(AchievementReviewDO.class, "user_id");
        };
    }

}
