package com.example.lesson.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.app;

public interface appRepository extends JpaRepository<app, Long>{

	List<app> findBySlotIdIn(
			List<Long> slotId);
	
}
	