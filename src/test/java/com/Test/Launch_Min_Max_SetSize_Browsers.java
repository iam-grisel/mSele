package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.*;
import org.openqa.selenium.firefox.*;

public class Launch_Min_Max_SetSize_Browsers {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
//	WebDriver driver= new FirefoxDriver();
//	WebDriver driver= new EdgeDriver();
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(3000);
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.manage().window().minimize();
	Thread.sleep(2000);
	Dimension Size= new Dimension(1000, 3000);
	driver.manage().window().setSize(Size);
	Thread.sleep(4000);
	driver.quit();
	}

}
