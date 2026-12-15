package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.lesson.dto.ReserveDto;
import com.example.lesson.form.ReserveForm;
import com.example.lesson.service.ReserveService;

@Controller
public class ReserveController {

	private final ReserveService reserveService;
	
	public ReserveController(ReserveService reserveService) {
		this.reserveService=reserveService;
	}
	
	@GetMapping("/reserve")
	public String showReserve(
			@RequestParam Long slotId,
			Model model) {
		ReserveDto slot=
				reserveService.getReserveSlot(slotId);
		model.addAttribute("slot",slot);
		
		ReserveForm reserveForm = new ReserveForm();
		reserveForm.setSlotId(slotId);
		
		model.addAttribute("reserveForm",reserveForm);
		
		return "reserve";
	}

}
