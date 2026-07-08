package cn.iocoder.yudao.module.contract.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author shiyi
 * 从配置文件中注入，需要的时候可以通过@Resource注入使用
 */
@Component
@ConfigurationProperties(prefix = "yonyou.client")
@Data
public class YonYouClientProperties {


    private String appKey;

    private String appSecret;

    private String tenantId;

}
