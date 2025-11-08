package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;

@RestController
@RequestMapping("/garava")
public class GaravaController {
	@PostMapping("/eguvapalli")
	public ResponseEntity<String> saveData(@RequestBody Employee emp) {
	    System.out.println("here data is coming"+emp.getName());
	    System.out.println("here age is"+emp.getAge());

	    return ResponseEntity.ok("saved successfully");  // <-- Correct spelling
	}


}
