package com.example.lesson.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ReserveForm {

	@NotNull
	private Long slotId;
	
	@NotBlank
	@Size(max=20)
	private String name;
	
	@NotBlank
	@Email
	@Size(max=100)
	private String email;
	
	@Size(max=500)
	private String note;
	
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


}
