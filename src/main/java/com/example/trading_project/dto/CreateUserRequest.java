package com.example.trading_project.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest (


        @NotBlank(message = "first name is required ")
     String firstName,
        @NotBlank(message = "Last name is required")
     String lastName,
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
     String email,
     @NotBlank(message = "Password is required")
      @Size(min = 10, message = "password is required at least 10 characters")
      @Pattern(
              regexp = ".*[!@#$%^&*()+-].*",
              message = "Password must contain at least one special character"
      )
      @Pattern(
              regexp = ".*[A-Z].*",
              message = "Password must contain at least one uppercase letter"
      )
     String password


    ){}
