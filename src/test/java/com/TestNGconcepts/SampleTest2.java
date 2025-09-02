package com.TestNGconcepts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class SampleTest2 {
	
	@BeforeSuite // runs just once before the suite.
	public void beforeSuite() {
		System.out.println("beforeSuite");
	}

	@AfterSuite // runs just once after the suite.
	public void afterSuite() {
		System.out.println("afterSuite");
	}
	
	@AfterClass // runs just once after the class.
	public void afterClass() {
		System.out.println("afterClass");
	}
	
	@BeforeClass // runs just once before the class.
	public void beforeClass() {
		System.out.println("beforeClass");
	}
}
