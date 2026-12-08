package com.example.trading_project.repository;

import com.example.trading_project.model.CourseEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseEventRepository extends JpaRepository<CourseEvent, Long> {

    List<CourseEvent> findTop50ByPublishedAtIsNullOrderByCreatedAtAsc();
}
