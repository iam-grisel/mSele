package com.TestDryRun;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestDryRun {
	
	@BeforeTest
	public void beforeTest1() {
		System.out.println("BeforeTest1");
	}
	
	@Test
	public void test1() {
		System.out.println("Test1");
	}
	
	@Test
	public void test2() {
		System.out.println("Test2");
	}
	
	@AfterMethod
	public void afterMethod1() {
		System.out.println("AfterMethod1");
	}

}
