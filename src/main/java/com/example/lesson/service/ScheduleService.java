package com.example.lesson.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.lesson.dto.ScheduleDto;
import com.example.lesson.entity.App;
import com.example.lesson.entity.Lesson;
import com.example.lesson.repository.AppRepository;
import com.example.lesson.repository.LessonRepository;

@Service
public class ScheduleService {

	private final LessonRepository lessonRepository;
	private final AppRepository appRepository;

	public ScheduleService(
			LessonRepository lessonRepository,
			AppRepository appRepository) {
		
				this.lessonRepository = lessonRepository;
				this.appRepository = appRepository;
		
			}
	public List<ScheduleDto> getScheduleSlots(){
		
		List<Lesson>slots = lessonRepository.findByDateGreaterThanEqualOrderByDateAscTimeAsc(
				LocalDate.now());
				
		if(slots.isEmpty()) {
			return List.of();
		}
		
		List<Long>slotIds = slots.stream()
				.map(Lesson::getId)
				.collect(Collectors.toList());
		
		List<App> apps =
				appRepository.findBySlotIdIn(slotIds);
		
		Set<Long>fullSlotIds = apps.stream()
				.map(App::getSlotId)
				.collect(Collectors.toSet());
		
		return slots.stream()
				.map(slot -> new ScheduleDto(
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
