package com.example.trading_project.service;

import com.example.trading_project.model.User;
import com.example.trading_project.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email){

        String checkedEmail = email.trim().toLowerCase(Locale.ROOT);

        //Eftersom findByEmail kan returnera null måste vi checka fel hanteringen
        User user = userRepository.findByEmail(checkedEmail).orElseThrow(()-> new UsernameNotFoundException("User with email:" + checkedEmail + " not found"));



         return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }
}
