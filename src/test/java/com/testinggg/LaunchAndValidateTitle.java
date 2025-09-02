package com.testinggg;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LaunchAndValidateTitle {
	
	@Test
	public void LaunchAndTitle() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/");
		System.out.println("The title is: "+driver.getTitle());
		driver.navigate().to("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div//button[@id='windowButton']")).click();
		Thread.sleep(3000);
		Set <String> WindowHandle1 = driver.getWindowHandles();
		Iterator<String> WindowStack1 = WindowHandle1.iterator();
		String ParentWindow1 = WindowStack1.next();
		String ChildWindow1 = WindowStack1.next();
		driver.switchTo().window(ChildWindow1);
		String ChildWindowText1 = driver.findElement(By.id("sampleHeading")).getText();
		System.out.println("The text is: "+ChildWindowText1);
	}
	
}
