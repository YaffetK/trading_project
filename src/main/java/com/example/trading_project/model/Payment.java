package com.example.trading_project.model;

public record Payment(

    String  orderId,
    Long userId,
    Long CourseId,
    Double amount,
    String currency

)
    {}
