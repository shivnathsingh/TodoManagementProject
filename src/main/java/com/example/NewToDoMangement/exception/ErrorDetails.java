package com.example.NewToDoMangement.exception;

import java.time.LocalDateTime;

public record ErrorDetails(String errorMessage,
                           String errorCode,
                           String path,
                           String correlationId,
                           LocalDateTime time) {
}
