package com.example.lesson.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ReserveForm {

	@NotNull
	private Long slotId;
	
	@NotBlank(message="名前を入力してください")
	@Size(max=20, message="名前は20文字以内で入力してください")
	private String name;
	
	@NotBlank(message="メールアドレスを入力してください")
	@Email(message="正しいメールアドレスを入力してください")
	@Size(max=100, message="メールアドレスは100文字以内で入力してください")
	private String email;
	
	@Size(max=500, message="備考は500文字以内で入力してください")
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
