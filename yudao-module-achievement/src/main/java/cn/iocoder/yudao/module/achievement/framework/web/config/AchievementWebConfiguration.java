package cn.iocoder.yudao.module.achievement.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * system 模块的 web 组件的 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class AchievementWebConfiguration {

    /**
     * 技术成果 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi achievementGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("achievement");
    }

}
