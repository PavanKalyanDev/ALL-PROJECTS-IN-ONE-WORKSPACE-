package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.PavanDto.EmployeeDeptDTO;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository emprepo;
	


    public EmployeeDeptDTO getEmployeeDetailsById(Long empId) {
        return emprepo.getEmployeeDetailsById(empId);
    }


}
