package com.example.trading_project.model;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table (name = "trading_courses")
public class TradingCourse {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private BigDecimal price;

    @ManyToMany(mappedBy = "tradingCourses")
    private Set<User> users = new HashSet<>();

    @OneToMany(mappedBy = "tradingCourse")
    private Set<CourseLesson> courseLessons = new HashSet<>();

    private boolean published;


    public String getTitle() {
        return title;
    }

    public Long getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Set<User> getUsers() {
        return users;
    }

    public Set<CourseLesson> getCourseLessons() {
        return courseLessons;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public boolean isPublished() {
        return published;
    }
    public TradingCourse() {

    }

    public TradingCourse(String title, BigDecimal price) {
        this.title = title;
        this.price = price;
    }
}
