/*
package com.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.*;

public class HeadlessTesting {
	static WebDriver driver;
	public static void main(String[] args) {
		HeadlessTesting obj2 = new HeadlessTesting();
		obj2.headLess();
		driver.get("https://www.saucedemo.com/");
		System.out.println("The URL of the page is - "+driver.getTitle());
	}  
public void headLess(){
	ChromeOptions obj1 = new ChromeOptions(); //ChromeOptions is an in-built class of Selenium.
	obj1.addArguments("--headless=chrome");
	driver = new ChromeDriver(obj1);
}
	}
*/

package com.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.*;

public class IncognitoTesting {
	static WebDriver driver;
	public static void main(String[] args) {
		IncognitoTesting obj2 = new IncognitoTesting();
		obj2.edgeIncognito();
	}  
public void firefoxIncognito(){
	FirefoxOptions obj1 = new FirefoxOptions(); //FirefoxOptions is an in-built class of Selenium.
	obj1.addArguments("-private"); //To open Firefox in incognito mode.
	driver = new FirefoxDriver(obj1);//The object reference variable is used to open browser in incognito.
	driver.get("https://www.saucedemo.com/");
	System.out.println("The title of the page in Firefox Incognito is - "+driver.getTitle());
}

public void chromeIncognito() {
	ChromeOptions obj1 = new ChromeOptions(); //ChromeOptions is an in-built class of Selenium.
	obj1.addArguments("--incognito");//To open Chrome in incognito mode.
	driver = new ChromeDriver(obj1);//The object reference variable is used to open browser in incognito.
	driver.get("https://www.saucedemo.com/");
	System.out.println("The title of the page in Chrome Incognito is - "+driver.getTitle());
}

public void edgeIncognito() {
	EdgeOptions obj3 = new EdgeOptions();//ChromeOptions is an in-built class of Selenium.
	obj3.addArguments("InPrivate");//To open Edge in incognito mode.
	driver = new EdgeDriver(obj3);//The object reference variable is used to open browser in incognito.
	driver.get("https://www.saucedemo.com/");
	System.out.println("The title of the page in Edge Incognito is - "+driver.getTitle());
}
	}