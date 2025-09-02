package com.TestNGconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstTestNGtest {
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("beforeClass2");	
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("afterClass2");	
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("beforeMethod2");	
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("afterMethod2");	
	}
	
	@Test
	public void LaunchGoogleAndPrintTitleTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.getTitle(); 
		System.out.println("The current page title is - "+driver.getTitle());
		
	}
	
	@Test
	public void LaunchSwagLabsAndPrintTitleTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.getTitle(); 
		System.out.println("The current page title is - "+driver.getTitle());

}
}