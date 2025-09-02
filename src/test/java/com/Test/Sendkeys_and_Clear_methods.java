package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sendkeys_and_Clear_methods {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
	driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(2000);
	driver.manage().window().maximize();
	driver.findElement(By.id("user-name")).sendKeys("standard_user"); // Used 'id' as locator.
	Thread.sleep(2000);
	WebElement Obj1 = driver.findElement(By.name("password")); // Used 'name' as locator.
	/*We can also create an object (Obj1 here) with the interface called "WebElement"
	and call the "sendKeys()" using it,
	because the "findElement" method returns a WebElement*/
	Obj1.sendKeys("secret_sauce");
	Thread.sleep(2000);
	Obj1.clear();
	Thread.sleep(2000);
	Sendkeys_and_Clear_methods obj2 = new Sendkeys_and_Clear_methods();
	obj2.cSSSelector_and_xPath();
	}
	public void cSSSelector_and_xPath() throws InterruptedException {
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[id='login-button']")).click();
	}


}
