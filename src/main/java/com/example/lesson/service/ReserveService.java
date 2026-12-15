package com.example.lesson.service;

import org.springframework.stereotype.Service;

import com.example.lesson.dto.ReserveDto;
import com.example.lesson.entity.Lesson;
import com.example.lesson.repository.LessonRepository;

@Service
public class ReserveService {
	
		private final LessonRepository lessonRepository;

	public ReserveService(
			LessonRepository lessonRepository) {		
		this.lessonRepository=lessonRepository;
	}
	
	public ReserveDto getReserveSlot(Long slotId){
		Lesson slot=
				lessonRepository.findById(slotId).orElse(null);

		if(slot==null) {
			return null;
		}
		
		return new ReserveDto(
				slot.getId(),
				slot.getDate(),
				slot.getTime(),
				slot.getTeacher(),
				slot.getCourse()
				);
	}
	
	
	
}
