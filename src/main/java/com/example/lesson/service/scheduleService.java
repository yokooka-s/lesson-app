package com.example.lesson.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.lesson.dto.scheduleDto;
import com.example.lesson.entity.app;
import com.example.lesson.entity.lesson;
import com.example.lesson.repository.appRepository;
import com.example.lesson.repository.lessonRepository;

@Service
public class scheduleService {

	private final lessonRepository lessonRepository;
	private final appRepository appRepository;

	public scheduleService(
			lessonRepository lessonRepository,
			appRepository appRepository) {
		
				this.lessonRepository = lessonRepository;
				this.appRepository = appRepository;
		
			}
	public List<scheduleDto> getScheduleSlots(){
		
		List<lesson>slots = lessonRepository.findByDateGreaterThanEqualOrderByDateAscTimeAsc(
				LocalDate.now());
				
		if(slots.isEmpty()) {
			return List.of();
		}
		
		List<Long>slotIds = slots.stream()
				.map(lesson::getId)
				.collect(Collectors.toList());
		
		List<app> apps =
				appRepository.findBySlotIdIn(slotIds);
		
		Set<Long>fullSlotIds = apps.stream()
				.map(app::getSlotId)
				.collect(Collectors.toSet());
		
		return slots.stream()
				.map(slot -> new scheduleDto(
						slot.getId(),
						slot.getDate(),
						slot.getTime(),
						slot.getTeacher(),
						slot.getCourse(),
						fullSlotIds.contains(slot.getId())
				))
				.collect(Collectors.toList());
	}
}			
