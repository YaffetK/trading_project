package com.example.trading_project.controller;

import com.example.trading_project.dto.CreateTradingCourseRequest;
import com.example.trading_project.dto.CourseLessonResponse;
import com.example.trading_project.dto.TradingCourseResponse;
import com.example.trading_project.service.TradingCourseService;
import com.example.trading_project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/courses")
public class TradingCourseController {

private final TradingCourseService tradingCourseService;
    private final UserService userService;

    public TradingCourseController(TradingCourseService tradingCourseService, UserService userService) {
        this.tradingCourseService = tradingCourseService;
        this.userService = userService;
    }

    @GetMapping(path = "/get-courses")
    public List<TradingCourseResponse> getAllCourses () {
        return tradingCourseService.getAllTradingCourseResponses();
    }



    @DeleteMapping(path = ("/delete/{id}"))
    public ResponseEntity<Void> deleteCourse (@PathVariable Long id){
        tradingCourseService.deleteCourse(id);

        return ResponseEntity.noContent().build();

    }

    @PostMapping(path = "/create")
    public ResponseEntity<TradingCourseResponse> createTradingCourse(@Valid @RequestBody CreateTradingCourseRequest courseRequest){

      TradingCourseResponse tradingCourseResponse = tradingCourseService.createTradingCourse(courseRequest);


        return new ResponseEntity<>(tradingCourseResponse,HttpStatus.CREATED);

    }

    @GetMapping(path = "/my-courses")
    public List<TradingCourseResponse> getMyCourses() {
        String currentEmail = userService.getCurrentUsername();
        return tradingCourseService.getUserEnrolledCourses(currentEmail);
    }

    @GetMapping("/{courseId}/lessons")
    public List<CourseLessonResponse> getCourseLessons(@PathVariable Long courseId) {
        return tradingCourseService.getCourseLessons(courseId, userService.getCurrentUsername());
    }




}
