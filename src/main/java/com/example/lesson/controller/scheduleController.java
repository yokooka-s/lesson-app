package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.lesson.service.scheduleService;

@Controller
public class scheduleController {

	
	
    
    //レッスン枠一覧
    private final scheduleService scheduleService;
    
    public scheduleController(scheduleService scheduleService) {
    	this.scheduleService = scheduleService;
    }
    
    @GetMapping("/schedule")
    public String showSchedule(Model model) {
    	model.addAttribute(
    			"slots",scheduleService.getScheduleSlots()
    			);
    	return "schedule";
    }
}
