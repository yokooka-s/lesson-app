package com.example.lesson.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "applications")
public class app {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable = false)
	private long slot_id;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(nullable = false, length = 100)
	private String email;
	
	@Column(nullable = false, length = 50)
	private String course;
	
	@Column(length = 1000)
	private String note;
	
	@Column(nullable = false)
	private LocalDateTime created;
	
	public app() {}

    @PrePersist
    public void onCreate() {
        this.created = LocalDateTime.now();
    }
	//getter/setter

    public Long getId() {
        return id;
    }
    
    public Long getSlotId() {
        return slot_id;
    }
    
    public void setSlotId(Long slot_id) {
    	this.slot_id = slot_id;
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

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }


    public LocalDateTime getCreatedAt() {
        return created;
    }
}
	
	
