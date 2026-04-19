package com.yourcompany.greetingfeignclient.service;

import com.yourcompany.greetingfeignclient.feign.GreetingServiceClient;
import org.springframework.stereotype.Service;

@Service
public class FeignClientService {
    private final GreetingServiceClient greetingServiceClient;

    public FeignClientService(GreetingServiceClient greetingServiceClient) {
        this.greetingServiceClient = greetingServiceClient;
    }

    public String getGreeting() {
        return greetingServiceClient.getGreeting();
    }
}
