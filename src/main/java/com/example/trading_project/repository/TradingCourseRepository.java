package com.example.trading_project.repository;

import com.example.trading_project.model.TradingCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TradingCourseRepository extends JpaRepository<TradingCourse,Long> {

    @Query("SELECT tc FROM TradingCourse tc JOIN tc.users u WHERE u.email = :email")
    List<TradingCourse> findByUsersEmail(String email);

    Optional<TradingCourse> findByIdAndUsersEmail(Long id, String email);

}
