package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.lesson.service.ScheduleService;

@Controller
public class ScheduleController {

	
	
    
    //レッスン枠一覧
    private final ScheduleService scheduleService;
    
    public ScheduleController(ScheduleService scheduleService) {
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
