package com.example.trading_project.controller;


import com.example.trading_project.dto.CreateUserRequest;
import com.example.trading_project.dto.UserResponse;
import com.example.trading_project.service.UserService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;


@RestController
@RequestMapping(path = "/user")
public class UserController {

    private final UserService userService;

   public UserController(UserService userService) {
       this.userService = userService;

    }
    @GetMapping("/me")
    public UserResponse getCurrentUser(Principal principal) {
        return userService.getCurrentUser(principal.getName());
    }

    @GetMapping("/get-users")
    public List<UserResponse> getAllUsers () {
        return userService.getAllUser();
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponse> createNewUser (@Valid @RequestBody CreateUserRequest createUserRequest) {

        UserResponse newUser = userService.createUser(createUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }


}
