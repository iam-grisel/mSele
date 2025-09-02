package com.Test;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadUsingSendkeys {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://the-internet.herokuapp.com/upload");
	Thread.sleep(1000);
//	driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Public\\Pictures\\Capture.PNG"); // To upload from the PC. 
//	Thread.sleep(2000);
//	driver.findElement(By.id("file-submit")).click();
//	Thread.sleep(3000);
//	String FileName1 = driver.findElement(By.id("uploaded-files")).getText();
//	System.out.println("The name of the uploaded file is: "+FileName1);

	// To upload a file from the folder inside the project:
	driver.findElement(By.id("file-upload")).sendKeys(System.getProperty("user.dir")+"/Screenshot of Full Page - Chrome/FullPage.png");
	// The "user.dir" inside the 'System.getProperty' returns the project path as string.
	Thread.sleep(2000);
	driver.findElement(By.id("file-submit")).click();
	Thread.sleep(3000);
	String FileName1 = driver.findElement(By.id("uploaded-files")).getText();
	System.out.println("The name of the uploaded file is: "+FileName1);
	}

}
