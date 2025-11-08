package com.example.demo.beans;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class calcultorTest {
	@Test
	public void  addTest() {
		Calculator c=new Calculator();
	int actualresult=c.add(10,20);
	int expectedResult=30;
	assertEquals(expectedResult, actualresult);
		
	}
	@Test
	public void multlpyTest() {
		Calculator c=new Calculator();
		int actualresult=c.mul(10,20);
		int expectedResult=30;
		assertEquals(expectedResult, actualresult);
		
	}

}
