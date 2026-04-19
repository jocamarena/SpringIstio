package com.yourcompany.common.dto;

import java.time.LocalDateTime;

public record GreetingResponse(String message, LocalDateTime timestamp) {
}
