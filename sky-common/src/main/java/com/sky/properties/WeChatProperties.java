package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 微信小程序配置项（对应配置文件中 sky.wechat）
 */
@Component
@ConfigurationProperties(prefix = "sky.wechat")
@Data
public class WeChatProperties {

    private String appid; //小程序appid
    private String secret; //小程序密钥
    private String jscode2sessionUrl; //登录凭证校验的url
}
