package com.cjc.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping(value = "/homes")
	public String homepage() {
		return "Welcome To Home Page .....";
	}

	@GetMapping(value = "/contacts")
	public String contactpage() {
		return "Welcome to Contact Page .......";
	}

	@GetMapping(value = "/employees")
	public String employeepage() {
		return "Welcome TO Employee Page ....";
	}

	@GetMapping(value = "/admins")
	public String adminpage() {
		return "Welcome To Admin Page .....";
	}

	@GetMapping(value = "/students")
	public String studentpage() {
		return "Welcome To Student Page .....";
	}

}
