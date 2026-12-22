package com.example.lesson.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.lesson.dto.CompleteDto;
import com.example.lesson.dto.ReserveDto;
import com.example.lesson.entity.App;
import com.example.lesson.entity.Lesson;
import com.example.lesson.form.ReserveForm;
import com.example.lesson.repository.AppRepository;
import com.example.lesson.repository.LessonRepository;

@Service
public class ReserveService {
	
		private final LessonRepository lessonRepository;
		private final AppRepository appRepository;

	public ReserveService(
			LessonRepository lessonRepository,
			AppRepository appRepository) {		
		this.lessonRepository=lessonRepository;
		this.appRepository=appRepository;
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
	
	//登録処理
	@Transactional
	public Long registerApplication(ReserveForm reserveForm) {
		Long slotId = reserveForm.getSlotId().longValue();
		
		if(appRepository.existsBySlotId(slotId)) {
			return null;
		}
		App app = new App();
		
		app.setSlotId(slotId);
		app.setName(reserveForm.getName());
		app.setEmail(reserveForm.getEmail());
		app.setNote(reserveForm.getNote());
		
		App savedApp =appRepository.save(app);
		
		return savedApp.getId();
	}
	
	//完了画面
	
	public CompleteDto getComplete(Long applicationId) {
		App app = appRepository.findById(applicationId).orElse(null);
		
		if(app == null) {
			return null;
		}
		
		ReserveDto slot = getReserveSlot(app.getSlotId());
		
		if(slot == null) {
			return null;
		}
		
		return new CompleteDto(
				app.getName(),
				app.getEmail(),
				app.getNote(),
				slot
				);
		
	}
}