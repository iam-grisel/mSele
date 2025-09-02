package com.Test;

import java.util.Iterator;
import java.util.Set;

import javax.swing.text.Utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class HandleMultipleWindows {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://the-internet.herokuapp.com/windows");
	System.out.println("The title is: "+driver.getTitle());
	System.out.println("The text in the 1st window is: "+driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText());
	Thread.sleep(100);
	driver.findElement(By.xpath("//a[text()='Click Here']")).click();
	Set<String> windowHandles1 = driver.getWindowHandles();
	System.out.println("The window handles are: "+windowHandles1);
//	Iterator<String> windowStack1 = windowHandles1.iterator();
//	String parentWindow1 = windowStack1.next();
//	String childWindow1 = windowStack1.next();
//	driver.switchTo().window(childWindow1);
	
	for (String size:windowHandles1) {
		WebDriver A1 = driver.switchTo().window(size);
		System.out.println(A1.getTitle());
	}
//	System.out.println("The title of the child window is: "+driver.getTitle());
//	System.out.println("The text in the child window is: "+driver.findElement(By.xpath("//h3[text()='New Window']")).getText());
//	driver.switchTo().window(parentWindow1);
//	System.out.println("The title of the parent window is: "+driver.getTitle());
//	Thread.sleep(3000);
//	driver.quit();
	}

}