package com.example.lesson.controller;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.lesson.dto.ReserveDto;
import com.example.lesson.form.ReserveForm;
import com.example.lesson.service.ReserveService;

import jakarta.validation.Valid;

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
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.registerCustomEditor(String.class,
				new StringTrimmerEditor(true));
	}
	
	@PostMapping("/confirm")
	public String showConfirm(
			@Valid @ModelAttribute("reserveForm")ReserveForm reserveForm,
			BindingResult bindingResult,
			Model model) {
		if(bindingResult.hasErrors()) {
			ReserveDto slot=
					reserveService.getReserveSlot(reserveForm.getSlotId());
			model.addAttribute("slot",slot);
			return "reserve";
		}
		return "confirm";
	}

}
