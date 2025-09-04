package com.master.service.auth.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "security.oauth")
public class OAuthClientProperties {
    private String clientId;
    private String clientSecret;

}