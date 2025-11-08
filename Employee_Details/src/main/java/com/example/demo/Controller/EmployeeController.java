package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.PavanDto.EmployeeDeptDTO;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/pavan")
public class EmployeeController {
	@Autowired
	private EmployeeService empservice;
	

    @GetMapping("/fetchEmployee/{empId}")
    public EmployeeDeptDTO getEmployeeDetails(@PathVariable Long empId) {
        return empservice.getEmployeeDetailsById(empId);
    }


}
