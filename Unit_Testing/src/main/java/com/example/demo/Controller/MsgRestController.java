package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.Msgservice;

@RestController
public class MsgRestController {
	@Autowired
	private Msgservice msgservice;
	@GetMapping("/welcome")
	public String getwelcomeMsg() {
		String welcow=msgservice.getGreetMsg();
		welcow=welcow.toUpperCase();
		return welcow;
	}
	
	
	@GetMapping("/greet")
	public String getgreetMsg() {
		String garava=msgservice.getWelcomeMsg();
		garava=garava.toUpperCase();
		return garava;
	}
}
