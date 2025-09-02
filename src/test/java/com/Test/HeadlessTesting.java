/*
package com.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.*;

public class HeadlessTesting {
	static WebDriver driver;
	public static void main(String[] args) {
		HeadlessTesting obj2 = new HeadlessTesting();
		obj2.ChromeHeadLess();
		driver.get("https://www.saucedemo.com/");
		System.out.println("The title of the page in Chrome Headless Testing is - "+driver.getTitle());
	}  
public void ChromeHeadLess(){
	ChromeOptions obj1 = new ChromeOptions(); //ChromeOptions is an in-built class of Selenium.
	obj1.addArguments("--headless=chrome");//To open Chrome as headless.
	driver = new ChromeDriver(obj1);//The object reference variable is used to open browser in headless.
}
	}
*/

package com.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.*;

public class HeadlessTesting {
	static WebDriver driver;
	public static void main(String[] args) {
		HeadlessTesting obj2 = new HeadlessTesting();
		obj2.firefoxHeadless();
	}  
public void firefoxHeadless(){
	FirefoxOptions obj1 = new FirefoxOptions(); //FirefxOptions is an in-built class of Selenium.
	obj1.addArguments("--headless");//To open Firefox as headless.
	driver = new FirefoxDriver(obj1);//The object reference variable is used to open browser in headless.
	driver.get("https://www.saucedemo.com/");
	System.out.println("The title of the page in Firefox Headless testing is - "+driver.getTitle());
}
	}