package com.example.trading_project.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


@Table(name = "users")
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (nullable = false)
    private String firstName;

    @Column (nullable = false)
    private String lastName;

    @Column(nullable = false,unique = true, name = "email_address")
    private String email;

    @Column (nullable = false)
    private String password;

    @Column (nullable = false)
    @Enumerated (EnumType.STRING)
    private Role role;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @ManyToMany
    @JoinTable(
            name = "user_trading_courses",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn (name = "trading_course_id")
    )
    private Set<TradingCourse> tradingCourses = new HashSet<>();



    // bygger en konstructor
    public User (String firstName, String lastName,String email, String password){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public User() {

    }


    public String getFirstName() {
        return firstName;
    }

    public void setName(String name) {
        this.firstName = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getId(){
        return id;
    }

    public Set<TradingCourse> getTradingCourses() {
        return tradingCourses;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void addTradingCourse(TradingCourse tradingCourse) {
        this.tradingCourses.add(tradingCourse);
    }

    public void removeTradingCourse(TradingCourse tradingCourse) {
        this.tradingCourses.remove(tradingCourse);
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}


