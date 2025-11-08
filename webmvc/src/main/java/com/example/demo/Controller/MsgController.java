package com.example.demo.Controller;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.Msgservice;

@RestController
@RequestMapping("/api")
public class MsgController {
	@Autowired
	private Msgservice msgservice;
	
	  @GetMapping("/welcome")
	    public String getWelcomeMsg2() {
	        return msgservice.getWelcomeMsg();
	    }

	    @GetMapping("/greet")
	    public String getGreetMsg3() {
	        return msgservice.getGreetMsg();
	    }

}
