package com.example.demo.PavanDto;

import java.time.LocalDate;

public class EmployeeDeptDTO {
	  private String empName;
	    private double salary;
	    private String deptName;
	    private String location;
	    private String address;
	    private LocalDate joiningDate;
	    private double basicPay;
	    private String nearestRailwayStation;

	    public EmployeeDeptDTO(String empName, double salary, String deptName, String location,
	                           String address, LocalDate joiningDate, double basicPay, String nearestRailwayStation) {
	        this.empName = empName;
	        this.salary = salary;
	        this.deptName = deptName;
	        this.location = location;
	        this.address = address;
	        this.joiningDate = joiningDate;
	        this.basicPay = basicPay;
	        this.nearestRailwayStation = nearestRailwayStation;
	    }

	    // Getters only (no Lombok)
	    public String getEmpName() { return empName; }
	    public double getSalary() { return salary; }
	    public String getDeptName() { return deptName; }
	    public String getLocation() { return location; }
	    public String getAddress() { return address; }
	    public LocalDate getJoiningDate() { return joiningDate; }
	    public double getBasicPay() { return basicPay; }
	    public String getNearestRailwayStation() { return nearestRailwayStation; }

}
