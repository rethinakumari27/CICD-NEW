package com.example.cicd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/cicd")
@RestController
public class WelcomeController {
	@GetMapping
	public String welcome() {
		
		return "WELCOME TO CICD PROJECT";
	}

}
