package com.example.trading_project.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateTradingCourseRequest (

    @NotBlank(message = "Kursen måste ha en titel")
    String title,

    @NotNull(message = "Priset måste anges")
    @DecimalMin(value = "0.0", message = "Priset måste överstiga 0kr")
    BigDecimal price
)
{}
