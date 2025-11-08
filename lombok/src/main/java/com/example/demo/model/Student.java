package com.example.demo.model;

import lombok.Data;

@Data
public class Student {
	private String name;
	private int age;


    public static void main(String[] args) {
        Student stu = new Student();
        stu.setName("Pavan");
        stu.setAge(21);
        System.out.println(stu.getName()); // should print "Pavan"
    }

}
