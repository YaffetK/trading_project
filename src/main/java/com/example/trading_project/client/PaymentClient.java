package com.example.trading_project.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.example.trading_project.dto.PaymentRequest;
import com.example.trading_project.dto.PaymentResponse;

import org.springframework.beans.factory.annotation.Value;

@Component
public class PaymentClient {

  private final RestClient restClient;

 public PaymentClient(  RestClient.Builder builder,
     @Value("${payment.api.base-url}") String baseUrl) {
   this.restClient = builder.baseUrl(baseUrl).build();

 }

 public PaymentResponse createPayment(PaymentRequest paymentRequest) {
   try {
     return restClient.post()
         .uri("/payments")
         .body(paymentRequest)
         .retrieve()
         .body(PaymentResponse.class);

   } catch (RestClientException exception) {
     throw new RuntimeException("Failed to create payment", exception);
   }
 }
}
