package com.yourcompany.greetingfeignclient.controller;

import com.yourcompany.greetingfeignclient.service.FeignClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/greetings")
public class GreetingClientController {
    private final FeignClientService feignClientService;

    public GreetingClientController(FeignClientService feignClientService) {
        this.feignClientService = feignClientService;
    }

    @GetMapping
    public String getGreeting() {
        return feignClientService.getGreeting();
    }
}
