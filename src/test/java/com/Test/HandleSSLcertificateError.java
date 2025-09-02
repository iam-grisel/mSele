package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions; 

public class HandleSSLcertificateError {
	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException { // Three methods are called one by one.
	handleSSLErrorInChrome();
	Thread.sleep(2000);
	handleSSLErrorInFirefox();
	Thread.sleep(2000);
	handleSSLErrorInEdge();
	}	
	
	public static void handleSSLErrorInChrome() {
		ChromeOptions chrome1 = new ChromeOptions();
		chrome1.setAcceptInsecureCerts(true);
		driver = new ChromeDriver(chrome1);
		driver.manage().window().maximize();
		driver.get("https://self-signed.badssl.com/");
	}
	public static void handleSSLErrorInFirefox() {
		FirefoxOptions firefox1 = new FirefoxOptions();
		firefox1.setAcceptInsecureCerts(true);
		driver = new FirefoxDriver(firefox1);
		driver.manage().window().maximize();
		driver.get("https://self-signed.badssl.com/");
		
	}public static void handleSSLErrorInEdge() {
		EdgeOptions edge1 = new EdgeOptions();
		edge1.setAcceptInsecureCerts(true);
		driver = new EdgeDriver(edge1);
		driver.manage().window().maximize();
		driver.get("https://self-signed.badssl.com/");
	}
	

}
