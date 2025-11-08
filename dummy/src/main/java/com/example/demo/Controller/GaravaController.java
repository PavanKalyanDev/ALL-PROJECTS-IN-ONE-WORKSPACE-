package com.example.demo.Controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class GaravaController {
	
	private ArrayList<String> manas=new ArrayList<>();
@GetMapping("/welcow")
public String getWelcome(@RequestParam("name")String name) {
	manas.add(name);
	System.out.println(""+manas);
	return "welcome,"+name+"";
	
}
	

}
