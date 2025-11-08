package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	private StudentRepository studentrepo;
	@Autowired
	private Emailservice emailservice;
	
	public void processapplication() {
		List<Student> students=studentrepo.findAll();
		
		
		
		for(Student s :students) {
			int marks=s.getMarks();
			String name=s.getName();
			System.out.println("marks fromm---->"+marks+"Name"+name);
			  if (marks >= 90) {
	                s.setStatus("APPROVED");
	                emailservice.sendEmail(s.getEmail(), "Approved", 
	                    "Dear " + s.getName() + ", congratulations! You are approved.");
	            } 
		       else if (marks >= 60 && marks < 90) {
	                s.setStatus("UNDER_VERIFICATION");
	                emailservice.sendEmail(s.getEmail(), "Verification", 
	                    "Dear " + s.getName() + ", your application is under review.");
	            } 
	            else {
	                s.setStatus("REJECTED");
	                emailservice.sendEmail(s.getEmail(), "Rejected", 
	                    "Dear " + s.getName() + ", sorry, you didn’t meet the criteria.");
	            }

	            // Save updated status back to DB
			  studentrepo.save(s);
	        }
		}
	}

	
