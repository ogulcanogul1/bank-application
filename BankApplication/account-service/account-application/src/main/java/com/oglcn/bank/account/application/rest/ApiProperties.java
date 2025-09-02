package com.oglcn.bank.account.application.rest;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
@ConfigurationProperties(prefix = "api")
public class ApiProperties {
    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
