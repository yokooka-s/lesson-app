package com.example.lesson.dto;

public class CompleteDto {

	private String name;
	private String email;
	private String note;
	private ReserveDto slot; 

	public CompleteDto(
			String name,
			String email,
			String note,
			ReserveDto slot) {

		this.name = name;
		this.email = email;
		this.note = note;
		this.slot =slot;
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
	public ReserveDto getSlot() {
		return slot;
	}
}
