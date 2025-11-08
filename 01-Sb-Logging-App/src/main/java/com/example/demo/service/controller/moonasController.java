package com.example.demo.service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.Msgservice;

import com.example.demo.service.Msgservice;

@RestController
@RequestMapping("/api/fetch")
public class moonasController {
	@Autowired
	private Msgservice msgservice;
	@GetMapping("/welcome")
	public String getmsg() {
		return msgservice.getmessage();
	}

}
