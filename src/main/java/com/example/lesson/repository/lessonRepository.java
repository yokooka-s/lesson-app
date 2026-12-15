package com.example.lesson.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long>{

	List<Lesson> findByDateGreaterThanEqualOrderByDateAscTimeAsc(
			LocalDate date);
	
}
	