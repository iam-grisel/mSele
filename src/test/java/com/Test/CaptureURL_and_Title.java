package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureURL_and_Title {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	String URL = driver.getCurrentUrl();
	System.out.println("The current URL is - "+URL);
	driver.getTitle(); 
	System.out.println("The current page title is - "+driver.getTitle());
	}
	

}
