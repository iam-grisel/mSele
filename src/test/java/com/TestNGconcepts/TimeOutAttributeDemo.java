package com.TestNGconcepts;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TimeOutAttributeDemo {

	@Test
	public void googleRunTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
	}
	@Test
	public void swagLabsRunTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		
	}
}

