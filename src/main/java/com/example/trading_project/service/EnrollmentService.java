package com.example.trading_project.service;

import com.example.trading_project.dto.PaymentRequest;
import com.example.trading_project.dto.PaymentResponse;
import com.example.trading_project.model.TradingCourse;
import com.example.trading_project.model.User;
import com.example.trading_project.repository.TradingCourseRepository;
import com.example.trading_project.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class EnrollmentService {

    private final UserRepository userRepository;
    private final TradingCourseRepository tradingCourseRepository;
    private final Map<String, PaymentService> paymentServiceMap;

    public EnrollmentService(UserRepository userRepository,
                             TradingCourseRepository tradingCourseRepository,
                             List<PaymentService> paymentServices) {
        this.userRepository = userRepository;
        this.tradingCourseRepository = tradingCourseRepository;
        this.paymentServiceMap = new ConcurrentHashMap<>();
        for (PaymentService service : paymentServices) {
            paymentServiceMap.put(service.getPaymentMethodName().toLowerCase(), service);
        }
    }

    @Transactional
    public PaymentResponse enrollUser(Long userId, PaymentRequest request) {
        // Find the user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "User not found!"
                ));

        // Find the course
        TradingCourse course = tradingCourseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Course not found!: " + request.courseId()
                ));

        // Check if user is already enrolled
        if (user.getTradingCourses().stream()
                .anyMatch(c -> c.getId().equals(course.getId()))) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.CONFLICT,
                    "Du är redan registrerad på denna kurs"
            );
        }

        // Find the payment service
        String method = request.paymentMethod().toLowerCase();
        PaymentService paymentService = paymentServiceMap.get(method);
        if (paymentService == null) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Ogiltig betalningsmetod: " + request.paymentMethod()
            );
        }

        // Process the payment
        boolean paymentSuccess = paymentService.processPayment(user, course, course.getPrice());

        if (!paymentSuccess) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR,
                    "Betalningen misslyckades"
            );
        }

        // Enroll the user in the course
        user.addTradingCourse(course);
        userRepository.save(user);

        return new PaymentResponse(
                System.currentTimeMillis(), // Simple payment ID for now
                course.getId(),
                course.getPrice(),
                "SEK",
                "SUCCESS",
                "Betalning lyckades och du är nu registrerad på kursen"
        );
    }
}
