package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.lesson.dto.AdminDto;
import com.example.lesson.service.AdminService;

@Controller
public class AdminController {
	
	private final AdminService adminService;

	public AdminController(AdminService adminService) {
			this.adminService = adminService;
	}
	
	@GetMapping("/admin")
	public String showAdmin(Model model) {
		model.addAttribute("applications",adminService.getApplications()
				);
		return "admin/top";
	}
	
	//削除確認画面
	@GetMapping("/admin/delete-confirm")
	public String showDeleteConfirm(
			@RequestParam Long applicationId,
			Model model) {
		
		AdminDto application = adminService.getApplication(applicationId);
		
		if(application == null) {
			return "redirect:/admin";
		}
		
		model.addAttribute("apps", application);
		return "admin/delete-confirm";
		
	}
	//削除処理
	@PostMapping("/admin/delete-complete")
	public String deleteApplication(
			@RequestParam Long applicationId) {
		adminService.deleteApplication(applicationId);
	return "redirect:/admin/delete-complete";
	}
	
	@GetMapping("/admin/delete-complete")
	public String showDeleteComplete() {
		return "admin/delete-complete";
	}

}
