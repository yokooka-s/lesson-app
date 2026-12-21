package com.example.lesson.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.lesson.dto.AdminDto;
import com.example.lesson.entity.App;
import com.example.lesson.entity.Lesson;
import com.example.lesson.repository.AppRepository;
import com.example.lesson.repository.LessonRepository;

@Service
public class AdminService {

	private final LessonRepository lessonRepository;
	private final AppRepository appRepository;

	
	public AdminService(
			LessonRepository lessonRepository,
			AppRepository appRepository) {		
		this.lessonRepository=lessonRepository;
		this.appRepository=appRepository;
	}
	
	
	//一覧表示
	public List<AdminDto> getApplications(){
		
		List<App> apps = appRepository.findAll();
		List<AdminDto> result = new ArrayList<>();
		
		for(App app:apps) {
			Lesson slot = lessonRepository
					.findById((long)app.getSlotId())
					.orElse(null);
			if(slot == null) {
				continue;
			}
			
			AdminDto dto = new AdminDto(
					app.getId(),
					slot.getDate(),
					slot.getTime(),
					slot.getTeacher(),
					slot.getCourse(),
					app.getName(),
					app.getEmail(),
					app.getNote()
					);
			result.add(dto);
		}
		
		result.sort((a,b)->{
			int dateCompare = a.getDate().compareTo(b.getDate());
			if(dateCompare !=0) {
				return dateCompare;
			}
			return a.getTime().compareTo(b.getTime());
		});
		return result;
	}
	
	//削除確認
	public AdminDto getApplication(Long applicationId) {
		
		App app = appRepository.findById(applicationId).orElse(null);
		
		if(app == null) {
			return null;
		}
		Lesson slot = lessonRepository.findById((long) app.getSlotId()).orElse(null);
		if(slot == null) {
			return null;
		}
		
		return new AdminDto(
				app.getId(),
				slot.getDate(),
				slot.getTime(),
				slot.getTeacher(),
				slot.getCourse(),
				app.getName(),
				app.getEmail(),
				app.getNote()
				);
		
				
	}
	
	//削除処理
	@Transactional
	public void deleteApplication(long applicationId) {
		appRepository.deleteById(applicationId);
	}
	

}
