package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class Msgservice {
	
	public String getWelcomeMsg() {
		String msg="welcome to pavan kalyan";
		return msg;
	}
	
	public String getGreetMsg() {
		String msg="good morning";
		return msg;
	}

}
