package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_and_TagName {

	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.findElement(By.className("gLFyf")).sendKeys("Test Search 1"); //Used 'className' locator here.
	Thread.sleep(1000);
	driver.switchTo().newWindow(WindowType.WINDOW);
	Thread.sleep(1000);
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	Thread.sleep(1000);
	WebElement obj1 = driver.findElement(By.tagName("textarea"));//Used 'tagName' locator here.
	obj1.sendKeys("Test Search 2");
	Thread.sleep(1000);
	driver.quit();
	}

}
