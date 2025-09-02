package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(2000);
		String text = driver.findElement(By.xpath("//div[@class='login_logo']")).getText();
		System.out.println("The text on the field is - "+text);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
		String ErrorMsg =  driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
		System.out.println("The error message is - "+ErrorMsg);
		
	}

}
