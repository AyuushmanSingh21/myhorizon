package com.master.service.auth.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "token.jwt")
public class JwtTokenProperties {
    private String secret;
    private long accessSeconds;
    private long refreshSeconds;

}