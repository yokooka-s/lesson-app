package com.example.lesson.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.lesson;

public interface lessonRepository extends JpaRepository<lesson, Long>{

	List<lesson> findByDateGreaterThanEqualOrderByDateAscTimeAsc(
			LocalDate date);
	
}
	