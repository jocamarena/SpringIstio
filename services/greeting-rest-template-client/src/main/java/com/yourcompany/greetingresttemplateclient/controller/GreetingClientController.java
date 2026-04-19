package com.yourcompany.greetingresttemplateclient.controller;

import com.yourcompany.common.dto.GreetingResponse;
import com.yourcompany.greetingresttemplateclient.config.GreetingServiceProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/greetings")
public class GreetingClientController {
    private final RestTemplate restTemplate;
    private final String greetingBaseServiceUrl;
    private final String greetingsEndpoint;
    public GreetingClientController(RestTemplate restTemplate, GreetingServiceProperties greetingServiceProperties) {
        this.greetingBaseServiceUrl = greetingServiceProperties.getBaseUrl();
        this.greetingsEndpoint = greetingServiceProperties.getGreetingEndpoint();
        this.restTemplate = restTemplate;
    }
    @GetMapping
    public ResponseEntity<GreetingResponse> greeting() {
        URI uri = UriComponentsBuilder
                .fromUriString(greetingBaseServiceUrl)
                .path(greetingsEndpoint)
                .build().toUri();

        GreetingResponse greetingResponse =
                restTemplate.getForObject(uri, GreetingResponse.class);
        return ResponseEntity.ok(greetingResponse);
    }
}
