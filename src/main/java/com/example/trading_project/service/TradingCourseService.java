package com.example.trading_project.service;


import com.example.trading_project.dto.CreateTradingCourseRequest;
import com.example.trading_project.dto.CourseLessonResponse;
import com.example.trading_project.dto.TradingCourseResponse;
import com.example.trading_project.model.CourseEvent;
import com.example.trading_project.model.CourseLesson;
import com.example.trading_project.model.TradingCourse;
import com.example.trading_project.repository.CourseEventRepository;
import com.example.trading_project.repository.TradingCourseRepository;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

@Service
public class TradingCourseService {

    private final TradingCourseRepository tradingCourseRepository;
    private final CourseEventRepository courseEventRepository;
    private final JsonMapper jsonMapper;

    public TradingCourseService(
            TradingCourseRepository tradingCourseRepository,
            CourseEventRepository courseEventRepository,
            JsonMapper jsonMapper) {
        this.tradingCourseRepository = tradingCourseRepository;
        this.courseEventRepository = courseEventRepository;
        this.jsonMapper = jsonMapper;
    }

    public void deleteCourse(Long id) {
        if (!tradingCourseRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Kursen finns inte: " + id);
        }

        tradingCourseRepository.deleteById(id);
    }



    @Transactional
    public TradingCourseResponse createTradingCourse(CreateTradingCourseRequest request) {
        if (request.title() == null || request.title().isBlank()) {
            throw new IllegalArgumentException("Course must have a title");
        }
        if (request.price() == null || request.price().signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        TradingCourse course = new TradingCourse(request.title(), request.price());
        TradingCourse savedCourse = tradingCourseRepository.save(course);
        TradingCourseResponse response = new TradingCourseResponse(
                savedCourse.getId(),
                savedCourse.getTitle(),
                savedCourse.getPrice(),
                savedCourse.isPublished()
        );

        try {
            String eventJson = jsonMapper.writeValueAsString(response);
            courseEventRepository.save(new CourseEvent(
                    "COURSE_CREATED",
                    savedCourse.getId(),
                    eventJson
            ));
        } catch (JacksonException exception) {
            throw new IllegalStateException("Could not serialize the course-created event", exception);
        }

        return response;
    }

    public List<TradingCourseResponse> getAllTradingCourseResponses () {
        return tradingCourseRepository.findAll().stream().map(tradingCourse -> new TradingCourseResponse(tradingCourse.getId(),tradingCourse.getTitle(),tradingCourse.getPrice(),tradingCourse.isPublished())).toList();
    }

    public List<TradingCourseResponse> getUserEnrolledCourses(String email) {
        return tradingCourseRepository.findByUsersEmail(email).stream()
                .map(course -> new TradingCourseResponse(course.getId(), course.getTitle(), course.getPrice(), course.isPublished()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CourseLessonResponse> getCourseLessons(Long courseId, String email) {
        TradingCourse course = tradingCourseRepository.findByIdAndUsersEmail(courseId, email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Du har inte tillgång till den här kursen"
                ));

        return course.getCourseLessons().stream()
                .sorted(Comparator.comparing(CourseLesson::getId))
                .map(lesson -> new CourseLessonResponse(
                        lesson.getId(), lesson.getTitle(), lesson.getVideoUrl(), lesson.getRating()))
                .toList();
    }

}
