package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.Employee;
import com.example.demo.PavanDto.EmployeeDeptDTO;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	
	@Query("SELECT new com.example.demo.PavanDto.EmployeeDeptDTO(" +
		       "e.empName, e.salary, d.deptName, d.location, e.address, e.joiningDate, e.basicPay, e.nearestRailwayStation) " +
		       "FROM Employee e INNER JOIN e.department d WHERE e.empId = :empId")
		EmployeeDeptDTO getEmployeeDetailsById(@Param("empId") Long empId);
}
