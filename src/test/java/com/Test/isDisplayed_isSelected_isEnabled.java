package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed_isSelected_isEnabled {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	isDisplayed_isSelected_isEnabled obj1 = new isDisplayed_isSelected_isEnabled();
	obj1.isDisplayed();
	obj1.isEnabled();
	obj1.isSelected();
	}
	
	public void isDisplayed() throws InterruptedException {
	driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com");
	driver.findElement(By.id("login-button")).click();
	Thread.sleep(2000);
	boolean display1 = driver.findElement(By.className("error-button")).isDisplayed();
	System.out.println("Button is displayed? - "+display1);	
	Thread.sleep(2000);
	driver.quit();
	}

	public void isEnabled() throws InterruptedException {
	driver = new ChromeDriver();
    driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_input_disabled");
	driver.switchTo().frame("iframeResult"); //Need to switch to iFrame in W3 Schools site.
	boolean enabled1 = driver.findElement(By.id("lname")).isEnabled();
	System.out.println("Option is enabled? - "+enabled1);
	Thread.sleep(2000);
	driver.quit();
	}
	
	public void isSelected() throws InterruptedException {
	driver = new ChromeDriver();
	driver.get("https://practice.expandtesting.com/radio-buttons");
	boolean selected1 = driver.findElement(By.id("tennis")).isSelected();
	System.out.println("Button is selected? - "+selected1);
	Thread.sleep(2000);
	driver.quit();
	}
}
