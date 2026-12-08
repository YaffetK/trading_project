package com.example.trading_project.dto;

import java.math.BigDecimal;

public record PaymentResponse(
        Long paymentId,
        Long courseId,
        BigDecimal amount,
        String currency,
        String status,
        String message
) {}
