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
public class App {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "slot_id",nullable = false)
	private long slotId;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(nullable = false, length = 100)
	private String email;
	
	@Column(length = 500)
	private String note;
	
	@Column(nullable = false)
	private LocalDateTime created;
	
	public App() {}

    @PrePersist
    public void onCreate() {
        this.created = LocalDateTime.now();
    }
	//getter/setter

    public Long getId() {
        return id;
    }
    
    public Long getSlotId() {
        return slotId;
    }
    
    public void setSlotId(Long slot_id) {
    	this.slotId = slot_id;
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


    public LocalDateTime getCreatedAt() {
        return created;
    }
}
	
	
