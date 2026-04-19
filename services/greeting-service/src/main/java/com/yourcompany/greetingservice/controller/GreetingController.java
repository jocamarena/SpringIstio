package com.yourcompany.greetingservice.controller;

import com.yourcompany.common.dto.GreetingResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/greetings")
public class GreetingController {
    @GetMapping
    public ResponseEntity<GreetingResponse> getGreeting() {
        return ResponseEntity.ok(
                new GreetingResponse("Hello, World!", java.time.LocalDateTime.now())
        );
    }
}
