package com.example.jenkins_demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello, Jenkins 123!";
	}
}