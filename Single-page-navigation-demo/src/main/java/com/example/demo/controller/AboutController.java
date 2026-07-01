package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class AboutController {
	@GetMapping("/about")
	public String about(Model model) {
		model.addAttribute("title", "model");
		model.addAttribute("message", "this school was established in 1990");
		return "dashboard";
	}
}
