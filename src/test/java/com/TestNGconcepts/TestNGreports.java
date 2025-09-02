package com.TestNGconcepts;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGreports {
	
WebDriver driver;
	
	@BeforeMethod
	public void loadSwagLabs() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}
	@Test
public void titleTest() {		
		String actualTitle1 = driver.getTitle();
		String expectedTitle1 = "Swag Labs";
		assertEquals(actualTitle1, expectedTitle1,"Title was not found");
	}
	
	@Test
public void displayLoginButton() {
		assertEquals(driver.findElement(By.id("login-button")).isDisplayed(),true);
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}

}	
