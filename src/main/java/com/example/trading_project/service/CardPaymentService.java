package com.example.trading_project.service;

import com.example.trading_project.model.TradingCourse;
import com.example.trading_project.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CardPaymentService implements PaymentService {

    @Override
    public String getPaymentMethodName() {
        return "card";
    }

    @Override
    public boolean processPayment(User user, TradingCourse course, BigDecimal amount) {
        // Simulate card payment processing
        // In a real app, this would call a payment gateway API (Stripe, Klarna, etc.)
        System.out.println("Processing card payment for user: " + user.getEmail() +
                ", course: " + course.getTitle() + ", amount: " + amount);
        return true;
    }
}
