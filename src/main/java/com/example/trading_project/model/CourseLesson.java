package com.example.trading_project.model;


import jakarta.persistence.*;

@Entity
@Table
public class CourseLesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String videoUrl;

    private double rating;

    @ManyToOne
    @JoinColumn(name = "trading_course_id",nullable = false)
    private TradingCourse tradingCourse;

    public Long getId() {
        return id;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public TradingCourse getTradingCourse() {
        return tradingCourse;
    }

    public void setTradingCourse(TradingCourse tradingCourse) {
        this.tradingCourse = tradingCourse;
    }
}
