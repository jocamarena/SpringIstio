package com.yourcompany.greetingresttemplateclient.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "greeting.service")
public class GreetingServiceProperties {
    private String baseUrl;
    private String greetingEndpoint;

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getGreetingEndpoint() {
        return greetingEndpoint;
    }

    public void setGreetingEndpoint(String greetingEndpoint) {
        this.greetingEndpoint = greetingEndpoint;
    }
}
