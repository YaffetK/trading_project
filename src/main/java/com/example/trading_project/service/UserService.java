package com.example.trading_project.service;

import com.example.trading_project.dto.CreateUserRequest;
import com.example.trading_project.dto.UserResponse;
import com.example.trading_project.model.Role;
import com.example.trading_project.model.User;
import com.example.trading_project.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
public class UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<UserResponse> getAllUser() {

        return userRepository.findAll()
                .stream().map(user -> (new UserResponse(user.getId(),user.getFirstName(),user.getLastName(),user.getEmail()))).toList();

    }

    public boolean isUserExisting (String email) {

       return userRepository.existsByEmail(email);

    }

    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Användaren hittades inte"
                ));

        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
    }



    public UserResponse createUser(CreateUserRequest user) {

        if (user.firstName() ==null || user.firstName().isBlank()){
            throw new IllegalArgumentException("First name is requiered");
        }
    if(user.lastName() == null || user.lastName().isBlank()){
                throw new IllegalArgumentException("Lastname is required");
            }

        String email = user.email().trim().toLowerCase(Locale.ROOT);

    if(isUserExisting(email)){
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,"Mejladressen används redan");

    }



    //Jag behöver hasha lösenordet

        String hashedPAssword = passwordEncoder.encode(user.password());



        User newUser = new User(user.firstName(), user.lastName(), email, hashedPAssword);
        newUser.setRole(Role.USER);

        System.out.println(newUser.getFirstName());

        User savedUser = userRepository.save(newUser);


        UserResponse UserResponse = new UserResponse(savedUser.getId(),savedUser.getFirstName(), savedUser.getLastName(), savedUser.getEmail());


        return UserResponse;
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Användaren hittades inte"
                ));
    }

    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Ingen inloggad användare"
            );
        }
        return authentication.getName();
    }







}
