package com.TestNGconcepts;

import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class HardAssertions {
	
WebDriver driver;
	
	@BeforeMethod
	public void loadSwagLabs() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}
	
	@Test
	public void titleAndLoginButtonDisplayTest() {
		
		// To check actual vs expected results of whether the title is "Swagg Labs":
		String actualTitle1 = driver.getTitle();
		String expectedTitle1 = "Swagg Labs";
		assertEquals(actualTitle1, expectedTitle1,"Title was not found"); // Message to be shown if actual o/p != expected o/p. 
		
		// To check actual vs expected results of whether the login button is present:
		assertEquals(driver.findElement(By.id("login-button")).isDisplayed(),true);
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}

}
