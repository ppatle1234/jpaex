package com.fullstack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApplicationController {
	
	@GetMapping
	public String sayHello() {
		return "Welcome to Ventures Digital India Pune. MH 12";
	}
	
	@GetMapping("/contact")
	public String sayContact() {
		return "Pls Call + 91 63647383";
	}

}
