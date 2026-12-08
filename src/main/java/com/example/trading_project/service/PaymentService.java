package com.example.trading_project.service;

import com.example.trading_project.model.User;
import com.example.trading_project.model.TradingCourse;

import java.math.BigDecimal;

public interface PaymentService {

    String getPaymentMethodName();

    boolean processPayment(User user, TradingCourse course, BigDecimal amount);
}
