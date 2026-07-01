package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CollegeController {
	@GetMapping("/college")
	public String college(Model model) {
		model.addAttribute("title", "model");
		model.addAttribute("message", "Student details");
		model.addAttribute("name", "Shivansh Mishra");
		model.addAttribute("college", "Lovely Professional University");
		model.addAttribute("course", "B Tech CSE");
		model.addAttribute("semester", "7th semester");
		return "dashboard";
	}
}
