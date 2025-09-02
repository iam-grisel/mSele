package com.TestNGconcepts;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
	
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
		String expectedTitle1 = "Swag Labs";
		SoftAssert Obj1 = new SoftAssert();
		Obj1.assertEquals(actualTitle1, expectedTitle1, "Title not found");
		
		// To check actual vs expected results of whether the login button is present:
		Obj1.assertEquals(driver.findElement(By.id("login-button")).isDisplayed(), true, "Button displayed");
		
		// In the end, we have to call assertAll() method that is used to throw the exceptions & results at the end of the test:
		Obj1.assertAll();
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}

}
