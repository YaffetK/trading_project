package com.example.trading_project.dto;

import jakarta.validation.constraints.NotNull;

public record PaymentRequest(
        @NotNull(message = "Kurs-ID måste anges")
        Long courseId,

        @NotNull(message = "Betalningsmetod måste anges")
        String paymentMethod
) {}
