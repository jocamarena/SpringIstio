package com.yourcompany.greetingfeignclient.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "greeting-service", url = "${greeting-service.url:http://localhost:8080}")
public interface GreetingServiceClient {
    @GetMapping("/api/v1/greetings")
    String getGreeting();
}
