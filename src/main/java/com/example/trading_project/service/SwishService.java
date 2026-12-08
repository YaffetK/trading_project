package com.example.trading_project.service;

import com.example.trading_project.model.TradingCourse;
import com.example.trading_project.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SwishService implements PaymentService {

    @Override
    public String getPaymentMethodName() {
        return "swish";
    }

    @Override
    public boolean processPayment(User user, TradingCourse course, BigDecimal amount) {
        // Simulate Swish payment processing
        // In a real app, this would call the Swish API
        System.out.println("Processing Swish payment for user: " + user.getEmail() +
                ", course: " + course.getTitle() + ", amount: " + amount);
        return true;
    }
}
