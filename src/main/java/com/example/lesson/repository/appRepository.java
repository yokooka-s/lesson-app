package com.example.lesson.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.App;

public interface AppRepository extends JpaRepository<App, Long>{

	List<App> findBySlotIdIn(
			List<Long> slotId);
	
	boolean existsBySlotId(Long slotId);
	
}
	