package com.example.lesson.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AdminDto {
	
	private Long id;
	private LocalDate date;
	private LocalTime time;
	private String teacher;
	private String course;
	private String name;
	private String email;
	private String note;
	
	public AdminDto(
			Long id,
			LocalDate date,
			LocalTime time,
			String teacher,
			String course,
			String name,
			String email,
			String note) {
		this.id = id;
		this.date = date;
		this.time =time;
		this.teacher = teacher;
		this.course = course;
		this.name =name;
		this.email = email;
		this.note = note;		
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
	
	public String getTimeRange() {
		return time.toString() + "～" +time.plusHours(2).toString();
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
	
	public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

}
