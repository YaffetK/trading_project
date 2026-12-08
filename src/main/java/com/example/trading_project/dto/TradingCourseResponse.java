package com.example.trading_project.dto;

import java.math.BigDecimal;

public record TradingCourseResponse(
        Long id,
        String title,
        BigDecimal price,
        boolean published
) {}