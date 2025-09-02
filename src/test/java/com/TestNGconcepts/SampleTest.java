package com.TestNGconcepts;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SampleTest {
	
	@BeforeTest // runs just once before the test.
	public void beforeTest() {
		System.out.println("beforeTest");
		
	}
	
	@BeforeMethod // runs before each method.
	public void beforeMethod() {
		System.out.println("beforeMethod");
		
	}
	
	@Test
	public void test1() {
		System.out.println("test method 1");
	}
	
	@Test
	public void test2() {
		System.out.println("test method 2");
	}

	@AfterTest // runs just once after the test.
	public void afterTest() {
		System.out.println("afterTest");
		
	}
	
	@AfterMethod // runs after each method.
	public void afterMethod() {
		System.out.println("afterMethod");
		
	}
}
