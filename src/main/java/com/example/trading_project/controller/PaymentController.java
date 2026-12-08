package com.example.trading_project.controller;

import com.example.trading_project.dto.PaymentRequest;
import com.example.trading_project.dto.PaymentResponse;
import com.example.trading_project.service.EnrollmentService;
import com.example.trading_project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/payments")
public class PaymentController {

    private final EnrollmentService enrollmentService;
    private final UserService userService;

    public PaymentController(EnrollmentService enrollmentService, UserService userService) {
        this.enrollmentService = enrollmentService;
        this.userService = userService;
    }

    @PostMapping("/enroll")
    public ResponseEntity<PaymentResponse> enrollInCourse(@Valid @RequestBody PaymentRequest request) {
        // Get current user from auth
        String currentEmail = userService.getCurrentUsername();
        Long userId = userService.findUserByEmail(currentEmail).getId();

        PaymentResponse response = enrollmentService.enrollUser(userId, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
