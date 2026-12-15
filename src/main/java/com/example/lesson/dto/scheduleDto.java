package com.example.lesson.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class scheduleDto {
	
		private Long id;
		private LocalDate date;
		private LocalTime time;
		private String teacher;
		private String course;
		private boolean full;
		
		public scheduleDto(
				Long id,
				LocalDate date,
				LocalTime time,
				String teacher,
				String course,
				boolean full
				) {
			this.setId(id);
			this.setDate(date);
			this.setTime(time);
			this.setTeacher(teacher);
			this.setCourse(course);
			this.setFull(full);
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public LocalDate getDate() {
			return date;
		}

		public void setDate(LocalDate date) {
			this.date = date;
		}

		public LocalTime getTime() {
			return time;
		}

		public void setTime(LocalTime time) {
			this.time = time;
		}

		public String getTeacher() {
			return teacher;
		}

		public void setTeacher(String teacher) {
			this.teacher = teacher;
		}
	
		public String getCourse() {
			return course;
		}

		public void setCourse(String course) {
			this.course = course;
		}

		public boolean isFull() {
			return full;
		}

		public void setFull(boolean full) {
			this.full = full;
		}
		
		
		
	}


